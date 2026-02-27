# SB App with Graphql/webflux endpoints

### Sample Postman Request

curl --location "http://localhost:8080/graphql" \
--header "Content-Type: application/json" \
--data '{
"query": "query {
allUsers {
id
name
email
department {
id
name
location
}
}
}",
"variables": {}
}'