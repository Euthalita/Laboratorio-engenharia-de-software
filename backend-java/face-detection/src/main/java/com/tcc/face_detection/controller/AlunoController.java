package com.tcc.face_detection.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tcc.face_detection.dto.AlunoDTO;
import com.tcc.face_detection.model.Aluno;
import com.tcc.face_detection.service.AlunoService;

@RestController
@RequestMapping("/api/alunos")
@CrossOrigin(origins = "http://localhost:5173")
public class AlunoController {
    @Autowired
    private AlunoService alunoService;

    @PostMapping
    public ResponseEntity<?> cadastrarAluno(
            @RequestParam("nome") String nome,
            @RequestParam("email") String email,
            @RequestParam("matricula") String matricula,
            @RequestParam("foto") MultipartFile foto) throws IOException {
        
        try {
        AlunoDTO dto = new AlunoDTO();
        dto.setNome(nome);
        dto.setEmail(email);
        dto.setMatricula(matricula);
        dto.setFoto(foto);

        return ResponseEntity.ok(alunoService.salvarAluno(dto));
    } catch (RuntimeException e) {
        return ResponseEntity.status(409).body(e.getMessage());
    } catch (IOException e) {
        return ResponseEntity.status(500).body("Erro ao salvar aluno");
    }
} 

    @GetMapping
    public ResponseEntity<List<Aluno>> listarAlunos() {
        return ResponseEntity.ok(alunoService.listarAlunos());
    }
}

    //private static final String UPLOAD_DIR = "uploads/";
/* 
A linha de cima será retirada apos a inserção do face detection
    @Autowired
    private FaceValidationService faceValidationService;

    @PostMapping
    public ResponseEntity<?> cadastrarAluno(
            @Valid @ModelAttribute AlunoDTO dto,
            @RequestParam("foto") MultipartFile foto) throws IOException {

        // Salvar foto localmente (pasta uploads)
        String uploadDir = "uploads/";
        new File(uploadDir).mkdirs();
        String filePath = uploadDir + foto.getOriginalFilename();
        foto.transferTo(new File(filePath));
        File fotoFile = new File(filePath);

        boolean fotoValida = faceValidationService.validarFoto(fotoFile);
        if (!fotoValida) {
        return ResponseEntity.badRequest().body("Foto inválida: deve ser um rosto em formato 3x4.");
        }
  // Continua cadastro se foto for válida
    Aluno aluno = alunoService.cadastrarAluno(dto, filePath);

    return ResponseEntity.ok(aluno);
    */
  


      
