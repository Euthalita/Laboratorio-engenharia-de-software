package com.tcc.face_detection.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.tcc.face_detection.dto.AlunoDTO;
import com.tcc.face_detection.model.Aluno;
import com.tcc.face_detection.repository.AlunoRepository;

@Service
public class AlunoService {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private AlunoRepository alunoRepository;

    public Aluno salvarAluno(AlunoDTO dto) throws IOException {
        if (alunoRepository.findByMatricula(dto.getMatricula()).isPresent()) {
        throw new RuntimeException("Matrícula já cadastrada!");
    }

    Aluno aluno = new Aluno();
    aluno.setNome(dto.getNome());
    aluno.setEmail(dto.getEmail());
    aluno.setMatricula(dto.getMatricula());

    MultipartFile file = dto.getFoto();
    if (file != null && !file.isEmpty()) {
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        String filePath = UPLOAD_DIR + file.getOriginalFilename();
        Path path = Paths.get(filePath);
        Files.write(path, file.getBytes());

        aluno.setFoto(filePath);
    }

    return alunoRepository.save(aluno);
}

    public java.util.List<Aluno> listarAlunos() {
        return alunoRepository.findAll();
    }
}
