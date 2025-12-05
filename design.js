document.addEventListener('DOMContentLoaded', function() {
    const toggleBtn = document.querySelector('.mode-toggle');
    const rootElement = document.documentElement;

    // Simple icon update
    function updateIcon(theme) {
        if (toggleBtn) {
            toggleBtn.innerHTML = theme === 'dark' 
                ? '<i class="fa-solid fa-moon"></i>' 
                : '<i class="fa-solid fa-sun"></i>';
        }
    }

    // Load theme
    const savedTheme = localStorage.getItem('theme') || 'dark';
    rootElement.setAttribute('data-theme', savedTheme);
    updateIcon(savedTheme);

    // Toggle theme
    if (toggleBtn) {
        toggleBtn.addEventListener('click', () => {
            const currentTheme = rootElement.getAttribute('data-theme');
            const newTheme = currentTheme === 'dark' ? 'light' : 'dark';

            rootElement.setAttribute('data-theme', newTheme);
            localStorage.setItem('theme', newTheme);
            updateIcon(newTheme);

            console.log('Theme switched to:', newTheme);
        });
    }

    // BUBBLES EFFECT
    const bubblesContainer = document.querySelector('.bubbles');

    function generateBubbles() {
        if (!bubblesContainer) return;
        bubblesContainer.innerHTML = ''; 
        const totalBubbles = 40;

        for (let i = 1; i <= totalBubbles; i++) {
            const span = document.createElement('span');
            const size = Math.random() * 15 + 5;
            span.style.width = `${size}px`;
            span.style.height = `${size}px`;
            span.style.left = `${Math.random() * 100}%`;
            span.style.animationDuration = `${Math.random() * 10 + 5}s`;
            span.style.animationDelay = `${Math.random() * 5}s`;
            span.style.background = 'var(--bubble-color)';
            bubblesContainer.appendChild(span);
        }
    }
    generateBubbles();

    // GLOW CIRCLE
    const glowCircle = document.querySelector(".glow-circle");
    function triggerGlowAnimation() {
        if (!glowCircle) return;
        glowCircle.classList.add("glow-click-animate");
        glowCircle.addEventListener("animationend", () => {
            glowCircle.classList.remove("glow-click-animate");
        }, { once: true });
    }
    if (glowCircle) {
        glowCircle.addEventListener("click", triggerGlowAnimation);
        glowCircle.addEventListener("touchstart", triggerGlowAnimation);
    }

    // TYPEWRITER EFFECT
    function triggerTypewriterEffect() {
        const typewriterSpans = document.querySelectorAll('.typewriter-text');
        typewriterSpans.forEach(span => {
            // Calculate width based on text content
            const tempSpan = document.createElement('span');
            tempSpan.textContent = span.textContent;
            tempSpan.style.visibility = 'hidden';
            tempSpan.style.position = 'absolute';
            tempSpan.style.whiteSpace = 'nowrap';
            tempSpan.style.font = window.getComputedStyle(span).font;
            document.body.appendChild(tempSpan);
            
            const textWidth = tempSpan.offsetWidth;
            document.body.removeChild(tempSpan);
            
            // Set calculated width
            span.style.maxWidth = textWidth + 'px';
            span.style.animation = 
                `typing 4s steps(${span.textContent.length}, end) infinite alternate, 
                 blink-caret 0.75s step-end infinite`;
        });
    }
    triggerTypewriterEffect();

    // TAB SWITCHING
    const tabButtons = document.querySelectorAll('.tab-btn');
    const tabPanes = document.querySelectorAll('.tab-pane');

    tabButtons.forEach(button => {
        button.addEventListener('click', () => {
            const targetTabId = button.getAttribute('data-tab');

            tabButtons.forEach(btn => btn.classList.remove('active'));
            tabPanes.forEach(pane => pane.classList.add('hidden'));

            button.classList.add('active');

            const targetPane = document.getElementById(targetTabId);
            if (targetPane) targetPane.classList.remove('hidden');
        });
    });

    // EDUCATION CARD EXPAND/COLLAPSE
    const educationCards = document.querySelectorAll('.education-card');
    
    educationCards.forEach(card => {
        card.addEventListener('click', function(e) {
            const isExpanded = this.classList.contains('expanded');

            // If already expanded, collapse it and reveal all cards
            if (isExpanded) {
                this.classList.remove('expanded');
                const expandedContent = this.querySelector('.card-expanded');
                if (expandedContent) expandedContent.classList.remove('show');

                educationCards.forEach(otherCard => {
                    otherCard.classList.remove('hidden-card');
                });

                return;
            }
// Add this logic to your design.js file
document.addEventListener('DOMContentLoaded', () => {
    // ... (Your bubble generation script is already here) ...

    function setupCardToggle(cardSelector) {
        document.querySelectorAll(cardSelector).forEach(card => {
            // Check if the card has expanded content before setting up listener
            const expandedContent = card.querySelector('.card-expanded');
            if (expandedContent) {
                card.addEventListener('click', () => {
                    const isExpanded = card.classList.contains('expanded');

                    // 1. Collapse all cards in the current section
                    card.closest('.education-container').querySelectorAll(cardSelector).forEach(c => {
                        c.classList.remove('expanded');
                        c.querySelector('.card-expanded').style.display = 'none';
                        c.querySelector('.card-content').style.display = 'block'; // Show summary
                    });

                    // 2. If it wasn't expanded, expand the clicked card
                    if (!isExpanded) {
                        card.classList.add('expanded');
                        expandedContent.style.display = 'block'; // Show details
                        card.querySelector('.card-content').style.display = 'none'; // Hide summary
                    }
                });
            }
        });
    }

    // Apply the toggle logic to both Education and Project cards
    setupCardToggle('.education-card'); 
});
            // Hide other cards and collapse their content
            educationCards.forEach(otherCard => {
                if (otherCard === this) return;
                otherCard.classList.add('hidden-card');
                otherCard.classList.remove('expanded');
                const otherExpanded = otherCard.querySelector('.card-expanded');
                if (otherExpanded) otherExpanded.classList.remove('show');
            });

            // Expand the clicked card
            this.classList.add('expanded');
            const expandedContent = this.querySelector('.card-expanded');
            if (expandedContent) expandedContent.classList.add('show');
        });
    });

    
});
