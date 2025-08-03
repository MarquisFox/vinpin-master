document.addEventListener("DOMContentLoaded", function () {
  // Общие данные
  const months = ["Янв", "Фев", "Мар", "Апр", "Май", "Июн"];
  const colors = {
    positive: "#4BC0C0",
    negative: "#FF6384",
    neutral: "#FFCE56",
  };
  // 1. Позитивные звонки
  new Chart(document.getElementById("positiveCallsChart"), {
    type: "doughnut",
    data: {
      labels: ["Позитивные", "Другие"],
      datasets: [
        {
          data: [65, 35],
          backgroundColor: [colors.positive, "#f1f1f1"],
          borderWidth: 0,
        },
      ],
    },
    options: getPieOptions("Позитивные звонки"),
  });

  new Chart(document.getElementById("positiveTrendChart"), {
    type: "line",
    data: {
      labels: months,
      datasets: [
        {
          label: "Позитивные",
          data: [45, 52, 60, 58, 62, 65],
          borderColor: colors.positive,
          tension: 0.3,
          fill: false,
        },
      ],
    },
    options: getLineOptions("Динамика позитивных звонков"),
  });

  // 2. Негативные звонки
  new Chart(document.getElementById("negativeCallsChart"), {
    type: "doughnut",
    data: {
      labels: ["Негативные", "Другие"],
      datasets: [
        {
          data: [15, 85],
          backgroundColor: [colors.negative, "#f1f1f1"],
          borderWidth: 0,
        },
      ],
    },
    options: getPieOptions("Негативные звонки"),
  });

  new Chart(document.getElementById("negativeTrendChart"), {
    type: "line",
    data: {
      labels: months,
      datasets: [
        {
          label: "Негативные",
          data: [20, 18, 15, 12, 16, 15],
          borderColor: colors.negative,
          tension: 0.3,
          fill: false,
        },
      ],
    },
    options: getLineOptions("Динамика негативных звонков"),
  });

  // 3. Нейтральные звонки
  new Chart(document.getElementById("neutralCallsChart"), {
    type: "doughnut",
    data: {
      labels: ["Нейтральные", "Другие"],
      datasets: [
        {
          data: [20, 80],
          backgroundColor: [colors.neutral, "#f1f1f1"],
          borderWidth: 0,
        },
      ],
    },
    options: getPieOptions("Нейтральные звонки"),
  });

  new Chart(document.getElementById("neutralTrendChart"), {
    type: "line",
    data: {
      labels: months,
      datasets: [
        {
          label: "Нейтральные",
          data: [35, 30, 25, 30, 22, 20],
          borderColor: colors.neutral,
          tension: 0.3,
          fill: false,
        },
      ],
    },
    options: getLineOptions("Динамика нейтральных звонков"),
  });

  function getPieOptions(title) {
    return {
      responsive: true,
      plugins: {
        title: {
          display: true,
          text: title,
          font: { size: 16, family: "Arial" },
        },
        legend: { position: "bottom" },
      },
      cutout: "70%",
    };
  }

  function getLineOptions(title) {
    return {
      responsive: true,
      plugins: {
        title: {
          display: true,
          text: title,
          font: { size: 16, family: "Arial" },
        },
      },
      scales: {
        y: { beginAtZero: false, min: 0 },
      },
    };
  }
});
function createCallsHistogram(date = new Date()) {
  const ctx = document.getElementById("callsHistogramChart").getContext("2d");

  const formattedDate = date.toLocaleDateString("ru-RU", {
    day: "numeric",
    month: "long",
    year: "numeric",
  });

  const callData = {
    positive: Math.floor(Math.random() * 50) + 20,
    negative: Math.floor(Math.random() * 30) + 5,
    neutral: Math.floor(Math.random() * 40) + 10,
  };
  const colors = {
    positive: "#4BC0C0",
    negative: "#FF6384",
    neutral: "#FFCE56",
  };
  return new Chart(ctx, {
    type: "bar",
    data: {
      labels: ["Позитивные", "Негативные", "Нейтральные"],
      datasets: [
        {
          label: `Звонки за ${formattedDate}`,
          data: [callData.positive, callData.negative, callData.neutral],
          backgroundColor: [colors.positive, colors.negative, colors.neutral],
          borderColor: [
            darkenColor(colors.positive),
            darkenColor(colors.negative),
            darkenColor(colors.neutral),
          ],
          borderWidth: 1,
        },
      ],
    },
    options: getBarOptions(`Статистика звонков за ${formattedDate}`),
  });
}

function darkenColor(color) {
  return color.replace(/^#/, "#") + "CC";
}

// Инициализация гистограммы
let callsHistogram = createCallsHistogram();

// Обработчик для фильтрации по дате
document.getElementById("dateFilter").addEventListener("change", function () {
  const selectedDate = this.value ? new Date(this.value) : new Date();

  if (callsHistogram) callsHistogram.destroy();

  callsHistogram = createCallsHistogram(selectedDate);
});

function getBarOptions(title) {
  return {
    responsive: true,
    indexAxis: "x", // вертикальные столбцы
    plugins: {
      title: {
        display: true,
        text: title,
        font: { size: 16, family: "Arial" },
      },
      tooltip: {
        callbacks: {
          label: function (context) {
            return `${context.dataset.label}: ${context.raw}`;
          },
        },
      },
    },
    scales: {
      x: {
        beginAtZero: true,
        title: {
          display: true,
          text: "Тип звонка",
          font: {
            size: 16,
          },
        },
      },
      y: {
        title: {
          display: true,
          text: "Количество звонков",
          font: {
            size: 16,
          },
        },
        ticks: {
          stepSize: 10, // Шаг значений на оси Y
        },
      },
    },
  };
}

document.addEventListener("DOMContentLoaded", function () {
  // Запрет контекстного меню на изображениях
  document.querySelectorAll("img").forEach((img) => {
    img.addEventListener("contextmenu", (e) => e.preventDefault());
  });

  // Запрет перетаскивания
  document.addEventListener("dragstart", function (e) {
    if (e.target.tagName === "IMG") {
      e.preventDefault();
    }
  });
});
