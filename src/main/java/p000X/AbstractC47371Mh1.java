package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Mh1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47371Mh1 {
    public static void A00(File file, List list) throws IOException {
        FileInputStream fileInputStream = null;
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream((File) it.next());
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = fileInputStream2.read(bArr);
                            if (i > 0) {
                                fileOutputStreamA0b.write(bArr, 0, i);
                            }
                        }
                        fileInputStream2.close();
                        fileInputStream = fileInputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        fileInputStream.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream == null) {
                        throw th;
                    }
                }
            }
        } finally {
            fileOutputStreamA0b.close();
        }
    }
}
