/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uts.pbo;

/**
 *
 * @author Hype AMD
 */

 class User {
    private String nama;
    private String email;
    private String alamat;
    private String noHP;

    // Constructor
    public User(String nama, String email, String alamat, String noHP) {
        setNama(nama);
        setEmail(email);
        setAlamat(alamat);
        setNoHP(noHP);
    }

    // Method untuk menampilkan informasi user
    public void tampilkanInfo() {
        System.out.println("=== Data User ===");
        System.out.println("Nama   : " + nama);
        System.out.println("Email  : " + email);
        System.out.println("Alamat : " + alamat);
        System.out.println("No HP  : " + noHP);
    }

    // Getter dan Setter dengan Validasi
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Error: Nama tidak boleh kosong!");
            return;
        }
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Error: Email harus mengandung '@'!");
            return;
        }
        this.email = email;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.trim().isEmpty()) {
            System.out.println("Error: Alamat tidak boleh kosong!");
            return;
        }
        this.alamat = alamat;
    }

    public String getNoHP() {
        return noHP;
    }

    public void setNoHP(String noHP) {
        if (noHP == null || !noHP.matches("\\d{10,}")) { 
            System.out.println("Error: Nomor HP minimal 10 digit angka!");
            return;
        }
        this.noHP = noHP;
    }
}

class Mahasiswa extends User {
    private String nim;
    private String jurusan;
    private double ipk;

    // Constructor
    public Mahasiswa(String nama, String email, String alamat, String noHP,
                     String nim, String jurusan, double ipk) {
        super(nama, email, alamat, noHP);  // memanggil constructor User
        setNim(nim);
        setJurusan(jurusan);
        setIpk(ipk);
    }

    // Override tampilkanInfo()
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Data Mahasiswa ===");
        super.tampilkanInfo(); // tampilkan data User
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
    }

    // Getter dan Setter dengan Validasi
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        if (nim == null || !nim.matches("M\\d+")) {
            System.out.println("Error: NIM harus diawali 'M' diikuti angka (contoh: M12345)!");
            return;
        }
        this.nim = nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        if (jurusan == null || jurusan.trim().isEmpty()) {
            System.out.println("Error: Jurusan tidak boleh kosong!");
            return;
        }
        this.jurusan = jurusan;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        if (ipk < 0.0 || ipk > 4.0) {
            System.out.println("Error: IPK harus berada antara 0.00 - 4.00!");
            return;
        }
        this.ipk = ipk;
    }

    // Method interaksi
    public void ambilMataKuliah(MataKuliah mk) {
        System.out.println("Mahasiswa " + getNama() +
                           " mengambil mata kuliah " + mk.getNamaMatkul());
    }

    private static class MataKuliah {

        public MataKuliah() {
        }

        private String getNamaMatkul() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}

class Dosen extends User {

    private String nidn;
    private String mataKuliahAjar;

    // Constructor
    public Dosen(String nama, String email, String alamat, String noHP,
                 String nidn, String mataKuliahAjar) {
        super(nama, email, alamat, noHP);
        setNidn(nidn);
        setMataKuliahAjar(mataKuliahAjar);
    }

    // Getter dan Setter dengan validasi
    public String getNidn() {
        return nidn;
    }

    public void setNidn(String nidn) {
        // Validasi: harus diawali huruf 'D' besar + angka
        if (nidn != null && nidn.matches("D\\d+")) {
            this.nidn = nidn;
        } else {
            throw new IllegalArgumentException(
                "NIDN tidak valid! Harus diawali 'D' dan diikuti angka. Contoh: D98765");
        }
    }

    public String getMataKuliahAjar() {
        return mataKuliahAjar;
    }

    public void setMataKuliahAjar(String mataKuliahAjar) {
        // Validasi tidak boleh kosong
        if (mataKuliahAjar != null && !mataKuliahAjar.trim().isEmpty()) {
            this.mataKuliahAjar = mataKuliahAjar;
        } else {
            throw new IllegalArgumentException("Mata kuliah ajar tidak boleh kosong!");
        }
    }

    // Override method tampilkanInfo
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // tampilkan info dari User
        System.out.println("NIDN             : " + nidn);
        System.out.println("Mata Kuliah Ajar : " + mataKuliahAjar);
    }

    // Method mengajar
    public void mengajar() {
        System.out.println("Dosen " + getNama() +
                           " sedang mengajar mata kuliah " + mataKuliahAjar);
    }
}

 class MataKuliah {

    private String kode;
    private String namaMatkul;
    private int sks;

    // Constructor
    public MataKuliah(String kode, String namaMatkul, int sks) {
        setKode(kode);
        setNamaMatkul(namaMatkul);
        setSks(sks);
    }

    // Getter dan Setter dengan validasi

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        // Validasi harus diawali "MK" + angka
        if (kode != null && kode.matches("MK\\d+")) {
            this.kode = kode;
        } else {
            throw new IllegalArgumentException(
                "Kode mata kuliah tidak valid! Harus diawali 'MK' dan diikuti angka. Contoh: MK001");
        }
    }

    public String getNamaMatkul() {
        return namaMatkul;
    }

    public void setNamaMatkul(String namaMatkul) {
        // Tidak boleh kosong
        if (namaMatkul != null && !namaMatkul.trim().isEmpty()) {
            this.namaMatkul = namaMatkul;
        } else {
            throw new IllegalArgumentException("Nama mata kuliah tidak boleh kosong!");
        }
    }

    public int getSks() {
        return sks;
    }

    public void setSks(int sks) {
        // Validasi 1–4
        if (sks >= 1 && sks <= 4) {
            this.sks = sks;
        } else {
            throw new IllegalArgumentException("SKS harus antara 1 sampai 4!");
        }
    }

    // Method tampilkanInfo
    public void tampilkanInfo() {
        System.out.println("Kode Matkul : " + kode);
        System.out.println("Nama Matkul : " + namaMatkul);
        System.out.println("SKS         : " + sks);
    }
}