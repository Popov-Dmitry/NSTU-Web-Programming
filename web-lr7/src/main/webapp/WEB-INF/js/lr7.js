let isChanged = false;

function startAjax(url, value){
    let request;
    if(window.XMLHttpRequest){
        request = new XMLHttpRequest();
    } else if(window.ActiveXObject){
        request = new ActiveXObject("Microsoft.XMLHTTP");
    } else {
        return;
    }

    if(value !== "choose" && !isChanged) {
        isChanged = true;
        document.getElementById("select_1").children[0].remove();
    }

    request.onreadystatechange = function() {

                if(request.status===200 && request.readyState === 4) {
                    let data = request
                        .responseXML
                        .getElementsByTagName("select")[0]
                        .children[value]
                        .children;

                    document.getElementById("select_2").innerHTML = "";
                    for (var i = 0; i < data.length; i++) {
                        let opt = document.createElement("option");
                        opt.textContent = data[i].textContent;
                        document.getElementById("select_2").appendChild(opt);
                    }
                }
                else if(request.status===404) {
                    alert("Ошибка: запрашиваемый скрипт не найден!");
                }

    }
    request.open ('GET', url, true);
    request.send ('');
}
