package apresentacao;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import io.javalin.rendering.template.JavalinMustache;
import negocio.Aluno;
import negocio.Requerimento;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import persistencia.AlunoDAO;
import persistencia.RequerimentoDAO;


public class Main {
    public static void main(String[] args) {
        var app = Javalin.create(config -> {
            config.fileRenderer(new JavalinMustache());
            config.staticFiles.add("/static", Location.CLASSPATH);
        }).start(7000);
        app.get("/", ctx -> {
            Map<String, Object> model = new HashMap<>();
            ctx.render("/templates/index.html", model);
    });
 app.get("/alunos", ctx -> {
    AlunoDAO dao = new AlunoDAO();
    var alunos = dao.listarTodos();

    Map<String, Object> model = new HashMap<>();
    model.put("alunos", alunos);

    ctx.render("/templates/alunos.html", model);
});
app.get("/aluno/{matricula}/requerimentos", ctx -> {
        String matricula = ctx.pathParam("matricula");

        RequerimentoDAO dao = new RequerimentoDAO();
        List<Requerimento> lista = dao.listarPorAluno(matricula);

        Map<String, Object> model = new HashMap<>();
        model.put("requerimentos", lista);
        model.put("matricula", matricula);

        ctx.render("/templates/requerimentos.html", model);
});
app.get("/novo-requerimento", ctx -> {
    ctx.render("/templates/novo.html");
});
app.post("/novo-requerimento", ctx -> {

    String matricula = ctx.formParam("matricula");
    int tipoId = Integer.parseInt(ctx.formParam("tipoId"));
    String observacao = ctx.formParam("observacao");

    RequerimentoDAO dao = new RequerimentoDAO();
    dao.abrirRequerimento(matricula, tipoId, observacao);

    ctx.redirect("/aluno/" + matricula + "/requerimentos");
});
app.get("/requerimento/{id}", ctx -> {

    int id = Integer.parseInt(ctx.pathParam("id"));

    RequerimentoDAO dao = new RequerimentoDAO();
    Requerimento r = dao.buscarPorId(id);

    Map<String, Object> model = new HashMap<>();
    model.put("r", r);

    ctx.render("requerimento.html", model);
});
    }
}