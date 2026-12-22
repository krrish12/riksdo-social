# Riksdo Social

An Android-first social platform built with Kotlin, Jetpack Compose, Spring Boot, and PostgreSQL.

## Project structure

The repository will contain the Android client and backend service as separate modules.

## Development milestones

1. Foundation: Android navigation shell, backend health endpoint, and PostgreSQL baseline.
2. Identity: registration, login, profiles, and secure authentication.
3. Social graph: follows, feed, posts, comments, likes, and saves.
4. Media: image/video uploads, stories, and short-form video.
5. Messaging: conversations, message delivery, and notifications.
6. Discovery: explore, search, recommendations, and hashtags.
7. Hardening: tests, security review, performance, and deployment.

## Security

Keep credentials and provider API keys on the server. Supply database credentials through environment variables. Never commit secrets, signing keys, or private media.
