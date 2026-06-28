const questions = [
    // Easy Level
    { prompt: "Do you believe?", options: ["I believe", "I don’t believe", "I might believe", "I don’t care"], correct: 0, level: "EASY" },
    { prompt: "What number marks Eleven?", options: ["001", "010", "011", "111"], correct: 2, level: "EASY" },
    { prompt: "I am the dark reflection of your world.", options: ["Hawkins Lab", "Russia Base", "Upside Down", "Starcourt Mall"], correct: 2, level: "EASY" },
    { prompt: "What game inspires their strategies?", options: ["Chess", "Dungeons & Dragons", "Monopoly", "Clue"], correct: 1, level: "EASY" },
    { prompt: "Which town is cursed?", options: ["Salem", "Hawkins", "Hill Valley", "Riverdale"], correct: 1, level: "EASY" },
    { prompt: "I control many, but I am one.", options: ["Demogorgon", "Vecna", "Mind Flayer", "Billy"], correct: 2, level: "EASY" },
    { prompt: "What lab opened the gate?", options: ["MIT Lab", "Hawkins Lab", "NASA Lab", "Russian Lab"], correct: 1, level: "EASY" },
    { prompt: "What does Dustin call his group of friends?", options: ["The party", "D&D crew", "The fellowship", "The demodogs"], correct: 0, level: "EASY" },
    { prompt: "What’s Eleven’s favourite things to munch on?", options: ["Eggos", "Pringles", "Lays", "Oreos"], correct: 0, level: "EASY" },
    { prompt: "Who's the Russian prison guard who helps Hopper?", options: ["Dimitri", "No One", "Enzo", "Grigori"], correct: 1, level: "EASY" },
    
    // Middle Level
    { prompt: "What’s the real name of Eleven?", options: ["Rosie", "Jane", "Emma", "Sarah"], correct: 1, level: "MEDIUM" },
    { prompt: "If all creatures fall when one dies, what system is this?", options: ["Chain reaction", "Hive mind", "Loop system", "Echo system"], correct: 1, level: "MEDIUM" },
    { prompt: "What is Eleven’s power scientifically closest to?", options: ["Teleportation", "Telekinesis", "Invisibility", "Time control"], correct: 1, level: "MEDIUM" },
    { prompt: "What’s the real name of Vecna?", options: ["Victor Creel", "Henry Cavil", "Henry Creel", "Peter Ballard"], correct: 2, level: "MEDIUM" },
    { prompt: "Which song saves Max from Vecna?", options: ["Should i stay or should i go", "Material girl", "Running up that hill", "Every breath you take"], correct: 2, level: "MEDIUM" },
    { prompt: "What message does Will send via Morse Code (.-. .-.. --- ... . / --. .- - .)?", options: ["RUN AWAY", "HE IS HERE", "CLOSE GATE", "KILL ME"], correct: 2, level: "MEDIUM" },
    { prompt: "What is the location of the secret underground NINA facility?", options: ["Missile silo in Nevada", "Abandoned mine in Utah", "Fallout shelter in Arizona", "Bunker in New Mexico"], correct: 0, level: "MEDIUM" },
    { prompt: "When Eleven is in the 'Void', what is usually on the floor?", options: ["Grass", "Shallow Water", "Sand", "Red Lava"], correct: 1, level: "MEDIUM" },
    { prompt: "What do the boys call their science teacher?", options: ["Mr. Wheeler", "Mr. Clarke", "Mr. Brenner", "Mr. Hopper"], correct: 1, level: "MEDIUM" },
    { prompt: "Who said 'Code red? I got a code for you instead. It's called code shut-your-mouth'?", options: ["Eleven", "Mike", "Erica", "Dustin"], correct: 2, level: "MEDIUM" },

    // Hard Level
    { prompt: "Reverse me, decode me, fear me: 414E434556 (Hex -> Reverse Logic)", options: ["VECNA", "ANCVE", "ELEVEN", "CREEL"], correct: 0, level: "HARD" },
    { prompt: "Why does Vecna show visions before attacking?", options: ["Testing victims", "Opening portals", "Breaking mental stability", "Time delay"], correct: 2, level: "HARD" },
    { prompt: "The gate behaves like a shortcut in spacetime. What concept is this?", options: ["Black hole", "Wormhole", "Time loop", "Echo field"], correct: 1, level: "HARD" },
    { prompt: "Kali = 008 = ???? (Binary Conversion)", options: ["1000", "1011", "1100", "1110"], correct: 0, level: "HARD" },
    { prompt: "The only way out… requires the car that lasts.", options: ["1983 BMW 733i", "Porsche 911", "Ford Mustang GTD", "Lamborghini Miura"], correct: 0, level: "HARD" },
    { prompt: "When Eleven touches the wall, it stretches. This suggests:", options: ["Solid matter", "Elastic membrane between dimensions", "Gas expansion", "Liquid pressure"], correct: 1, level: "HARD" },
    { prompt: "Why do clocks behave strangely near the gate?", options: ["Gravity loss", "Sound interference", "Time dilation", "Memory glitch"], correct: 2, level: "HARD" },
    { prompt: "What triggers Vecna’s curse?", options: ["Anger", "Fear & trauma", "Light", "Noise"], correct: 1, level: "HARD" },
    { prompt: "Who is Will’s crush?", options: ["Mike", "Eleven", "Dustin", "Max"], correct: 0, level: "HARD" },
    { prompt: "Suzie to Dustin: What is the constant that governs the quantum world?", options: ["6.6260725", "6.6266900", "6.62607004", "6.62607034"], correct: 2, level: "HARD" }
];

const multipliers = { EASY: 1, MEDIUM: 2, HARD: 3 };
let gameState = { playerName: "", selectedQuestions: [], currentIndex: 0, score: 0 };

document.addEventListener('click', () => {
    const intro = document.getElementById('vecna-intro');
    if (intro && intro.paused) intro.play().catch(() => {});
}, { once: true });

document.querySelectorAll('.btn-diff').forEach(button => {
    button.addEventListener('click', () => {
        gameState.playerName = document.getElementById('player-name').value || "Agent X";
        const bgMusic = document.getElementById('bg-music');
        if(bgMusic) bgMusic.play();
        startQuiz(button.getAttribute('data-level'));
    });
});

function startQuiz(level) {
    gameState.selectedQuestions = level === "MIXED" 
        ? [...questions].sort(() => 0.5 - Math.random())
        : questions.filter(q => q.level === level).sort(() => 0.5 - Math.random());
    
    gameState.currentIndex = 0;
    gameState.score = 0;
    document.getElementById('start-screen').classList.add('hidden');
    document.getElementById('result-screen').classList.add('hidden');
    document.getElementById('game-screen').classList.remove('hidden');
    showQuestion(true);
}

function showQuestion(isFirst = false) {
    const q = gameState.selectedQuestions[gameState.currentIndex];
    const card = document.getElementById('question-card');

    if(!isFirst) {
        card.classList.add('flip-out');
        setTimeout(() => {
            updateUI(q);
            card.classList.remove('flip-out');
            card.classList.add('flip-in');
            setTimeout(() => card.classList.remove('flip-in'), 400);
        }, 400);
    } else {
        updateUI(q);
    }
}

function updateUI(q) {
    document.getElementById('question-text').innerText = q.prompt;
    document.getElementById('difficulty-label').innerText = `[ SIGNAL: ${q.level} ]`;
    document.getElementById('question-count').innerText = `TRANSMISSION ${gameState.currentIndex + 1} / ${gameState.selectedQuestions.length}`;
    document.getElementById('progress-bar').style.width = `${(gameState.currentIndex / gameState.selectedQuestions.length) * 100}%`;

    const container = document.getElementById('options-container');
    container.innerHTML = '';
    q.options.forEach((opt, i) => {
        const btn = document.createElement('button');
        btn.innerText = `[${String.fromCharCode(65 + i)}] ${opt}`;
        btn.onclick = () => handleAnswer(i);
        container.appendChild(btn);
    });
}

function handleAnswer(index) {
    const q = gameState.selectedQuestions[gameState.currentIndex];
    if (index === q.correct) {
        gameState.score += 10 * multipliers[q.level];
        const correctSound = document.getElementById('sfx-correct');
        if(correctSound) correctSound.play();
    } else {
        const wrongSound = document.getElementById('sfx-wrong');
        if(wrongSound) wrongSound.play();
    }

    gameState.currentIndex++;
    if (gameState.currentIndex < gameState.selectedQuestions.length) showQuestion(false);
    else setTimeout(showResults, 800);
}

function showResults() {
    document.getElementById('game-screen').classList.add('hidden');
    document.getElementById('result-screen').classList.remove('hidden');
    
    const max = gameState.selectedQuestions.reduce((acc, q) => acc + (10 * multipliers[q.level]), 0);
    const pct = (gameState.score / max) * 100;
    
    if (pct >= 60) {
        const winVoice = document.getElementById('voice-win');
        if(winVoice) winVoice.play(); 
    } else {
        const failVoice = document.getElementById('voice-fail');
        if(failVoice) failVoice.play();
    }

    document.getElementById('result-stats').innerHTML = `
        <p>OPERATIVE: <strong class="red-text">${gameState.playerName}</strong></p>
        <p>ACCURACY: ${pct.toFixed(1)}%</p>
        <h2 class="logo-small animate-pulseGlow">${getRank(pct)}</h2>
    `;
}

function getRank(pct) {
    if (pct >= 90) return "MIND-FLAYER SLAYER";
    if (pct >= 60) return "HAWKINS HERO";
    return "LOST IN VOID";
}

document.getElementById('retry-btn').addEventListener('click', () => {
    document.getElementById('result-screen').classList.add('hidden');
    document.getElementById('start-screen').classList.remove('hidden');
});