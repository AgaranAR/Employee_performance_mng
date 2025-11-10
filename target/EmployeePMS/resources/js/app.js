document.addEventListener('DOMContentLoaded', function () {
  var msgElem = document.getElementById('toastMsg');
  if (msgElem && msgElem.textContent && msgElem.textContent.trim()) {
    var toast = document.getElementById('toast');
    toast.innerText = msgElem.textContent.trim();
    toast.style.display = 'block';
    toast.classList.add('show');
    setTimeout(function () {
      toast.classList.remove('show');
      toast.style.display = 'none';
    }, 4000);
  }
});
