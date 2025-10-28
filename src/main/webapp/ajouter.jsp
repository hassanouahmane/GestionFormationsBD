<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter un Formation</title>
    
</head>
<body>
    <div class="container">
        <h2> Ajouter un formation</h2>
        
        <% if (request.getAttribute("message") != null) { %>
            <div class="message success">
                <%= request.getAttribute("message") %>
            </div>
        <% } %>
        
        <% if (request.getAttribute("erreur") != null) { %>
            <div class="message error">
                <%= request.getAttribute("erreur") %>
            </div>
        <% } %>
        
        <form method="post" action="AjouterFormationServlet">
            <div class="form-group">
                <label for="titre">Titre <span class="required">*</span></label>
                <input type="text" id="titre" name="titre" required>
            </div>
            
            <div class="form-group">
                <label for="formateur">Formateur <span class="required">*</span></label>
                <input type="text" id="formateur" name="formateur" required>
            </div>
            
            <div class="form-group">
                <label for="duree_heures">Durée <span class="required">*</span></label>
                <input type="text" id="duree_heures" name="duree_heures" required>
            </div>
            
            <div class="form-group">
                <label for="prix">Prix <span class="required">*</span></label>
                <input type="text" id="prix" name="prix" required>
            </div>
            
            
            
            <div class="btn-container">
                <button type="submit">Ajouter</button>
                <a href="index.jsp" class="btn btn-secondary">Annuler</a>
            </div>
        </form>
    </div>
</body>
</html>