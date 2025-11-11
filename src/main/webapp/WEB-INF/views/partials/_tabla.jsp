<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<table>
  <thead>
    <tr>
      <th>Fecha</th>
      <th>DÃ­a</th>
      <th>CategorÃ­a</th>
      <th>Concepto</th>
      <th style="text-align:right;">Importe (â¬)</th>
    </tr>
  </thead>
  <tbody>
    <c:forEach var="g" items="${gastos}">
      <tr>
        <td><c:out value="${g.fechaAlta}"/></td>
        <td><c:out value="${g.diaSemana}"/></td>
        <td><c:out value="${g.categoria.nombre}"/></td>
        <td><c:out value="${g.concepto}"/></td>
        <td style="text-align:right;">
          <fmt:formatNumber value="${g.importe}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
        </td>
      </tr>
    </c:forEach>
    <c:if test="${empty gastos}">
      <tr><td colspan="5">Sin gastos todavÃ­a.</td></tr>
    </c:if>
  </tbody>
</table>
