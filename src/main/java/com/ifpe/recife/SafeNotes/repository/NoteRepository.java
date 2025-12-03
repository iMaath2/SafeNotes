package com.ifpe.recife.SafeNotes.repository;

import com.ifpe.recife.SafeNotes.model.Note;
import com.ifpe.recife.SafeNotes.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByOwner(User owner);
}