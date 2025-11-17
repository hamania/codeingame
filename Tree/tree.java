package Tree;
import java.util.*;
import java.io.*;
import java.math.*;


class Dir{
    public String name=null;
    public Boolean isDir = false;
    public TreeMap<String, Dir> subDirs = null;

    public Dir(String name, Boolean isDir) {
        this.name = name;
        this.isDir = isDir;
        if (isDir) {
            this.subDirs =  new TreeMap<>();
        }
    }
} 

class Solution {
    public static void addTS(TreeMap<String, Dir> treeDirs, String d_f){
        String[] s = d_f.split("/");

        Dir foundDir = null;
        int j = 1; //ignore .
        while (j < s.length-2) { //d
            String d = s[j] ;
            foundDir = treeDirs.get(d);
            if (foundDir ==null) {
                foundDir = new Dir(d, true);
                treeDirs.put(d, foundDir);
            }
            //next
            j++;
            treeDirs = foundDir.subDirs;            
        }
        
        String f = s[s.length-1]; //f
        treeDirs.put(f, new Dir(f,false));
    }

    public static void show(Dir parentDir, int level) {
        for (Map.Entry<String, Dir> entry : parentDir.subDirs.entrySet()) {
            Dir entryDir = entry.getValue();
            if(entryDir.isDir) {
                System.out.println("  ".repeat(level) + "|-- " + entryDir.name);
                show(entryDir, level+1);
            }
            else {
                System.out.println("  ".repeat(level) +"'-- " + entryDir.name);
            }
            
        }
        /*
        int cd = 3;
        int cf = 6;

        StringBuilder f = new StringBuilder();
        if (cd>0) f.append("%d directories");
        if (f.length()>0) f.append(", ");
        if (cf>0) f.append("%d files");
        if (f.length()>0) System.out.printf(f.toString(), cd, cf);
         */
    }

    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);

        String S = in.nextLine(); 
        System.out.println(S);

        String F = in.nextLine();   //System.out.println(F); //empty
        int N = in.nextInt();       //System.out.println(N); //6
        
        if (in.hasNextLine()) {
            in.nextLine();          
        }
        

        Dir rootDir = new Dir(S, true);
        TreeMap<String, Dir> subDirs = rootDir.subDirs;
        for (int i = 0; i < N; i++) {
            String line = in.nextLine(); //System.out.println(line);
            addTS(subDirs, line);
        }
        show(rootDir, 0);
    }
}