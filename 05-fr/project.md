# System aukcyjny

## Wprowadzenie

Specyfikacja wymagań funkcjonalnych w ramach informatyzacji procesu sprzedaży produktów w oparciu o mechanizm aukcyjny. 

## Procesy biznesowe

---
<a id="bc1"></a>
### BC1: Sprzedaż aukcyjna 

**Aktorzy:** [Sprzedający](#ac1), [Kupujący](#ac2)

**Opis:** Proces biznesowy opisujący sprzedaż za pomocą mechanizmu aukcyjnego. |

**Scenariusz główny:**
1. [Sprzedający](#ac1) wystawia produkt na aukcję. ([UC1](#uc1))
2. [Kupujący](#ac2) oferuje kwotę za produkt wyższą od aktualnie najwyższej oferty. ([BR1](#br1))
3. [Kupujący](#ac2) wygrywa aukcję ([BR2](#br2))
4. [Kupujący](#ac2) przekazuje należność Sprzedającemu.
5. [Sprzedający](#ac1) przekazuje produkt Kupującemu.

**Scenariusze alternatywne:** 

2.A. Oferta Kupującego została przebita, a [Kupujący](#ac2) pragnie przebić aktualnie najwyższą ofertę.
* 2.A.1. Przejdź do kroku 2.

3.A. Czas aukcji upłynął i [Kupujący](#ac2) przegrał aukcję. ([BR2](#br2))
* 3.A.1. Koniec przypadku użycia.

---

## Aktorzy

<a id="ac1"></a>
### AC1: Sprzedający

Osoba oferująca towar na aukcji.

<a id="ac2"></a>
### AC2: Kupujący

Osoba chcąca zakupić produkt na aukcji.


## Przypadki użycia poziomu użytkownika

### Aktorzy i ich cele

[Sprzedający](#ac1):
* [UC1](#uc1): Wystawienie produktu na aukcję
* [UC4](#uc4): Finalizacja transakcji
* [UC7](#uc7): Zarządzanie swoimi aukcjami

* ...

[Kupujący](#ac2)
* [UC2](#uc2): Przeglądanie aukcji
* [UC3](#uc3): Złożenie oferty
* [UC4](#uc4): Finalizacja transakcji


---
<a id="uc1"></a>
### UC1: Wystawienie produktu na aukcję

**Aktorzy:** [Sprzedający](#ac1)

**Scenariusz główny:**
1. [Sprzedający](#ac1) zgłasza do systemu chęć wystawienia produktu na aukcję.
2. System prosi o podanie danych produktu i ceny wywoławczej.
3. [Sprzedający](#ac1) podaje dane produktu oraz cenę wywoławczą.
4. System weryfikuje poprawność danych.
5. System informuje o pomyślnym wystawieniu produktu na aukcję.

**Scenariusze alternatywne:** 

4.A. Podano niepoprawne lub niekompletne dane produktu.
* 4.A.1. System informuje o błędnie podanych danych.
* 4.A.2. Przejdź do kroku 2.

---

<a id="uc2"></a>
### UC2: Przeglądanie aukcji

**Aktorzy:** [Sprzedający](#ac1), [Kupujący](#ac2), ...

**Scenariusz główny:**
1. Kupujący otwiera listę dostępnych aukcji.
2. System wyświetla listę aktywnych aukcji.
3. Kupujący wybiera konkretną aukcję.
4. System wyświetla szczegóły aukcji.

**Scenariusze alternatywne:** 

1.A. Brak alernatywnych aukcji
* 1.A.1. System wyświetla komunikat "Brak dostępnych aukcji"
4.A. Aukcja wygasła
* 4.A.1. System wyświetla informację, że aukcja została zakończona.


<a id="uc3"></a>
### UC3: Złożenie oferty

**Aktorzy:** [Sprzedający](#ac1), [Kupujący](#ac2), ...

**Scenariusz główny:**
1.	Kupujący otwiera stronę aukcji.
2.	System wyświetla aktualną najwyższą ofertę.
3.	Kupujący wprowadza kwotę oferty.
4.	System sprawdza zgodność z regułami licytacji.
5.	System zapisuje ofertę i aktualizuje najwyższą kwotę.

**Scenariusze alternatywne:** 

4.A. Oferta jest zbyt niska.
*4 .A.1. System odrzuca ofertę i wskazuje minimalną dopuszczalną wartość.

5.A. Aukcja wygasła.
* 5.A.1. System odrzuca ofertę i informuje o zakończeniu aukcji.

<a id="uc3"></a>
### UC4: Finalizacja transakcji

**Aktorzy:** [Sprzedający](#ac1), [Kupujący](#ac2), ...

**Scenariusz główny:**
1.	Aukcja dobiega końca.
2.	System identyfikuje najwyższą ofertę i wygrywającego kupującego.
3.	System informuje sprzedającego i kupującego o wyniku aukcji.
4.	Kupujący potwierdza chęć zakupu.
5.	Sprzedający potwierdza gotowość do realizacji transakcji.

**Scenariusze alternatywne:** 

4.A. Kupujący nie potwierdza zakupu.
* 4.A.1. System zgłasza problem i informuje sprzedającego.

5.A. Sprzedający odrzuca transakcję.
* 5.A.1. System informuje kupującego o anulowaniu.

---

## Obiewkty biznesowe (inaczje obiekty dziedzinowe lub informatycjne)

### BO1: Aukcja

Aukcja jest formą zawierania transakcji kupna-sprzedaży, w której Sprzedający określa cenę wywoławczą produktu, natomiast Kupujący mogą oferować własną ofertę zakupu każdorazowo proponując kwotę wyższą od aktualnie oferowanej kwoty. Aukcja kończy się po upływie określonego czasu. Jeśli złożona została co najmniej jedna oferta zakupy produkt nabywa ten Kupujący, który zaproponował najwyższą kwotę. 

### BO2: Produkt

Fizyczny lub cyfrowy obiekt, który ma zostać sprzedany w ramach aukcji.

## Reguły biznesowe

<a id="br1"></a>
### BR1: Złożenie oferty

Złożenie oferty wymaga zaproponowania kwoty wyższej niż aktualnie oferowana o minimum 1,00 PLN.


<a id="br2"></a>
### BR2: Rozstrzygnięcie aukcji

Aukcję wygrywa ten z [Kupujący](#ac2)ch, który w momencie jej zakończenia (upłynięcia czasu) złożył najwyższą ofertę.

## Macierz CRUDL


| Przypadek użycia                                  | Aukcja | Ofera   | Produkt | Użytkownik | 
| ------------------------------------------------- | ------ | ------- | ---     | ---------- |
| UC1: Wystawienia produktu na aukcję               |    C   |    -    |   R     |      R     |
| UC2: Przeglądanie aukcji                          |  R/L   |    -    |   -     |      -     |
| UC3: Złożenie oferty                              |  R     |    C    |   -     |      R     |
| UC4: Finalizacja transakcji                       |  R/U   |    U    |   -     |      R     |
| UC7: Zarządzanie swoimi aukcjami                  |  U/D   |    -    |   -     |      R     |


Brakujące przypadki użycia

Na podstawie macierzy CRUD(L) zidentyfikowano dodatkowe potrzebne przypadki użycia:
	•	UC5: Rejestracja użytkownika
	•	UC6: Logowanie użytkownika
	•	UC8: Usunięcie aukcji
	•	UC9: Edycja aukcji
	•	UC10: Podgląd swoich ofert (kupujący)
