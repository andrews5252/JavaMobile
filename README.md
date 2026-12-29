# \# JavaMobile v1.0 – Java Mobile Application

# 

# A clean, layered Java mobile application built with object-oriented principles and deployed to a physical Android device.

# 

# \## Működés közben (Screenshots)

# 

# | Indítás előtt | Esemény után („Üdvözlet Mester!”) |

# | :---: | :---: |

# | !\[Indítás előtt](docs/screenshot1.jpg) | !\[Üdvözlet Mester!](docs/screenshot2.jpg) |

# 

# \## Működési folyamat (Architecture \& Flow)

# 

# ```mermaid

# flowchart LR

# &#x20;   subgraph App \["JavaMobile (Layered Architecture)"]

# &#x20;       UI\["ui / FoKepernyo.java"] -->|kérés| SVC\["service / UdvozloService.java"]

# &#x20;       SVC -->|példányosít| MOD\["model / Uzenet.java"]

# &#x20;       MOD -->|visszaadja: 'Üdvözlet Mester!'| UI

# &#x20;   end

# 

# &#x20;   App -->|Build \& Package| APK\["Android Telepítő (.apk)"]

# &#x20;   APK -->|OTA telepítés| Phone\["Fizikai Android Eszköz"]

# ```

# 

# \## Architekturális felépítés (Project Structure)

# \* `hu.portfolio.javamobile` – Alkalmazás életciklus-kezelés (`JavaMobile.java`)

# \* `hu.portfolio.javamobile.model` – Adatmodell réteg (`Uzenet.java`)

# \* `hu.portfolio.javamobile.service` – Üzleti logika / szolgáltatás réteg (`UdvozloService.java`)

# \* `hu.portfolio.javamobile.ui` – Felhasználói felület és eseménykezelés (`FoKepernyo.java`)

# 

# \## Technológiák (Tech Stack)

# \* \*\*Programozási nyelv:\*\* Java (OOP, rétegzett felépítés)

# \* \*\*Fejlesztőkörnyezet:\*\* Eclipse IDE

# \* \*\*Platform:\*\* Android (OTA `.apk` telepítés valódi készülékre)

# 

# \## Következő mérföldkő (Roadmap v2.0)

# \* REST API integráció saját backend szerverrel (HTTPS / JSON)

# \* Helyi adattárolás offline működéshez



