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
