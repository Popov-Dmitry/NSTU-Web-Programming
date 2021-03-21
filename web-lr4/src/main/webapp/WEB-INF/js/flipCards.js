let click = 0;
let src1;
let id1;
let card1;

$(document).ready(function () {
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
                        if (src1 === src2)  // Выбрали верные картинки
                        {
                                card1.style.pointerEvents = "none";
                                this.style.pointerEvents = "none";
                                card1.style.opacity=0.2;
                                this.style.opacity=0.2;
                        }
                        else // Неверные 2 картинки
                                {
                                        setTimeout(()=>{
                                                $(".card-front", "#" + this.id).toggle("clip");
                                                $(".card-front", "#" + id1).toggle("clip");
                                                $(".card-back", "#" + this.id).toggle("clip");
                                                $(".card-back", "#" + id1).toggle("clip");
                                                }, 1000);

                                }
                        click = 0;
                }


        });
});