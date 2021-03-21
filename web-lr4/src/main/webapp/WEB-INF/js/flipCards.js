$(document).ready(function () {
        $(".card").click(function () {
                $(".card-front", "#" + this.id).toggle("clip");
                $(".card-back", "#" + this.id).toggle("clip");
                var src = $(".card-front", "#" + this.id).attr('src');
                console.log(src);
                console.log(this.id);
        });
});