// small interactions
document.getElementById('year').textContent = new Date().getFullYear();

// menu toggle for small screens
const menuToggle = document.getElementById('menuToggle');
const mainNav = document.getElementById('mainNav');
if (menuToggle) {
  menuToggle.addEventListener('click', () => {
    if (mainNav.style.display === 'flex') {
      mainNav.style.display = 'none';
    } else {
      mainNav.style.display = 'flex';
      mainNav.style.flexDirection = 'column';
      mainNav.style.gap = '0.6rem';
      mainNav.style.marginTop = '1rem';
    }
  });
}

// basic "send email" — opens user's default mail client
function sendEmail(e) {
  e.preventDefault();
  const name = document.getElementById('senderName').value.trim();
  const email = document.getElementById('senderEmail').value.trim();
  const message = document.getElementById('message').value.trim();

  const subject = encodeURIComponent(Message from ${name} via portfolio);
  const body = encodeURIComponent(Name: ${name}\nEmail: ${email}\n\n${message});
  window.location.href = mailto:tachafevo79@gmail.com?subject=${subject}&body=${body};
}