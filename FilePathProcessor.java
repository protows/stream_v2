package stream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.nio.file.Paths;

public class FilePathProcessor {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        List<String> paths = new ArrayList<>();
        paths.add("/home/big/docs/hide.txt");
        paths.add("hide.txt");
        paths.add("file3.tmp");
        paths.add("/home/big/doenadlos/movie.mp4");
        paths.add("/home/big/doenadlos/jav_book.pdf");
        
        FilePathProcessor processor = new FilePathProcessor();
        List<String> processorPaths = processor.processorFilePaths(paths);
        for(String newPath: processorPaths){
            System.out.println(newPath);
        }
    }
    
    public List<String> processorFilePaths(List<String> paths){
        List<String> result = paths
            .stream()
            .filter(filePath-> !filePath.endsWith(".tmp"))
            .map(filePath->Paths.get(filePath).getFileName().toString())
            .map(fileName-> {
                if(fileName.startsWith("hide")){
                    return fileName.replace("hide", "verySecretFile");
                }else{
                    return fileName;
                }
            })
            .collect(Collectors.toList());
        return result;
    }
}


