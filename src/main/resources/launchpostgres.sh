NAME=pantrydb
PASSWORD=postgrespassword

docker run -d \
  --name $NAME \
  -e POSTGRES_PASSWORD=$PASSWORD \
  -p 5432:5432 \
  -v my_pgdata:/var/lib/postgresql/data \
  postgres
