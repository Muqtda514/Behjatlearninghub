// script.js - External JavaScript for Learn with Behjat
// Dynamic footer year, random hadith generator, contact form simulation

document.addEventListener("DOMContentLoaded", function() {
  // 1. Set current year in footer(s)
  const yearSpan = document.getElementById("currentYear");
  if (yearSpan) {
    yearSpan.textContent = new Date().getFullYear();
  }

  // 2. Random Hadith of the Day (for any page that includes #dynamicHadith)
  const hadithContainer = document.getElementById("dynamicHadith");
  if (hadithContainer) {
    const hadithArray = [
      "📖 “The best of you are those who learn the Quran and teach it.” — Prophet Muhammad (SAWW)",
      "🕊️ “Knowledge is the adornment of the wealthy and the treasure of the poor.” — Imam Ali (AS)",
      "🌙 “A moment of reflection is better than sixty years of worship.” — Imam Sadiq (AS)",
      "🌹 “Be like the earth: all kinds of good and evil are thrown upon it, yet it produces only goodness.” — Imam Hussain (AS)",
      "📜 “Your own soul is the greatest of trusts, so fulfill it.” — Imam Sajjad (AS)",
      "💎 “The best worship is to reflect upon Allah and His power.” — Imam Baqir (AS)"
    ];
    const randomIndex = Math.floor(Math.random() * hadithArray.length);
    hadithContainer.innerHTML = `<p class="hadith-text">✨ ${hadithArray[randomIndex]} ✨</p>`;
  }

  // 3. Contact Form handling (if present on contact page)
  const contactForm = document.getElementById("contactForm");
  const feedback = document.getElementById("formFeedback");
  if (contactForm) {
    contactForm.addEventListener("submit", function(e) {
      e.preventDefault();
      const name = document.getElementById("name")?.value.trim();
      const email = document.getElementById("email")?.value.trim();
      const message = document.getElementById("message")?.value.trim();
      if (name && email && message) {
        feedback.innerHTML = "✅ Thank you! Your message has been sent (demo). We will reply to your Gmail soon.";
        feedback.style.color = "green";
        contactForm.reset();
      } else {
        feedback.innerHTML = "⚠️ Please fill all fields before sending.";
        feedback.style.color = "#b22222";
      }
    });
  }

  // 4. Optional: console log that background image can be manually linked
  console.log("🌙 Learn with Behjat: Ready. To change background, edit style.css body background-image URL.");
});