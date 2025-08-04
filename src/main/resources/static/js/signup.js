document.getElementById('signupForm').addEventListener('submit', function(event) {
  event.preventDefault();

  const username = document.getElementById('username').value.trim();
  const password = document.getElementById('password').value.trim();

  if (!username || !password) {
    alert('Please fill in all fields');
    return;
  }

  // Example: Just show success message (replace with actual logic)
  document.getElementById('message').textContent = `User ${username} signed up successfully!`;

  this.reset();
});
