package com.hms.media.api;

import com.hms.media.dto.MediaFileDTO;
import com.hms.media.entity.MediaFile;
import com.hms.media.service.MediaService;
import jakarta.ws.rs.Path;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Data
@RestController
@RequestMapping("/media")
@RequiredArgsConstructor
public class MediaApi {

    private final MediaService mediaService;

    @PostMapping("/upload")
    public ResponseEntity<MediaFileDTO> uploadFile(@RequestParam("file")MultipartFile file){
        try{
            MediaFileDTO mediaFileDTO = mediaService.storedFile(file);
            return ResponseEntity.ok(mediaFileDTO);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getFile(@PathVariable Long id){
        Optional<MediaFile> mediaFileOptional = mediaService.getFile(id);
        if(mediaFileOptional.isPresent()){
            MediaFile mediaFile = mediaFileOptional.get();
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "Attachment; filename=\""+ mediaFile.getName() + "\"" )
                    .contentType(MediaType.parseMediaType(mediaFile.getType()))
                    .body(mediaFile.getData());
        } else {
            return ResponseEntity.notFound().build();
        }
    }



}




















