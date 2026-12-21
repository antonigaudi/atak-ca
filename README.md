<div align="center">

# atak-ca

**ATAK en català: un plugin que tradueix la interfície d'ATAK-CIV.<br>
Descripcions, configuració, avisos i diàlegs en català. Bloodhound, Geofence i companyia continuen dient-se igual.**

Català · [🇬🇧 English](README.en.md)

![Llicència: GPL-3.0](https://img.shields.io/badge/llic%C3%A8ncia-GPL--3.0--or--later-blue?style=for-the-badge)
![Estat: pendent de provar a ATAK](https://img.shields.io/badge/estat-pendent_de_provar-orange?style=for-the-badge)

![ATAK-CIV 4.6](https://img.shields.io/badge/ATAK--CIV-4.6-6b7d2b?style=flat-square)
![Textos traduïts](https://img.shields.io/badge/textos-3878-555?style=flat-square)
![Sense Gradle](https://img.shields.io/badge/compila-sense_Gradle-555?style=flat-square)

[Captures](docs/CAPTURAS.md) · [Glossari](GLOSARIO.md) · [Com funciona](#com-funciona) · [Compilar](#compilar) · [Limitacions](#limitacions)

<img src="docs/img/capturas/ajustes-bloodhound.png" width="100%" alt="Configuració de Bloodhound a ATAK-CIV traduïda al català per atak-ca">

<img src="docs/img/capturas/menu-herramientas.jpg" width="100%" alt="Menú d'eines d'ATAK-CIV en català">

</div>

## La idea

ATAK-CIV no porta català: amb Android en català es veu en anglès. **atak-ca** hi afegeix una traducció feta
a mà:

- **3878 textos i 39 llistes d'opcions** traduïts: configuració, descripcions, avisos, diàlegs i menús.
- **Els noms d'eines no es tradueixen**: Bloodhound, Geofence, GeoChat, Data Package, Point Dropper,
  Range & Bearing, Red X, Quick Pic, Lasso, 9-Line, CASEVAC… Els genèrics sí: *Contacts → Contactes*,
  *Routes → Rutes*, *Settings → Configuració*. Els criteris són al [glossari](GLOSARIO.md).
- **Funciona amb Android en català, en anglès o en castellà.** El plugin reconeix tant el text original com la
  traducció automàtica que porta ATAK i hi posa la seva en tots dos casos.
- **No modifica ATAK.** És un plugin normal; es carrega o es descarrega des de *Configuració → Plugins*.

És el germà català d'[atak-es](https://github.com/antonigaudi/atak-es) i fa servir el mateix codi. **No
instal·lis tots dos alhora**: cadascun intentaria posar el seu idioma.

## Com funciona

Un plugin d'ATAK no pot substituir els recursos de l'aplicació, així que el plugin tradueix el que es veu a la
pantalla:

1. En carregar-se, llegeix `assets/ca.json` (la traducció per nom de recurs) i pregunta a ATAK quin text té cada
   recurs en anglès i en l'idioma del dispositiu. Amb això fa un diccionari *text visible → català*.
2. Els textos amb buits (`Delete %s?`, `Downloading %1$s from %2$s`) es converteixen en patrons, de manera que
   també es tradueixen els missatges amb noms de fitxer, indicatius o números a dins.
3. Recorre totes les finestres d'ATAK (la principal, la configuració, els diàlegs i els menús emergents) i canvia
   cada text que tingui traducció **just abans de dibuixar-se**. El que escriu l'usuari (camps de text) no es toca.

El codi és a [`plugin/src/main/java/cat/atakca/plugin/`](plugin/src/main/java/cat/atakca/plugin/).

## Instal·lar

Cal una versió d'ATAK que accepti plugins de tercers:

- **ATAK-CIV de desenvolupament** (l'`atak.apk` que ve amb l'SDK d'ATAK-CIV 4.6): accepta el plugin tal qual.
- **ATAK-CIV de Google Play**: només carrega plugins signats pel TAK Product Center, així que caldria passar el
  plugin pel seu procés de signatura ([tak.gov](https://tak.gov/)).

1. Instal·la `build/atak-ca.apk` al mòbil (obrint-lo des del gestor de fitxers o amb `adb install build/atak-ca.apk`).
2. Obre ATAK i toca **☰** → **Plugins**. Si la llista és buida, prem el botó d'actualitzar i després **OK**.
3. Marca la casella d'**ATAK en català** i prem **Load**.

Perquè es carregui sol cada vegada, activa la càrrega de plugins a l'engranatge d'aquesta mateixa pantalla.

## Compilar

Es compila sense Gradle, amb les eines de l'Android SDK. Cal:

- Android SDK amb `build-tools` i una plataforma (`ANDROID_HOME`, per defecte `~/Android/Sdk`).
- Un JDK 11 o superior (`JAVA_HOME`).
- `main.jar` de l'SDK d'ATAK-CIV 4.6, copiat a `sdk/main.jar` (o indicat amb `ATAK_MAIN_JAR`).

```bash
./compilar.sh              # genera build/atak-ca.apk
herramientas/probar.sh     # valida la traducció i prova el diccionari
```

## Millorar la traducció

Tot és a [`traduccion/ca.json`](traduccion/ca.json). Cada text té l'original (`en`), la traducció revisada
al castellà d'atak-es (`es`, només com a referència) i la catalana (`ca`):

```json
"bloodhoundPreferences": {
  "en": "Bloodhound Preferences",
  "es": "Preferencias de Bloodhound",
  "ca": "Preferències de Bloodhound"
}
```

Canvia el `ca`, executa `herramientas/probar.sh` i torna a compilar. Les comprovacions fallen si una traducció
no té els mateixos buits (`%s`, `%1$d`…) que l'original o si un mateix text anglès es tradueix de dues maneres.

Els textos que ATAK porta escrits al codi (per exemple *"4 Items"*) van a la secció `codigo` de `ca.json`, amb
el text original com a clau.

## Limitacions

- **Encara no s'ha provat a ATAK.** El codi és el d'atak-es, que sí que s'hi ha provat, però la traducció
  catalana pot tenir textos que no caben o que en context es llegeixen malament.
- **Els avisos emergents (toasts)** els dibuixa Android a partir de la versió 11, fora d'ATAK, i no es tradueixen.
- **El que es dibuixa dins del mapa** (etiquetes de ginys sobre el mapa) no es tradueix.
- **Textos amb format** (negretes en alguns diàlegs) perden el format en traduir-se.
- Només per a **ATAK-CIV 4.6.0.5**. Amb altres versions, els textos nous es queden en anglès.

## Crèdits

- [ATAK-CIV](https://tak.gov/), del TAK Product Center, publicat sota GPL-3.0. Aquest projecte no hi està afiliat
  ni n'està avalat.

## Llicència

[GPL-3.0-or-later](LICENSE).
