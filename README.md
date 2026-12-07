# Síkidomok

Java konzolos alkalmazás, amely fájlból beolvasott síkidomokról (kör, négyzet, szabályos háromszög, szabályos hatszög) megmondja, hány tartalmaz egy megadott pontot.

## Jellemzők

- Objektumorientált felépítés: absztrakt `Sikidom` ősosztály, leszármazottak: `Kor`, `Negyzet`, `SzabalyosHaromszog`, `SzabalyosHatszog`, valamint a `Pont` osztály
- Bemeneti fájl beolvasása hibakezeléssel (hibás fájl: `hibas.txt`)
- JUnit tesztek minden osztályhoz és a főprogramhoz
- Dokumentáció: `dokumentacio.pdf`

## Bemeneti fájl formátuma

Az első sor az alakzatok száma, utána soronként egy alakzat: típus (`c` kör, `s` négyzet, `t` háromszög, `h` hatszög), a középpont két koordinátája és a méret. Példák: `input.txt`, `input1.txt`, `input2.txt`, `input3.txt`.

## Futtatás (JDK 17 vagy újabb, Maven)

    mvn compile exec:java
    mvn test

## Technológiák

Java, Maven, JUnit
