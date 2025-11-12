function clearFilter(){
   window.location =  moduleURL;
}

function showDeleteConfirmModal( link, entityName, title){
      entityId = link.attr("entityId");
      
      $("#yesButton").attr("href", link.attr("href"));

	  $("#modalTitle").text(title);

      $("#confirmText").text("Are you sure  you want to delete this "
      + entityName +  " ID " + entityId + "?");
      $("#modalDialog").modal();
}