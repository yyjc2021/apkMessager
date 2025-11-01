package p000X;

import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes5.dex */
public final class A1I {
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        throw new java.io.IOException(r0.getMessage(), r0.getCause());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(File file, File file2, boolean z) throws IOException {
        if (C24750yX.areEqual(file.getCanonicalPath(), file2.getCanonicalPath())) {
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                if (z) {
                    byte[] bArr = new byte[4096];
                    loop0: while (true) {
                        long j = 1048576;
                        do {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break loop0;
                            }
                            fileOutputStream.write(bArr, 0, i);
                            j -= i;
                        } while (j >= 0);
                        Thread.sleep(0L);
                    }
                } else {
                    C0DY.A00(fileInputStream, fileOutputStream);
                }
                fileOutputStream.close();
                fileInputStream.close();
            } finally {
            }
        } finally {
        }
    }

    public final File A01(String str) {
        File fileA00 = C0RC.A00(Environment.DIRECTORY_PICTURES);
        C24750yX.A0C(fileA00);
        File file = new File(fileA00, C18M.A00(63));
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str);
    }
}
