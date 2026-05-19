/**
 * 
 */
window.addEventListener('scroll', function () {
  const navbar = document.querySelector('.navbar');

  if (window.scrollY > 50) {
    navbar.style.boxShadow = '0 4px 20px rgba(0,0,0,0.08)';
  } else {
    navbar.style.boxShadow = 'none';
  }
});

/* Smooth scroll offset for fixed navbar */

document.querySelectorAll('.nav-links a').forEach((anchor) => {
  anchor.addEventListener('click', function (e) {
    e.preventDefault();

    const targetId = this.getAttribute('href');

    const targetSection = document.querySelector(targetId);

    window.scrollTo({
      top: targetSection.offsetTop - 70,
      behavior: 'smooth',
    });
  });
});

/* Book Appointment Button Scroll */

const bookBtn = document.getElementById('bookBtn');

bookBtn.addEventListener('click', function () {
  const appointmentSection = document.getElementById('appointment');

  window.scrollTo({
    top: appointmentSection.offsetTop - 70,
    behavior: 'smooth',
  });
});
