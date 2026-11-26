import os
import json
import logging
from google import genai
from dotenv import load_dotenv
from rest_framework.decorators import api_view
from rest_framework.response import Response

load_dotenv()

logger = logging.getLogger(__name__)

client = genai.Client(api_key=os.getenv('GEMINI_API_KEY'))


@api_view(['POST'])
def generate_meals(request):
    logger.info("=== MEALS REQUEST RECEIVED ===")

    print("=== MEALS REQUEST RECEIVED ===", flush=True)

    ingredients = request.data.get('ingredients', '')
    fitness_goal = request.data.get('fitness_goal', '')
    allergy_list = request.data.get('allergy_list', '')
    
    print(f"Goal: {fitness_goal}, Ingredients: {ingredients}", flush=True)

    if not ingredients or not fitness_goal:
        return Response({'error': 'ingredients and fitness_goal are required'}, status=400)

    prompt = f"""You are an expert nutritionist and meal prepper.
                The user's fitness goal is {fitness_goal} and they have allergies to {allergy_list}.
                They have the following ingredients in their fridge: {ingredients}.
                You can assume they have basic pantry staples like salt, pepper, oil, and water.
                Generate exactly 3 meal options.

                You MUST return the response strictly as a valid JSON object. 
                Do not include any markdown formatting (like ```json), no conversational filler, and no backticks. 
                Return ONLY the raw JSON using this exact structure:

                {{
                    "meals": [
                        {{
                            "dish_name": "String",
                            "brief_description": "String",
                            "estimated_macros": "String (e.g., 500 kcal, 40g protein)",
                            "full_recipe": [
                                "Step 1",
                                "Step 2",
                                "Step 3"
                            ]
                        }}
                    ]
                }}
                """

    logger.info("Sending prompt to Gemini for fitness_goal=%s", fitness_goal)

    response = client.models.generate_content(
        model='gemini-2.5-flash-lite',
        contents=prompt
    )

    raw = response.text.strip()
    logger.info("Gemini raw response (first 300 chars): %s", raw[:300])
    print(f"Gemini raw response: {raw[:300]}", flush=True)
    # Strip markdown fences - handle ```json ... ``` or ``` ... ```
    import re
    raw = re.sub(r'^```(?:json)?\s*', '', raw, flags=re.IGNORECASE)
    raw = re.sub(r'\s*```$', '', raw)
    raw = raw.strip()

    # Extract only the JSON object in case there's surrounding text
    start = raw.find('{')
    end = raw.rfind('}')
    if start != -1 and end != -1 and end > start:
        raw = raw[start:end + 1]

    try:
        meals_json = json.loads(raw)
    except json.JSONDecodeError as e:
        logger.error("Failed to parse Gemini response as JSON: %s | raw: %s", e, raw[:500])
        return Response({'error': 'LLM returned invalid JSON', 'raw': raw}, status=500)

    return Response(meals_json)