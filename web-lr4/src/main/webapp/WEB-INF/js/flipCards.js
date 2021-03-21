$(document).ready(function () {
        $(".card").click(function () {
                $(".card-front", "#" + this.id).toggle("clip");
                $(".card-back", "#" + this.id).toggle("clip");
                let src = $(".card-front", "#" + this.id).attr('src');

        });
});