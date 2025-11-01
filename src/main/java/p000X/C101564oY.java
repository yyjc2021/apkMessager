package p000X;

import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;

/* renamed from: X.4oY */
/* loaded from: classes4.dex */
public final class C101564oY extends MYT {
    public final File A00;

    public C101564oY(File file) {
        if (file != null) {
            this.A00 = file;
        } else {
            Preconditions.checkNotNull(file);
            throw C0RU.createAndThrow();
        }
    }

    public static byte[] A00(File file) {
        C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            c101574oZ.A00(fileInputStream);
            long size = fileInputStream.getChannel().size();
            boolean z = size >= 0;
            if (!z) {
                Preconditions.checkArgument(z, "expectedSize (%s) must be non-negative", size);
                throw C0RU.createAndThrow();
            }
            if (size > 2147483639) {
                throw new OutOfMemoryError(AbstractC10760Rg.A0K(size, " bytes is too large to fit in a byte array"));
            }
            int i = (int) size;
            byte[] bArrA02 = new byte[i];
            int i2 = i;
            while (true) {
                if (i2 > 0) {
                    int i3 = i - i2;
                    int i4 = fileInputStream.read(bArrA02, i3, i2);
                    if (i4 == -1) {
                        bArrA02 = Arrays.copyOf(bArrA02, i3);
                        break;
                    }
                    i2 -= i4;
                } else {
                    int i5 = fileInputStream.read();
                    if (i5 != -1) {
                        ArrayDeque arrayDeque = new ArrayDeque(22);
                        arrayDeque.add(bArrA02);
                        arrayDeque.add(new byte[]{(byte) i5});
                        bArrA02 = AbstractC112445Ot.A02(fileInputStream, arrayDeque, i + 1);
                    }
                }
            }
            return bArrA02;
        } catch (Throwable th) {
            try {
                c101574oZ.A01(th);
                throw C0RU.createAndThrow();
            } finally {
                c101574oZ.close();
            }
        }
    }

    @Override // p000X.MYT
    public /* bridge */ /* synthetic */ InputStream A02() {
        return new FileInputStream(this.A00);
    }

    public byte[] A03() {
        C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
        try {
            FileInputStream fileInputStream = new FileInputStream(this.A00);
            c101574oZ.A00(fileInputStream);
            long size = fileInputStream.getChannel().size();
            boolean z = size >= 0;
            if (!z) {
                Preconditions.checkArgument(z, "expectedSize (%s) must be non-negative", size);
                throw C0RU.createAndThrow();
            }
            if (size > 2147483639) {
                throw new OutOfMemoryError(AbstractC10760Rg.A0K(size, " bytes is too large to fit in a byte array"));
            }
            int i = (int) size;
            byte[] bArrA02 = new byte[i];
            int i2 = i;
            while (true) {
                if (i2 > 0) {
                    int i3 = i - i2;
                    int i4 = fileInputStream.read(bArrA02, i3, i2);
                    if (i4 == -1) {
                        bArrA02 = Arrays.copyOf(bArrA02, i3);
                        break;
                    }
                    i2 -= i4;
                } else {
                    int i5 = fileInputStream.read();
                    if (i5 != -1) {
                        ArrayDeque arrayDeque = new ArrayDeque(22);
                        arrayDeque.add(bArrA02);
                        arrayDeque.add(new byte[]{(byte) i5});
                        bArrA02 = AbstractC112445Ot.A02(fileInputStream, arrayDeque, i + 1);
                    }
                }
            }
            return bArrA02;
        } catch (Throwable th) {
            try {
                c101574oZ.A01(th);
                throw C0RU.createAndThrow();
            } finally {
                c101574oZ.close();
            }
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Files.asByteSource(");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
