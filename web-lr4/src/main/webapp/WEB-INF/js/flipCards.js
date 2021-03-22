let click = 0;
let src1;
let id1;
let card1;

let score = 0;
let comboMultiplier = 1;
let countOfCards;
let countOfRightCards = 0;


$(document).ready(function () {
        countOfCards = document.querySelector(".container-container").childElementCount * 6 / 2;
        $(".card").click(function () {
                $(".card-front", "#" + this.id).toggle("clip");
                $(".card-back", "#" + this.id).toggle("clip");

                if (click === 0)
                {
                        src1 = $(".card-front", "#" + this.id).attr('src');
                        id1 = this.id;
                        card1 = this;
                        click++;
                } else {
                        let src2 = $(".card-front", "#" + this.id).attr('src');
                        if (src1 === src2)
                        {
                                card1.style.pointerEvents = "none";
                                this.style.pointerEvents = "none";
                                card1.style.opacity = "0.2";
                                this.style.opacity = "0.2";

                                score = score + 10 * comboMultiplier;
                                $("#score").text(score).css("font-weight", "bold");
                                comboMultiplier++;
                                countOfRightCards++;
                        }
                        else
                                {
                                        $(".card").css("pointer-events", "none");
                                        comboMultiplier = 1;
                                        $("#score").css("font-weight", "normal");

                                        setTimeout(()=>{
                                                $(".card-front", "#" + this.id).toggle("clip");
                                                $(".card-front", "#" + id1).toggle("clip");
                                                $(".card-back", "#" + this.id).toggle("clip");
                                                $(".card-back", "#" + id1).toggle("clip");
                                                $(".card").css("pointer-events", "auto");
                                                }, 1000);

                                }
                        click = 0;
                }

                if(countOfRightCards === countOfCards) {
                        let time = $("#time").text();
                        $("body").empty();

                        let elem = document.createElement("div");
                        let textYouWon = document.createElement("div");
                        let textTime = document.createElement("div");
                        let textScore = document.createElement("div");
                        let back = document.createElement("a");
                        let br = document.createElement("br");
                        let playAgain = document.createElement("a");

                        textYouWon.appendChild(document.createTextNode("Вы выиграли!"));
                        textTime.appendChild(document.createTextNode("Время игры: " + time));
                        textScore.appendChild(document.createTextNode("Набранные очки: " + score));
                        back.appendChild(document.createTextNode("Вернуться"));
                        playAgain.appendChild(document.createTextNode("Играть снова"));
                        back.setAttribute("href", "../views/index.html");
                        playAgain.setAttribute("href", "../views/cards.html");

                        elem.appendChild(textYouWon);
                        elem.appendChild(textTime);
                        elem.appendChild(textScore);
                        elem.appendChild(playAgain);
                        elem.appendChild(br);
                        elem.appendChild(back);

                        elem.id = "info";
                        document.body.append(elem);
                }
        });
});
