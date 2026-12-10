# League Management Server

Backend for a football betting web app. Built as our final project at Ashkelon Academic College (2024).

The server runs a small league of 8 teams. Matches are simulated live, odds are calculated from each team's stats, and users can register, log in and place bets on upcoming matches. When a match ends, the league table is updated and winning bets are paid out.

## My part

This was a team project. We started from a template we got in the course (DB config, Main, error handling, base User/login code). On top of that, I wrote most of the backend and some parts of the frontend. Backend parts I worked on:

- Match simulation (`FootballMatch.java`) - each match runs for 30 seconds, goals are spread over that time and the result depends on the teams' attack/defense levels and the odds
- Odds calculation (`Utils.calculateOdds`) - odds for team 1 / draw / team 2 based on attack, defense and injuries
- League table updates after each match (points, goals, wins/draws/losses)
- Bets: validation (match not started yet, valid amount, enough balance), saving the bet and paying out winners
- User endpoints: create account, login, update details, balance

Mordechai David worked on the backend with me. The frontend (React) was written mostly by Yosi Biton: [league-management-client](https://github.com/hagai10/league-management-client).

## Tech

- Java 17
- Spring Boot 2.5 (REST)
- Hibernate 5 with XML mapping (`objects.hbm.xml`)
- MySQL
- Maven

## Main endpoints

| Endpoint | What it does |
|---|---|
| `POST /create-account` | Register a new user |
| `POST /login` | Log in, returns the user id and a secret used in later requests |
| `POST /update-user` | Update username, password or email |
| `GET /get-teams` | League table |
| `GET /get-matches-by-type?type=` | Matches by status: `available`, `live` or `old` |
| `/add-bet` | Place a bet on a match |
| `/get-betting` | Bets of the current user |
| `/update-balance` | Add money to the user's balance |

## Running locally

1. Create a MySQL database called `final_project`
2. Set the `DB_PASSWORD` environment variable (and `DB_USERNAME` if it's not `root`)
3. Run:

```
./mvnw spring-boot:run
```

On Windows use `mvnw.cmd spring-boot:run`. You don't need to install Maven.

The server starts on port 8080. Tables are created by Hibernate on first run, and the teams and matches are created automatically.

## Things I would do differently today

- Hash passwords instead of saving them as plain text
- Upgrade from Spring Boot 2.5 to Spring Boot 3
- Use proper auth (JWT) instead of passing a secret in every request
- Add tests
