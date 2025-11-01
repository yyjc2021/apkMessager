package p000X;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;

/* renamed from: X.0O9, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0O9 {
    public static byte[] A00(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrCopyOf;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            long size = fileInputStream.getChannel().size();
            if (size > 2147483647L) {
                throw new OutOfMemoryError(AbstractC10760Rg.A0X("file is too large to fit in a byte array: ", size, " bytes"));
            }
            if (size == 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C0DY.A00(fileInputStream, byteArrayOutputStream);
                bArrCopyOf = byteArrayOutputStream.toByteArray();
            } else {
                int i = (int) size;
                byte[] bArr = new byte[i];
                int i2 = i;
                while (true) {
                    if (i2 > 0) {
                        int i3 = i - i2;
                        int i4 = fileInputStream.read(bArr, i3, i2);
                        if (i4 == -1) {
                            bArrCopyOf = Arrays.copyOf(bArr, i3);
                            break;
                        }
                        i2 -= i4;
                    } else {
                        int i5 = fileInputStream.read();
                        if (i5 == -1) {
                            bArrCopyOf = bArr;
                        } else {
                            C17220jw c17220jw = new C17220jw();
                            c17220jw.write(i5);
                            C0DY.A00(fileInputStream, c17220jw);
                            bArrCopyOf = new byte[c17220jw.size() + i];
                            System.arraycopy(bArr, 0, bArrCopyOf, 0, i);
                            c17220jw.A00(bArrCopyOf, i);
                        }
                    }
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }
}
