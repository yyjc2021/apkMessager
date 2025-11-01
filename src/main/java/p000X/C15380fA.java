package p000X;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.FileLockInterruptionException;

/* renamed from: X.0fA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15380fA {
    public RandomAccessFile A00;
    public FileLock A01;
    public final C15130ej A02;
    public final DataOutputStream A03;
    public final File A04;

    public C14650dx A00() {
        FileLock fileLock;
        if (this.A00 == null || (fileLock = this.A01) == null || !fileLock.isValid()) {
            throw AnonymousClass001.A0T("Must acquire the file lock before attempting writes!");
        }
        RandomAccessFile randomAccessFile = this.A00;
        if (randomAccessFile != null && randomAccessFile.length() != 0) {
            C14650dx c14650dx = new C14650dx();
            c14650dx.A0E(new C0Io(), C0Io.class);
            c14650dx.A0E(new C0J2(), C0J2.class);
            c14650dx.A0E(new C0J5(), C0J5.class);
            if (this.A02.A02(c14650dx, this.A00)) {
                return c14650dx;
            }
        }
        return null;
    }

    public String A01() {
        File file = this.A04;
        String[] strArrSplit = file.getName().split("_", 2);
        return strArrSplit.length >= 2 ? strArrSplit[1].replace("_", ":") : file.getName();
    }

    public void A02() throws IOException {
        File file = this.A04;
        if (file.getParentFile() == null) {
            throw AnonymousClass001.A0H("Current log file pathname does not name a parent directory!");
        }
        file.getParentFile().mkdirs();
        int i = 0;
        do {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                this.A00 = randomAccessFile;
                this.A01 = randomAccessFile.getChannel().lock();
                return;
            } catch (FileLockInterruptionException e) {
                if (i == 2) {
                    AnonymousClass001.A16();
                    throw new IOException("Failed to lock file after 3 attempts", e);
                }
                i++;
            }
        } while (i < 3);
    }

    public void A03() throws IOException {
        FileLock fileLock = this.A01;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (IOException unused) {
            }
        }
        RandomAccessFile randomAccessFile = this.A00;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
        }
        this.A01 = null;
        this.A00 = null;
    }

    public void A04(C14650dx c14650dx) throws IOException {
        FileLock fileLock;
        if (this.A00 == null || (fileLock = this.A01) == null || !fileLock.isValid()) {
            throw AnonymousClass001.A0T("Must acquire the file lock before attempting writes!");
        }
        RandomAccessFile randomAccessFile = this.A00;
        if (randomAccessFile != null) {
            randomAccessFile.setLength(0L);
            if (c14650dx != null) {
                C15130ej c15130ej = this.A02;
                DataOutputStream dataOutputStream = this.A03;
                dataOutputStream.writeShort(251);
                dataOutputStream.writeShort(2);
                dataOutputStream.writeLong(c15130ej.A00());
                c15130ej.A01(c14650dx, dataOutputStream);
                dataOutputStream.flush();
            }
        }
    }

    public C15380fA(File file) {
        C15130ej c15130ej = new C15130ej();
        c15130ej.A04(new C15150en(), C0Io.class);
        c15130ej.A04(new C15330f5(), C0J2.class);
        c15130ej.A04(new C15290f1(), C0J5.class);
        this.A02 = c15130ej;
        this.A03 = new DataOutputStream(new BufferedOutputStream(new OutputStream() { // from class: X.0f9
            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                RandomAccessFile randomAccessFile = this.A00.A00;
                if (randomAccessFile == null) {
                    throw AnonymousClass001.A0H("Attempted to write bytes without acquiring a lock first!");
                }
                randomAccessFile.write(bArr, i, i2);
            }

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                RandomAccessFile randomAccessFile = this.A00.A00;
                if (randomAccessFile != null) {
                    randomAccessFile.write(i);
                    return;
                }
                throw AnonymousClass001.A0H("Attempted to write an int without acquiring a lock first!");
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                RandomAccessFile randomAccessFile = this.A00.A00;
                if (randomAccessFile != null) {
                    randomAccessFile.write(bArr);
                    return;
                }
                throw AnonymousClass001.A0H("Attempted to write bytes without acquiring a lock first!");
            }
        }, 256));
        this.A04 = file;
    }
}
