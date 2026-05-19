<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />

    <title>Sampang Hospital</title>

    <link rel="stylesheet" href="css/home.css" />
    <script src="js/home.js"></script>

    <link
      href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap"
      rel="stylesheet"
    />
  </head>

  <body>
    <!-- ================= NAVBAR ================= -->

    <header class="navbar">
      <div class="container">
       <div class="logo-section">

    <img src="${pageContext.request.contextPath}/images/logo.png"
         class="logo">

    <span>SAMPANG HOSPITAL</span>

</div>

        <nav class="nav-links">
          <a href="#home">Home</a>
          <a href="#departments">Departments</a>
          <a href="#doctors">Doctors</a>
          <a href="#services">Services</a>
          <a href="#contact">Contact</a>
        </nav>

        <div class="nav-buttons">
          <button class="btn-secondary"> Emergency </button>

          <form action="${pageContext.request.contextPath}/login" method="get">
    		<button type="submit" class="btn-primary">Login</button>
		  </form>
        </div>
      </div>
    </header>

    <!-- ================= HERO SECTION ================= -->

    <section class="hero" id="home">
      <div class="hero-content">
        <h1>
          Advanced Healthcare <br />
          With Compassion
        </h1>

        <p>
          Sampang Hospital provides trusted medical care, emergency services,
          modern facilities, and experienced doctors for your family.
        </p>

        <div class="hero-buttons">
          <button class="btn-primary" id="bookBtn"> Book Appointment </button>
        </div>
      </div>

      <div class="hero-image">
        <img
          src="https://images.unsplash.com/photo-1519494026892-80bbd2d6fd0d?q=80&w=1400&auto=format&fit=crop"
          alt="Hospital"
        />
      </div>
    </section>

    <!-- ================= STATS ================= -->

    <section class="stats">
      <div class="stat-card">
        <h2>1+</h2>
        <p>Specialist Doctors</p>
      </div>

      <div class="stat-card">
        <h2>10K+</h2>
        <p>Happy Patients</p>
      </div>

      <div class="stat-card">
        <h2>24/7</h2>
        <p>Emergency Support</p>
      </div>

      <div class="stat-card">
        <h2>15+</h2>
        <p>Medical Departments</p>
      </div>
    </section>

    <!-- ================= DEPARTMENTS ================= -->

    <!-- ================= DEPARTMENTS ================= -->

    <section class="departments" id="departments">
      <div class="section-title">
        <h2>Our Departments</h2>

        <p>Professional healthcare services with modern facilities.</p>
      </div>

      <div class="department-table-wrapper">
        <table class="department-table">
          <thead>
            <tr>
              <th>Department Name</th>
              <th>Description</th>
            </tr>
          </thead>

          <tbody>
            <tr>
              <td>General Medicine</td>
              <td>Common illness and regular check-ups</td>
            </tr>

            <tr>
              <td>Cardiology</td>
              <td>Heart and cardiovascular care</td>
            </tr>

            <tr>
              <td>Orthopedics</td>
              <td>Bone and joint care</td>
            </tr>

            <tr>
              <td>Pediatrics</td>
              <td>Child healthcare services</td>
            </tr>

            <tr>
              <td>Gynecology</td>
              <td>Women health and maternity care</td>
            </tr>

            <tr>
              <td>Neurology</td>
              <td>Brain and nervous system care</td>
            </tr>

            <tr>
              <td>Emergency</td>
              <td>24/7 accident and emergency care</td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>

    <!-- ================= DOCTORS ================= -->

    <section class="doctors" id="doctors">
      <div class="section-title">
        <h2>Our Specialists</h2>

        <p> Meet our experienced and trusted doctors. </p>
      </div>

      <div class="doctor-grid">
        <div class="doctor-card">
          <img
            src="https://images.unsplash.com/photo-1612349317150-e413f6a5b16d?q=80&w=1000&auto=format&fit=crop"
            alt="Doctor"
          />

          <h3>Dr. Ram Sharma</h3>

          <p>Cardiologist</p>
        </div>

        <div class="doctor-card">
          <img
            src="https://images.unsplash.com/photo-1559839734-2b71ea197ec2?q=80&w=1000&auto=format&fit=crop"
            alt="Doctor"
          />

          <h3>Dr. Inesh Yadav</h3>

          <p>Neurologist</p>
        </div>

        <div class="doctor-card">
          <img
            src="https://images.unsplash.com/photo-1594824476967-48c8b964273f?q=80&w=1000&auto=format&fit=crop"
            alt="Doctor"
          />

          <h3>Dr. yuden Gurung</h3>

          <p>Pediatrician</p>
        </div>
      </div>
    </section>

    <!-- ================= EMERGENCY ================= -->

    <section class="emergency" id="services">
      <h2> 24/7 Emergency Services </h2>

      <p> Immediate medical attention whenever you need it. </p>

      <button class="btn-primary"> Call Emergency </button>
    </section>

    <!-- ================= APPOINTMENT ================= -->

    <section class="appointment" id="appointment">
      <div class="section-title">
        <h2>Book Appointment</h2>

        <p> Schedule your hospital visit easily. </p>
      </div>

      <form class="appointment-form">
        <input type="text" placeholder="Full Name" />

        <input type="email" placeholder="Email Address" />

        <input type="text" placeholder="Phone Number" />

        <select>
          <option>Select Department</option>
          <option>General Medicine</option>
          <option>Cardiology</option>
          <option>Neurology</option>
          <option>Orthopedics</option>
          <option>Gynecology</option>
          <option>Pediatrics</option>
        </select>

        <textarea placeholder="Message"></textarea>

        <button class="btn-primary"> Submit Appointment </button>
      </form>
    </section>

    <!-- ================= FOOTER ================= -->

    <footer class="footer" id="contact">
      <div class="footer-grid">
        <div>
          <h3>Sampang Hospital</h3>

          <p> Trusted healthcare provider in Nepal. </p>
        </div>

        <div>
          <h3>Departments</h3>

          <p>General Medicine</p>
          <p>Cardiology</p>
          <p>Neurology</p>
          <p>Orthopedics</p>
          <p>Gynecology</p>
          <p>Pediatrics</p>
        </div>

        <div>
          <h3>Contact</h3>

          <p>9860167285</p>
          <p>rai391748@gmail</p>

          <p>Kathmandu, Nepal</p>
        </div>
      </div>

      <div class="footer-bottom">
        © 2026 Sampang Hospital. All Rights Reserved.
      </div>
    </footer>

    <script src="test.js"></script>
  </body>
</html>
