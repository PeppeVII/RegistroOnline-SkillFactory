<h1 align="center">
  📘 Registro Online – SkillFactory  
</h1>

<p align="center">
Sistema scolastico completo sviluppato in <b>Java Spring Boot</b>, progettato per semplificare la comunicazione tra professori e studenti.
</p>

---

## 🚀 Descrizione del Progetto

**Registro Online** è una piattaforma accademica che simula un vero sistema di gestione scolastica digitale.  
Il progetto nasce come esercizio avanzato per SkillFactory e offre:

- Un’interfaccia strutturata e intuitiva per i professori  
- Una dashboard personale completa per ogni studente  
- Gestione ordinata di voti, presenze, compiti e note disciplinari  

Architettura utilizzata:

- **Spring Boot 3**
- **Spring MVC**
- **Thymeleaf**
- **JPA/Hibernate**
- **MySQL / H2**

---

## 📚 Funzionalità Principali

### 👨‍🏫 Dashboard Professore  
<img src="https://img.icons8.com/fluency/48/teacher.png" width="40"/>

#### ✔ Registro Classe
- Visualizzazione studenti della classe  
- Marcatura presenze tramite checkbox  
- Conferma o contestazione da parte dello studente  
- Avviso in caso di discordanza  

#### ✔ Gestione Studenti
- Aggiunta di nuovi studenti  
- Modifica (nome, cognome, classe)  
- Eliminazione studente  
- Form dedicati per ogni operazione  

#### ✔ Gestione Voti
- Inserimento voto con:
  - studente  
  - professore  
  - classe  
  - data  
- Modifica ed eliminazione voti  
- Elenco voti raggruppati per studente  

#### ✔ Note Disciplinari
- Elenco note assegnate  
- Aggiunta nota con autore  
- Eliminazione nota  

#### ✔ Compiti Assegnati  
- Lista compiti della classe  
- Creazione/modifica/eliminazione  
- Ogni compito contiene:
  - descrizione  
  - professore  
  - classe  
  - data consegna  

---

### 🎓 Dashboard Studente  
<img src="https://img.icons8.com/fluency/48/student-male.png" width="40"/>

#### ✔ Voti
- Visualizzazione voti  
- Filtro per materia  
- Nome professore associato  

#### ✔ Compiti Assegnati
- Lista compiti della propria classe  
- Filtro per materia  
- Data consegna evidenziata  

#### ✔ Note Disciplinari
- Visualizzazione (sola lettura)  

#### ✔ Presenze
- Storico presenze/assenze  
- Possibilità di confermare o contestare  
- Avvisi in caso di mismatch  

#### ✔ Lista Professori
- Lista paginata (5 per pagina)  
- Ricerca per nome, cognome o materia  

---

## 🏗 Tecnologie Utilizzate  

- Java 17  
- Spring Boot 3  
- Spring Data JPA / Hibernate  
- Spring MVC  
- Thymeleaf  
- MySQL / H2  
- Maven  

---

## 📁 Struttura del Progetto

```txt
src/
 ├─ main/java/com.skillfactory.RegistroOnline
 │   ├─ controller/      → Controller MVC (Professore, Studente)
 │   ├─ model/           → Entity JPA (Studente, Professore, Registro, Voto, ...)
 │   ├─ repository/      → Repository JPA
 │   └─ service/         → Strato service (logica di business)
 │
 └─ main/resources
     ├─ templates/
     │   ├─ layout/      → Navbar, footer, layout generale
     │   ├─ professore/  → Dashboard professore
     │   └─ studente/    → Dashboard studente
     └─ application.properties
```
## ⚙️ Configurazione del Database
#### 🔧 MySQL

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/registro_online
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```
#### 🧪 Modalità H2 (per testing rapido)

```properties
spring.datasource.url=jdbc:h2:mem:registro
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create
spring.h2.console.enabled=true
```

## ⚙️ Avvio del Progetto

### 1️⃣ Clona il repository
```bash
git clone https://github.com/tuo-username/RegistroOnline.git
cd RegistroOnline

