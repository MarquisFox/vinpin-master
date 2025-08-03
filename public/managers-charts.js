function getChartData(label, color, manager, usePenaltyData = false) {
  if (usePenaltyData) {
    const penaltyData =
      manager.calls[0]?.recommendationResultDto?.penaltyPoints || {};
    const penaltyValues = Object.values(penaltyData);
    return {
      labels: ["Янв", "Фев", "Мар", "Апр", "Май", "Июн"].slice(
        0,
        penaltyValues.length
      ),
      datasets: [
        {
          label: label,
          data: penaltyValues,
          borderColor: color,
          tension: 0.3,
          fill: false,
        },
      ],
    };
  }

  return {
    labels: ["Янв", "Фев", "Мар", "Апр", "Май", "Июн"],
    datasets: [
      {
        label: label,
        data: Array(6)
          .fill()
          .map(() => Math.floor(Math.random() * 10) + 1),
        borderColor: color,
        tension: 0.3,
        fill: false,
      },
    ],
  };
}

function getLineOptions() {
  return {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      legend: {
        display: true,
        position: "top",
      },
      tooltip: {
        mode: "index",
        intersect: false,
      },
    },
    scales: {
      y: {
        beginAtZero: true,
        ticks: {
          stepSize: 1,
        },
      },
    },
    elements: {
      point: {
        radius: 4,
        hoverRadius: 6,
      },
    },
  };
}

function updateCharts(
  errorsChart,
  penaltiesChart,
  startDate,
  endDate,
  manager
) {
  errorsChart.data = getChartData("Количество ошибок", colors.errors, manager);
  penaltiesChart.data = getChartData(
    "Штрафные баллы",
    colors.penalties,
    manager,
    true
  );

  errorsChart.update();
  penaltiesChart.update();
}

function getTimeLabels(startDate, endDate) {
  return ["Янв", "Фев", "Мар", "Апр", "Май", "Июн"];
}

function generateChartData(label, color, manager, usePenaltyData = false) {
  return getChartData(label, color, manager, usePenaltyData);
}

document.addEventListener("DOMContentLoaded", function () {
  const callsData = [
    {
      id: 1,
      name: "George Clooney",
      calls: [
        {
          id: 1,
          managerId: 1,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-25 13-22-50 +79133105920.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: true,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "Уточните, какие марки входят в список приоритетов клиента",
              5: "Упомяните преимущества работы с вашей компанией перед конкурентами.",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-25 13-22-50 +79133105920.mp3",
        },
      ],
    },
    {
      id: 2,
      name: "Ethan Hunt",
      calls: [
        {
          id: 2,
          managerId: 2,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-19 09-43-47 +375291290705.mp3",
            completed: {
              1: true,
              2: true,
              3: false,
              4: false,
              5: false,
            },
            notCompleted: {
              3: true,
              4: true,
              5: true,
            },
            penaltyPoints: {
              3: 3,
              4: 3,
              5: 2,
            },
            recommendations: {
              3: "Уточните сферу деятельности клиента более детально.",
              4: "Выявите лиц, принимающих решения (ЛПР) и влияющих на решения (ЛВПР).",
              5: "Сфокусируйтесь на потребностях клиента и предложите релевантные продукты.",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-19 09-43-47 +375291290705.mp3",
        },
      ],
    },
    {
      id: 3,
      name: "Ethan Hawk",
      calls: [
        {
          id: 3,
          managerId: 3,
          statusId: 0,
          tonalityId: 2,
          recommendationResultDto: null,
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-20 15-24-13 +79173434884.mp3",
        },
      ],
    },
    {
      id: 4,
      name: "Frank Gallagher",
      calls: [
        {
          id: 4,
          managerId: 4,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "MToxMDIyNTI3NTo1MDI6MTA3OTIwODMxMQ==.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "MToxMDIyNTI3NTo1MDI6MTA3OTIwODMxMQ==.mp3",
        },
      ],
    },
    {
      id: 5,
      name: "Fiona Gallagher",
      calls: [
        {
          id: 5,
          managerId: 5,
          statusId: null,
          tonalityId: 3,
          recommendationResultDto: {
            callName: "2025-03-10 09-03-23 +79143232053.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-10 09-03-23 +79143232053.mp3",
        },
      ],
    },
    {
      id: 6,
      name: "Helen Mirren",
      calls: [
        {
          id: 6,
          managerId: 6,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "MToxMDIyNTI3NTo1NTQ6MzMwNDQ1OTQ0.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "MToxMDIyNTI3NTo1NTQ6MzMwNDQ1OTQ0.mp3",
        },
      ],
    },
    {
      id: 7,
      name: "Charlie Brown",
      calls: [
        {
          id: 7,
          managerId: 7,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "MToxMDIyNTI3NTo1NTI6MzMxOTcxOTE5.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "MToxMDIyNTI3NTo1NTI6MzMxOTcxOTE5.mp3",
        },
      ],
    },
    {
      id: 8,
      name: "Helen Keller",
      calls: [
        {
          id: 8,
          managerId: 8,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-24 14-19-04 +79223210910.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-24 14-19-04 +79223210910.mp3",
        },
      ],
    },
    {
      id: 9,
      name: "George Bush",
      calls: [
        {
          id: 9,
          managerId: 9,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "MToxMDIyNTI3NTo1MDM6OTcyODY3NTE4.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "MToxMDIyNTI3NTo1MDM6OTcyODY3NTE4.mp3",
        },
      ],
    },
    {
      id: 10,
      name: "Bob Johnson",
      calls: [
        {
          id: 10,
          managerId: 10,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "MToxMDIyNTI3NTo1Nzg6NTQ2MTgzOTA= (1).mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "MToxMDIyNTI3NTo1Nzg6NTQ2MTgzOTA= (1).mp3",
        },
        {
          id: 13,
          managerId: 10,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-11__10-58-08.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-11__10-58-08.mp3",
        },
      ],
    },
    {
      id: 11,
      name: "Diana Prince",
      calls: [
        {
          id: 11,
          managerId: 11,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-21 14-18-02 +79260936538.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-21 14-18-02 +79260936538.mp3",
        },
      ],
    },
    {
      id: 12,
      name: "Isaac Newton",
      calls: [
        {
          id: 12,
          managerId: 12,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-21 14-51-15 +79113824717.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: true,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "Уточните роль клиента в принятии решений.",
              5: "Сделайте предложение о дальнейшем сотрудничестве.",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-21 14-51-15 +79113824717.mp3",
        },
      ],
    },
    {
      id: 13,
      name: "Oscar Isaac",
      calls: [
        {
          id: 14,
          managerId: 13,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "MToxMDIyNTI3NTo1NzI6NzA0MDI2Mjk=.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "MToxMDIyNTI3NTo1NzI6NzA0MDI2Mjk=.mp3",
        },
      ],
    },
    {
      id: 14,
      name: "Julia Roberts",
      calls: [
        {
          id: 15,
          managerId: 14,
          statusId: null,
          tonalityId: 2,
          recommendationResultDto: {
            callName: "2025-03-21 13-29-38 +79529820714.mp3",
            completed: {
              1: true,
              2: true,
              3: true,
              4: false,
              5: false,
            },
            notCompleted: {
              4: false,
              5: false,
            },
            penaltyPoints: {
              4: 3,
              5: 2,
            },
            recommendations: {
              4: "",
              5: "",
            },
          },
          penaltyPoints: null,
          date: null,
          duration: "PT0S",
          callName: "2025-03-21 13-29-38 +79529820714.mp3",
        },
      ],
    },
  ];

  // Цвета графиков
  const colors = {
    errors: "#FF0000",
    penalties: "#800080",
  };

  // Контейнер для карточек менеджеров
  const managersContainer = document.getElementById("managers-container");

  // Очищаем существующие карточки (кроме заголовка)
  const managersTitle = document.getElementById("managers-title");
  managersContainer.innerHTML = "";
  managersContainer.appendChild(managersTitle);

  // Создаем карточки для каждого менеджера
  callsData.forEach((manager, index) => {
    // Создаем HTML-структуру карточки
    const card = document.createElement("div");
    card.className = "managers-card";
    card.innerHTML = `
      <div id="site-title2">
        <div id="title-container2">
          <div class="manager-name">${manager.name}</div>
          <div id="underline2"></div>
        </div>
      </div>
      <div class="content-container">
        <div class="left-content">
          <div class="portrait">
            <img src="images/portrait.svg" class="portrait-img" />
          </div>
          <div class="statistical-period-input-container">
            <div class="statistical-period-title">Период статистики</div>
            <div class="date-filter">
              С
              <input type="date" class="date-input start-date" />
            </div>
            <div class="date-filter2">
              По
              <input type="date" class="date-input end-date" />
            </div>
          </div>
          <div class="buttons-container">
            <div class="buttons1">
              <button class="details">Звонки</button>
              <button class="details add-recommendation">
                Добавить рекомендацию
              </button>
            </div>
            <div class="buttons2">
              <button class="details-btn">Детали</button>
            </div>
          </div>
          <div class="rating">
            ${'<img src="images/star.svg" />'.repeat(5)}
          </div>
        </div>
        <div class="chart-pair">
          <div class="line-chart-block-size">
            <canvas class="errors-chart"></canvas>
          </div>
          <div class="line-chart-block-size">
            <canvas class="penalties-chart"></canvas>
          </div>
        </div>
      </div>
      <div class="recommendations">
        <div class="recommendations-title-container">
          <img src="images/book-icon.svg" />
          <div class="recommendations-title">Рекомендации</div>
          <img src="images/book-icon.svg" />
        </div>
        <div class="recommendations-accordion">
          ${generateRecommendationsHtml(manager)}
        </div>
      </div>
    `;

    managersContainer.appendChild(card);

    // Инициализация графиков для этой карточки
    initChartsForCard(card, manager);
  });

  // Функция для генерации HTML рекомендаций
  function generateRecommendationsHtml(manager) {
    if (!manager.calls[0]?.recommendationResultDto?.recommendations) {
      return '<div class="no-recommendations">Нет рекомендаций</div>';
    }

    const recommendations =
      manager.calls[0].recommendationResultDto.recommendations;
    let html = "";

    Object.entries(recommendations).forEach(([key, text], index) => {
      if (text) {
        html += `
          <div class="accordion-item">
            <button class="accordion-header">
              <span>Рекомендация ${index + 1}</span>
              <img src="images/arrow-down.svg" class="accordion-icon" />
            </button>
            <div class="accordion-content">${text}</div>
          </div>
        `;
      }
    });

    return html || '<div class="no-recommendations">Нет рекомендаций</div>';
  }

  // Функция инициализации графиков для карточки
  function initChartsForCard(card, manager) {
    const errorsCtx = card.querySelector(".errors-chart").getContext("2d");
    const penaltiesCtx = card
      .querySelector(".penalties-chart")
      .getContext("2d");
    const startDateInput = card.querySelector(".start-date");
    const endDateInput = card.querySelector(".end-date");
    const detailsBtn = card.querySelector(".details-btn");

    // Получаем данные о штрафных баллах
    const penaltyData =
      manager.calls[0]?.recommendationResultDto?.penaltyPoints || {};
    const penaltyValues = Object.values(penaltyData);
    const totalPenalty = penaltyValues.reduce((sum, val) => sum + val, 0);

    // График ошибок
    const errorsChart = new Chart(errorsCtx, {
      type: "line",
      data: getChartData("Количество ошибок", colors.errors, manager),
      options: getLineOptions(),
    });

    // График штрафов (используем реальные данные)
    const penaltiesChart = new Chart(penaltiesCtx, {
      type: "line",
      data: getChartData("Штрафные баллы", colors.penalties, manager, true),
      options: getLineOptions(),
    });

    // Обработчики дат
    [startDateInput, endDateInput].forEach((input) => {
      input.addEventListener("change", () => {
        if (startDateInput.value && endDateInput.value) {
          updateCharts(
            errorsChart,
            penaltiesChart,
            startDateInput.value,
            endDateInput.value,
            manager
          );
        }
      });
    });

    detailsBtn.addEventListener("click", () => {
      console.log(`Открываем детали для менеджера: ${manager.name}`);
    });
  }

  function getChartData(label, color, manager, usePenaltyData = false) {
    if (usePenaltyData) {
      const penaltyData =
        manager.calls[0]?.recommendationResultDto?.penaltyPoints || {};
      const penaltyValues = Object.values(penaltyData);

      return {
        labels: ["Янв", "Фев", "Мар", "Апр", "Май", "Июн"].slice(
          0,
          penaltyValues.length
        ),
        datasets: [
          {
            label: label,
            data: penaltyValues,
            borderColor: color,
            tension: 0.3,
            fill: false,
          },
        ],
      };
    }

    return {
      labels: ["Янв", "Фев", "Мар", "Апр", "Май", "Июн"],
      datasets: [
        {
          label: label,
          data: Array(6)
            .fill()
            .map(() => Math.floor(Math.random() * 10) + 1),
          borderColor: color,
          tension: 0.3,
          fill: false,
        },
      ],
    };
  }

  document.querySelectorAll(".accordion-header").forEach((header) => {
    header.addEventListener("click", () => {
      const item = header.parentElement;
      const isActive = item.classList.contains("active");

      document.querySelectorAll(".accordion-item").forEach((el) => {
        el.classList.remove("active");
      });

      if (!isActive) {
        item.classList.add("active");
      }
    });
  });

  // Защита изображений
  document.querySelectorAll("img").forEach((img) => {
    img.addEventListener("contextmenu", (e) => e.preventDefault());
    img.addEventListener("dragstart", (e) => e.preventDefault());
  });
});
