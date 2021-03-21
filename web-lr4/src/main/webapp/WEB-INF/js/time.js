let hour = 0;
let min = 0;
let sec = 0;
let fullTime;


$(document).ready(function () {
    setTimeout(time, 1000);
});

function time() {
    sec++;


    if (sec === 3 && min === 0 && hour === 0) {
        $(".card-front").toggle("clip");
        $(".card-back").toggle("clip");
        $(".card").css("pointer-events", "auto");
    }


    if(sec === 60) {
        sec = 0;
        min++;
        if(min === 60) {
            min = 0;
            hour++;
        }
    }

    if(hour < 10) {
        if(hour < 1)
        {
            if (min < 10) {
                if (sec < 10) {
                    fullTime = "0" + min + ":0" + sec;
                } else {
                    fullTime = "0" + min + ":" + sec;
                }
            } else {
                if (sec < 10) {
                    fullTime = min + ":0" + sec;
                } else {
                    fullTime = min + ":" + sec;
                }
            }
        }
        else {
            if (min < 10) {
                if (sec < 10) {
                    fullTime = "0" + hour + ":0" + min + ":0" + sec;
                } else {
                    fullTime = "0" + hour + ":0" + min + ":" + sec;
                }
            } else {
                if (sec < 10) {
                    fullTime = "0" + hour + ":" + min + ":0" + sec;
                } else {
                    fullTime = "0" + hour + ":" + min + ":" + sec;
                }
            }
        }
    }
    else {
        if(min < 10) {
            if(sec < 10) {
                fullTime = hour + ":0" + min + ":0" + sec;
            }
            else {
                fullTime = hour + ":0" + min + ":" + sec;
            }
        }
        else {
            if(sec < 10) {
                fullTime = hour + ":" + min + ":0" + sec;
            }
            else {
                fullTime = hour + ":" + min + ":" + sec;
            }
        }
    }



    $("#time").text(fullTime)

    setTimeout(time, 1000);
}