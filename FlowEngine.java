import java.util.*; import java.util.concurrent.*; import java.nio.file.*;
public class FlowEngine {
 static List<String> transform(List<String> rows,int workers)throws Exception{try(var pool=Executors.newFixedThreadPool(workers)){var tasks=new ArrayList<Callable<String>>(); for(String row:rows)tasks.add(()->row.strip().toLowerCase(Locale.ROOT)); var out=new LinkedHashSet<String>(); for(var f:pool.invokeAll(tasks)){String s=f.get();if(!s.isEmpty())out.add(s);}return new ArrayList<>(out);}}
 public static void main(String[] args)throws Exception{var rows=Files.readAllLines(Path.of(args[0])); long t=System.nanoTime();var result=transform(rows,4);Files.write(Path.of(args[1]),result);System.out.println("Records: "+result.size()+" elapsed ns: "+(System.nanoTime()-t));}
}