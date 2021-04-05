
function startAjax(url){
    var request;
    if(window.XMLHttpRequest){
        request = new XMLHttpRequest();
    } else if(window.ActiveXObject){
        request = new ActiveXObject("Microsoft.XMLHTTP");
    } else {
        return;
    }

    request.onreadystatechange = function() {
                if(request.status===200) {

                    var select = request.responseXML.getElementsByTagName("select")[0].children;
                    var option = select[0];
                    var data = option.children;
                    for (var i = 0; i < data.length; i++) {
                        document.getElementById("select_2").appendChild(data[i]);
                    }
                }
                else if(request.status===404) {
                    alert("Ошибка: запрашиваемый скрипт не найден!");
                }
                else alert("Ошибка: сервер вернул статус: "+ request.status);

    }
    request.open ('GET', url, true);
    request.send ('');
}
