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

const startDateInput = document.getElementById("dateFilter1");
const endDateInput = document.getElementById("dateFilter2");
const callsTable = document.querySelector(".calls-table tbody");

function parseCallDate(callName) {
  const [datePart] = callName.split(/[\s_]+/);
  return new Date(datePart.replace(/-/g, "/"));
}

function renderCallsTable(startDate = null, endDate = null) {
  callsTable.innerHTML = "";

  callsData.forEach((manager) => {
    manager.calls.forEach((call) => {
      if (!call.callName) return;

      const callDate = parseCallDate(call.callName);

      if (startDate && callDate < startDate) return;
      if (endDate && callDate > endDate) return;

      const [datePart, timePart] = call.callName.split(/[\s_]+/).slice(0, 2);
      const formattedDate = datePart.replace(/-/g, ".");
      const formattedTime = timePart.replace(/-/g, ":").substring(0, 5);

      let status, emoji;
      switch (call.tonalityId) {
        case 1:
          status = "Позитивно";
          emoji = "😊";
          break;
        case 2:
          status = "Нейтрально";
          emoji = "😐";
          break;
        case 3:
          status = "Негативно";
          emoji = "😡";
          break;
        default:
          status = "Неизвестно";
          emoji = "";
      }

      const row = document.createElement("tr");
      row.innerHTML = `
        <td>${formattedDate} ${formattedTime}</td>
        <td>${manager.name}</td>
        <td>5:23</td>
        <td>${status}${emoji} ${
        call.recommendationResultDto ? "82%" : "N/A"
      }</td>
      `;
      callsTable.appendChild(row);
    });
  });
}

[startDateInput, endDateInput].forEach((input) => {
  input.addEventListener("change", () => {
    const startDate = startDateInput.value
      ? new Date(startDateInput.value)
      : null;
    const endDate = endDateInput.value ? new Date(endDateInput.value) : null;

    if (endDate) endDate.setHours(23, 59, 59, 999);

    renderCallsTable(startDate, endDate);
  });
});

renderCallsTable();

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
