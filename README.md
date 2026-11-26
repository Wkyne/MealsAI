# MealsAI (LLM API)

MealsAI is a full stack meal planning app where you enter available ingredients at home, a fitness goal, and any allergies to request three meal ideas from Google Gemini. Each result includes a short description, estimated macros, and recipe steps.

## How it works

```text
Angular browser UI (http://localhost:4200)
    -> Spring Boot REST API (http://localhost:8080/api/meals)
        -> Django REST API (http://localhost:8000/api/meals)
            -> Google Gemini (gemini-2.5-flash-lite)
```

Docker Compose defines the Django, Spring Boot, and Angular services on a shared network.

## Requirements

- Docker Desktop with Docker Compose v2
- A Google Gemini API key

For running services outside Docker, install Python 3.11+, Java 17+, and Node.js/npm compatible with the Angular version in `angular-app/package.json`.

## Configure the Gemini API key

Create `django/.env` (which will be beside `django/requirements.txt`) with:

```env
GEMINI_API_KEY=your_gemini_api_key
```

As always keep the key private :)

## Start with Docker Compose

From the project root, the folder containing `docker-compose.yml`, run:

```powershell
docker compose up --build
```

The first run builds images and installs dependencies, so it may take several minutes. When the services are ready, open [http://localhost:4200](http://localhost:4200).

### Some useful commands (cheatsheet)

```powershell
# Run in the background
docker compose up --build -d

# Follow logs from all services
docker compose logs -f

# Follow one service's logs
docker compose logs -f django
docker compose logs -f springboot
docker compose logs -f angular-app

# Stop and remove the containers and network
docker compose down
```

## API request structure

Send a `POST` request to `http://localhost:8080/api/meals`:

```json
{
  "ingredients": "chicken, broccoli, rice",
  "fitness_goal": "maintenance",
  "allergy_list": "none"
}
```

The API requires `ingredients` and `fitness_goal`. The response is expected to contain a `meals` array with `dish_name`, `brief_description`, `estimated_macros`, and `full_recipe` fields.

Example using PowerShell:

```powershell
$body = @{
  ingredients = "chicken, broccoli, rice"
  fitness_goal = "maintenance"
  allergy_list = "none"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/meals" `
  -ContentType "application/json" -Body $body
```

## Tech stack

- Angular and TypeScript
- Spring Boot / Java REST API
- Django REST Framework / Python
- Google Gemini API
- Docker Compose