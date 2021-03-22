let cards;

function shuffle(array) {
    let currentIndex = array.length, temporaryValue, randomIndex;

    while (0 !== currentIndex) {

        randomIndex = Math.floor(Math.random() * currentIndex);
        currentIndex -= 1;

        temporaryValue = array[currentIndex];
        array[currentIndex] = array[randomIndex];
        array[randomIndex] = temporaryValue;
    }

    return array;
}


$(document).ready(function () {
     cards = ['../img/1.jpg', '../img/2.jpg', '../img/3.jpg', '../img/4.jpg', '../img/5.jpg', '../img/6.jpg'];


    let id = 1;
    let j = 0;
    let st = [];
    let number = 2;
    for (let i = 0; i < number; i++) {
        st[i] = document.createElement("div");
        st[i].className = "card-container";
    }

    for (let i = 0; i < number; i++) {

        cards = shuffle(cards)

        cards.forEach(function(card) {

        let elem = document.createElement("div");
        elem.className = "card";
        elem.id = "card" + id;

        let front = document.createElement("IMG");
        front.src = card;
        front.className = "card-front";


        let back = document.createElement("div");
        back.className = "card-back";

        elem.appendChild(front);
        elem.appendChild(back);


        st[j].appendChild(elem);


        if ((id % cards.length) === 0)
        {
            document.querySelector('.container-container').appendChild(st[j]);
            j++;
        }

        id++;
        })
    }
});
