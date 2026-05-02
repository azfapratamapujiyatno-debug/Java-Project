package Terakhir;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String kelas;
    private String nohp;

    public Mahasiswa(String nim, String nama, String kelas, String nohp) {
        this.nim   = nim;
        this.nama  = nama;
        this.kelas = kelas;
        this.nohp  = nohp;
    }

    public String getNim()   { return nim; }
    public String getNama()  { return nama; }
    public String getKelas() { return kelas; }
    public String getNohp()  { return nohp; }
}
