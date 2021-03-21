$(document).ready(function () {
        $(".card").click(function () {
                $(".card-front").toggle("clip");
                $(".card-back").toggle("clip");
        });
});