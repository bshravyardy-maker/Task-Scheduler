let tasks = [];

function addTask() {
    let id = document.getElementById("taskId").value;
    let deadline = parseInt(document.getElementById("deadline").value);
    let profit = parseInt(document.getElementById("profit").value);

    if (!id || isNaN(deadline) || isNaN(profit)) {
        alert("Enter all fields correctly!");
        return;
    }

    tasks.push({ id, deadline, profit });

    document.getElementById("output").innerHTML += 
        "Added: " + id + " (Deadline=" + deadline + ", Profit=" + profit + ")<br>";

    document.getElementById("taskId").value = "";
    document.getElementById("deadline").value = "";
    document.getElementById("profit").value = "";
}

function scheduleTasks() {

    if (tasks.length === 0) {
        alert("No tasks added!");
        return;
    }

    // Sort by profit (descending)
    tasks.sort((a, b) => b.profit - a.profit);

    let maxDeadline = Math.max(...tasks.map(t => t.deadline));
    let schedule = new Array(maxDeadline + 1).fill(null);

    // Greedy scheduling
    tasks.forEach(task => {
        for (let slot = task.deadline; slot > 0; slot--) {
            if (schedule[slot] === null) {
                schedule[slot] = task;
                break;
            }
        }
    });

    let result = "<h3>Scheduled Tasks:</h3>";
    let totalProfit = 0;

    for (let i = 1; i < schedule.length; i++) {
        if (schedule[i]) {
            result += "Slot " + i + " → " + schedule[i].id + "<br>";
            totalProfit += schedule[i].profit;
        }
    }

    result += "<br><b>Total Profit: " + totalProfit + "</b>";

    document.getElementById("output").innerHTML = result;
}