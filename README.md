
<div align=center>

# Simple Banking System (Java)

</div>

<p align=center>
<img src="./banking_system.png" style="align: center; width: 400px">
</p>

#

<details>
<summary>German</summary>

###

Diese App ist eine Konsolen App und erlaubt es dem Nutzer neue Karten zu erstellen, wodurch einem Kartennummer inkl. pin generiert werden und anschließend angezeigt.
Sobald man diese besitzt, kann man sich damit in sein "Konto" einloggen und z.B. Einkommen aufladen oder an andere Konten überweisen, sein eigenes Konto schließen oder sich einfach wieder ausloggen.
Ob Karten erstellen, Einkommen aufladen oder Überweisen, alles wird in der ***SQLite Datenbank*** gesichert. Um die Kartennummer zu überprüfen wird der **Luhn Algorithmus** genutzt.

<div align=center>

## Zu der App
</div>

- Die App ist eine reine Konsolen App
- Man darf die gewünschte Aktion wählen, erlaubt sind:
  - wenn eingeloggt:
    - <code>Balance</code>
    - <code>Add Income</code>
    - <code>Do transfer</code>
    - <code>Close account</code>
    - <code>Log out</code>
    - <code>Exit</code>

  - wenn ausgeloggt:
    - <code>Create an account</code>
    - <code>Log into account</code>
    - <code>Exit</code>

<div align=center>

## Wie kann ich diese testen?
</div>

- `git clone git@github.com:Dima0687/simple-banking-system-with-java.git` 
- mit einer IDE öffnen, z.B. mit IntelliJ Community Edition
- Unter `src/main/java/de/eisner/banking` auf `ApplicationRunner` gehen und `run` drücken!

<div align=center>

#### Bereits existierende Kartennummern für Testzwecke
_Du kannst auch weiterhin eigene Karten erstellen_

<br>

|  Kartennummer  | PIN|
|:--------------:|:---:|
|4000005050973925| 4982|
|4000008460412336| 3670|

## Fazit

</div>

Ich habe dieses Projekt schon mehrfach umgesetzt, sogar in zwei verschiedenen Programmiersprachen. Den ***Luhn-Algorithmus*** habe ich dabei allerdings zum ersten Mal durch Hyperskill kennengelernt. Profi bin ich noch lange nicht, besonders was das Design betrifft. Ich schreibe funktionierenden Code, aber das Gespür für gutes Design fehlt mir noch. Weshalb ich mir beim refaktoren Hilfe von der _KI_ geholt hatte. Ich nutzte KI als Gesprächspartner. Mit jeder App, die ich entwickle, komme ich diesem Ziel jedoch Schritt für Schritt näher.

</br>
</br>
</details>

<details open>
<summary>English</summary>

###

This app is a console application that allows users to create new cards, which generates and then displays a card number including a PIN.  
Once you have a card, you can log into your "account" to, for example, add income, transfer money to other accounts, close your own account, or simply log out.  
All actions—creating cards, adding income, or transferring—are saved in the ***SQLite database***. The **Luhn algorithm** is used to validate card numbers.

<div align=center>

## About the app
</div>

- The app is purely console-based  
- You can choose from the following actions:  
  - When logged in:  
    - <code>Balance</code>  
    - <code>Add Income</code>  
    - <code>Do transfer</code>  
    - <code>Close account</code>  
    - <code>Log out</code>  
    - <code>Exit</code>  

  - When logged out:  
    - <code>Create an account</code>  
    - <code>Log into account</code>  
    - <code>Exit</code>  

<div align=center>

## How can I test this?
</div>

- `git clone git@github.com:Dima0687/simple-banking-system-with-java.git`  
- Open it in an IDE, e.g., IntelliJ Community Edition  
- Navigate to `src/main/java/de/eisner/banking` and run `ApplicationRunner`

<div align=center>

#### Existing card numbers for testing  
_You can also create your own cards_

<br>

|  Card Number   | PIN |
|:--------------:|:---:|
|4000005050973925| 4982|
|4000008460412336| 3670|

## Conclusion

</div>

I have implemented this project multiple times already, even in two different programming languages. However, I encountered the ***Luhn algorithm*** for the first time through Hyperskill. I'm far from being a pro, especially when it comes to design. I write working code, but I still lack the sense for good design. That's why I got help from AI during refactoring. I used AI as a discussion partner. With every app I develop, I get closer to that goal step by step.

</br>
</br>
</details>
