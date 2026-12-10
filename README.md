# spring-ai-mysql-chat-memory

POC: persistent chat memory for Spring AI 2.1.0 using the Session API (`spring-ai-starter-model-session-jdbc`) on MySQL.

## Run
1. MySQL on `localhost:3306` (root / `root123#`). The database `SPRING_AI_CHAT_MEMORY` is created automatically.
2. `export OPENAI_API_KEY=sk-...`
3. `mvn spring-boot:run` (Java 21). The app listens on port 9292.

Session tables are created at startup (`initialize-schema: ALWAYS`).

## Try it
```
curl 'http://localhost:9292/api/ai-chat/chat/alice?message=My+name+is+Alice'
curl 'http://localhost:9292/api/ai-chat/chat/alice?message=What+is+my+name'   # remembers "Alice"
curl 'http://localhost:9292/api/ai-chat/chat/bob?message=What+is+my+name'     # separate user, separate memory
```
Restart the app and repeat the second call: memory survives because it lives in MySQL.

## Notes
- The session id is required on every call (`SessionAdvisors.session(username)`): the username is used as the session id, so each user gets their own conversation; there is no default session.
- Compaction: at 20 turns the prompt view shrinks to the last 10; older events remain in the DB.
- Change `initialize-schema` to `NEVER` once the schema exists.
