//1
class KontoBankowe {
    #saldo;

    constructor(poczatkoweSaldo = 0) {
        this.#saldo = poczatkoweSaldo;
    }

    deposit(amount) {
        if (amount > 0) {
            this.#saldo += amount;
        }
    }

    withdraw(amount) {
        if (amount > 0 && amount <= this.#saldo) {
            this.#saldo -= amount;
        }
    }

    get saldo() {
        return this.#saldo;
    }
}



//2
class Osoba {
    static przedstawSie(imie, nazwisko) {
        if (nazwisko === undefined) {
            return `Mam na imię ${imie}`;
        } else {
            return `Nazywam się ${imie} ${nazwisko}`;
        }
    }
}

//3
const Osoba = {
    oceny: [],
    powitanie() {
        return "Cześć";
    },
    sredniaOcen() {
        if (this.oceny.length === 0) return 0;
        const suma = this.oceny.reduce((a, b) => a + b, 0);
        return suma / this.oceny.length;
    }
};

const Uczen = Object.create(Osoba);
Uczen.oceny = [4, 5, 3, 4, 5];


//4
class SrodekTransportu {
    constructor() {
        if (this.constructor === SrodekTransportu) {
            throw new Error("Klasa jest abstrakcyjna");
        }
    }

    poruszajSie() {
        throw new Error("Metoda abstrakcyjna");
    }
}

class Samolot extends SrodekTransportu {
    poruszajSie() {
        return "Lecę w powietrzu";
    }
}

class Auto extends SrodekTransportu {
    poruszajSie() {
        return "Jadę po drodze";
    }
}

class Lodz extends SrodekTransportu {
    poruszajSie() {
        return "Płynę po wodzie";
    }
}


//5
class Psowate {
    dajGlos() {
        return "Dźwięk psowatych";
    }
}

class Pies extends Psowate {
    dajGlos() {
        return "Hau hau";
    }
}

class Wilk extends Psowate {
    dajGlos() {
        return "Auuuu";
    }
}

class Szczeniak extends Pies {
    dajGlos() {
        return "Hau hau (cichsze)";
    }
}

//5 z prototypami
const Psowate = {
    dajGlos() {
        return "Dźwięk psowatych";
    }
};

const Pies = Object.create(Psowate);
Pies.dajGlos = function() {
    return "Hau hau";
};

const Wilk = Object.create(Psowate);
Wilk.dajGlos = function() {
    return "Auuuu";
};

const Szczeniak = Object.create(Pies);
Szczeniak.dajGlos = function() {
    return "Hau hau (cichsze)";
};


//6
class Artysta {
    constructor() {
        if (this.constructor === Artysta) {
            throw new Error("Klasa jest abstrakcyjna");
        }
    }

    tworzDzielo() {
        throw new Error("Metoda abstrakcyjna");
    }

    kontempluj() {
        throw new Error("Metoda abstrakcyjna");
    }
}

class Rzezbiaz extends Artysta {
    tworzDzielo() {
        return "Rzeźbię w marmurze";
    }

    kontempluj() {
        return "Myślę o formie i przestrzeni";
    }
}

class Malarz extends Artysta {
    tworzDzielo() {
        return "Maluję obraz";
    }

    kontempluj() {
        return "Rozmyślam o kolorach i kompozycji";
    }
}

class Pisarz extends Artysta {
    tworzDzielo() {
        return "Piszę powieść";
    }

    kontempluj() {
        return "Rozważam sens ludzkiej egzystencji";
    }
}

//7
class Uzytkownik {
    static listaUzytkownikow = [];

    constructor(imie, email, haslo) {
        this.imie = imie;
        this.email = email;
        this.haslo = haslo;
        
        if (!this.walidujHaslo(haslo)) {
            throw new Error("Hasło musi mieć min. 8 znaków i zawierać litery i cyfry");
        }
        
        Uzytkownik.listaUzytkownikow.push(this);
    }

    walidujHaslo(haslo) {
        const maLitere = /[a-zA-Z]/.test(haslo);
        const maCyfre = /\d/.test(haslo);
        return haslo.length >= 8 && maLitere && maCyfre;
    }

    static zaladujZFormularza(formData) {
        const imie = formData.get('imie');
        const email = formData.get('email');
        const haslo = formData.get('haslo');
        
        return new Uzytkownik(imie, email, haslo);
    }
}

//8
class KalkulatorProsty {
    static dodaj(a, b) {
        return a + b;
    }

    static odejmij(a, b) {
        return a - b;
    }

    static pomnoz(a, b) {
        return a * b;
    }

    static podziel(a, b) {
        if (b === 0) {
            throw new Error("Nie można dzielić przez zero");
        }
        return a / b;
    }

    static procent(zLiczby, procent) {
        return (zLiczby * procent) / 100;
    }

    static pierwiastkuj(a) {
        return Math.sqrt(a);
    }
}