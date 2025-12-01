package example.com.springbatchproject.tasklet;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Component
public class MoveCsvTasklet implements Tasklet {

    private String sourceFile;
    private String targetDirectory;

    // Сеттеры для Spring
    public void setSourceFile (String sourceFile) {
        this.sourceFile = sourceFile;
    }

    public void setTargetDirectory (String targetDirectory) {
        this.targetDirectory = targetDirectory;
    }

    @Override
    public RepeatStatus execute (StepContribution contribution, ChunkContext chunkContext) throws Exception {
        Path sourcePath = new File(sourceFile).toPath();
        Path targetPath = new File(targetDirectory, sourcePath.getFileName().toString()).toPath();

        if (! Files.exists(targetPath.getParent())) {
            Files.createDirectories(targetPath.getParent());
        }



        Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);

        System.out.println("CSV файл перемещен в: " + targetPath.toString());

        return RepeatStatus.FINISHED;
    }
}
