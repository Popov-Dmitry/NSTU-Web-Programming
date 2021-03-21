function shuffle(array) {
    let currentIndex = array.length, temporaryValue, randomIndex;

    // While there remain elements to shuffle...
    while (0 !== currentIndex) {

        // Pick a remaining element...
        randomIndex = Math.floor(Math.random() * currentIndex);
        currentIndex -= 1;

        // And swap it with the current element.
        temporaryValue = array[currentIndex];
        array[currentIndex] = array[randomIndex];
        array[randomIndex] = temporaryValue;
    }

    return array;
}

$(document).ready(function () {
    let cards = ["../img/1.jpg", '../img/2.jpg', '../img/3.jpg', '../img/4.jpg'];

    cards = shuffle(cards)

    let id = 0;

    cards.forEach(function(card) {

        var elem = document.createElement("div");
        elem.className = "card";
        elem.id = "card" + id;

        var front = document.createElement("IMG");
        front.src = card;
        front.className = "card-front";


        var back = document.createElement("div");
        //back.appendChild(document.createTextNode(""));
        back.className = "card-back";

        elem.appendChild(front);
        elem.appendChild(back);


        document.querySelector('.card-container').appendChild(elem);
        id++;
    })
});