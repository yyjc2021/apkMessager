package p000X;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* renamed from: X.1A6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1A6 {
    public RandomAccessFile A00;
    public FileLock A01;
    public final File A02;

    public C1A6(File file) {
        this.A02 = file;
    }

    public static void A00(File file, RandomAccessFile randomAccessFile) throws IOException {
        try {
            randomAccessFile.close();
        } catch (IOException e) {
            C18960nH.A0L("GatekeeperRepository", "Cannot close file %s", e, file);
        }
    }

    public void A01() throws IOException {
        FileLock fileLock = this.A01;
        RandomAccessFile randomAccessFile = this.A00;
        this.A01 = null;
        this.A00 = null;
        try {
            fileLock.release();
        } catch (IOException e) {
            C18960nH.A0L("GatekeeperRepository", "Cannot release a lock to file %s", e, this.A02);
        }
        A00(this.A02, randomAccessFile);
    }

    public boolean A02() throws IOException {
        RandomAccessFile randomAccessFile;
        File file = this.A02;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (IOException e) {
            C18960nH.A0K("GatekeeperRepository", "Cannot create file %s", e, file);
            randomAccessFile = null;
        }
        if (randomAccessFile != null) {
            try {
                FileLock fileLockLock = randomAccessFile.getChannel().lock();
                if (fileLockLock != null) {
                    this.A00 = randomAccessFile;
                    this.A01 = fileLockLock;
                    return true;
                }
            } catch (IOException | OverlappingFileLockException e2) {
                C18960nH.A0K("GatekeeperRepository", "Cannot acquire a lock to file %s", e2, file);
                A00(file, randomAccessFile);
            }
            A00(file, randomAccessFile);
        }
        return false;
    }
}
