1/
curl -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
        "nom": "Doe",
        "prenom": "John",
        "adresse": "10 rue de Paris",
        "codePostal": "75001",
        "ville": "Paris",
        "telephone": "0600000000"
      }'

2/
curl -X POST http://localhost:8080/comptes/courant/1

3/
curl -X POST http://localhost:8080/comptes/epargne/1

4/
curl -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
        "nom": "Smith",
        "prenom": "Anna",
        "adresse": "20 rue Lyon",
        "codePostal": "69000",
        "ville": "Lyon",
        "telephone": "0700000000"
      }'

5/
curl -X POST http://localhost:8080/comptes/courant/2

6/
curl -X GET http://localhost:8080/comptes/client/1

7/
curl -X GET http://localhost:8080/comptes/client/2

8/
curl -X POST http://localhost:8080/virements \
  -H "Content-Type: application/json" \
  -d '{
        "idSource": 1,
        "idDestination": 2,
        "montant": 200
      }'

9/
curl -X GET http://localhost:8080/comptes/client/1

10/
curl -X GET http://localhost:8080/comptes/client/2

11/
curl -X GET http://localhost:8080/clients/fortunes
