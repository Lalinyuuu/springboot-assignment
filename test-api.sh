#!/bin/bash

# สีสำหรับ output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}=== Spring Demo API Testing ===${NC}\n"

# 1. Register User
echo -e "${GREEN}1. Register User${NC}"
REGISTER_RESPONSE=$(curl -s -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}')

echo "$REGISTER_RESPONSE" | python3 -m json.tool
TOKEN=$(echo "$REGISTER_RESPONSE" | python3 -c "import sys, json; print(json.load(sys.stdin)['token'])")
echo -e "\nToken: $TOKEN\n"

# 2. Login
echo -e "${GREEN}2. Login${NC}"
LOGIN_RESPONSE=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"password123"}')

echo "$LOGIN_RESPONSE" | python3 -m json.tool
TOKEN=$(echo "$LOGIN_RESPONSE" | python3 -c "import sys, json; print(json.load(sys.stdin)['token'])")
echo -e "\nToken: $TOKEN\n"

# 3. Create Note
echo -e "${GREEN}3. Create Note${NC}"
CREATE_NOTE=$(curl -s -X POST http://localhost:8080/api/notes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"title":"My First Note","content":"This is the content"}')

echo "$CREATE_NOTE" | python3 -m json.tool
NOTE_ID=$(echo "$CREATE_NOTE" | python3 -c "import sys, json; print(json.load(sys.stdin)['id'])")
echo -e "\nNote ID: $NOTE_ID\n"

# 4. Get All Notes
echo -e "${GREEN}4. Get All Notes${NC}"
curl -s -X GET http://localhost:8080/api/notes \
  -H "Authorization: Bearer $TOKEN" | python3 -m json.tool

echo -e "\n"

# 5. Get Note by ID
echo -e "${GREEN}5. Get Note by ID${NC}"
curl -s -X GET http://localhost:8080/api/notes/$NOTE_ID \
  -H "Authorization: Bearer $TOKEN" | python3 -m json.tool

echo -e "\n"

# 6. Update Note
echo -e "${GREEN}6. Update Note${NC}"
curl -s -X PUT http://localhost:8080/api/notes/$NOTE_ID \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"title":"Updated Note","content":"Updated content"}' | python3 -m json.tool

echo -e "\n"

# 7. Delete Note
echo -e "${GREEN}7. Delete Note${NC}"
curl -s -X DELETE http://localhost:8080/api/notes/$NOTE_ID \
  -H "Authorization: Bearer $TOKEN"
echo -e "\nDeleted successfully!\n"

