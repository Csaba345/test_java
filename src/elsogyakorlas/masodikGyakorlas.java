
package elsogyakorlas;


public class masodikGyakorlas {
    static String szoveg="";
    public static void main(String[]args){
    int dbSor=3;
    int dbOszlop=5;
    char betu='a';
    int dbBetu=10;
    String szoveg=""+betu;
    int i;
    ellenorzes(dbBetu, dbOszlop);
    feltoltes(dbBetu, betu);
    kiiras(dbSor, dbOszlop);
    statisztika(dbSor, dbOszlop, dbBetu, betu);
        }

    public static void ellenorzes(int dbBetu, int dbOszlop){
        if(dbBetu>dbOszlop){
        int tmp = dbBetu;
        dbBetu=dbOszlop;
        dbOszlop=tmp;
    }
        }
    public static void feltoltes(int dbBetu, char betu){
        int i=0;
        while(i < dbBetu-1){
            szoveg += betu;
            i++;
        
        }
        }
    public static void kiiras(int dbSor, int dbOszlop){
        int i = 0;
        while(i <dbSor){
            String formazo = "%"+dbOszlop+"s\n";
            System.out.printf(formazo, szoveg);
            i++;
        }
        }
    public static void statisztika(int dbSor, int dbOszlop,int dbBetu,char betu){
        String f="%d sorban, %doszlop, %d db\'%c\'betű\n";
        System.out.printf(f,dbSor,dbOszlop,dbBetu, betu);
    }
    
    
    
}
