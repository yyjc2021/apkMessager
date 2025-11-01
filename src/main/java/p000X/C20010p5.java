package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* renamed from: X.0p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20010p5 implements InterfaceC13230bV {
    public File A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A1C;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File fileA0F = AnonymousClass001.A0F(this.A00, "tls_report.txt");
        if (fileA0F.exists()) {
            byte[] bArr = new byte[8];
            try {
                FileInputStream fileInputStream = new FileInputStream(fileA0F);
                try {
                    int i = fileInputStream.read(bArr);
                    fileInputStream.close();
                    if (i != 8) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        AbstractC23000uN.A01("bytes_read", Integer.toString(i), mapA0w).BuH(AbstractC19750od.A00(C0RG.A1C), mapA0w);
                        return;
                    }
                    C19700oY.A02(AbstractC19630oQ.A3N, c19700oY, (bArr[3] << 24) | bArr[0] | (bArr[1] << 8) | (bArr[2] << 16));
                    C19700oY.A02(AbstractC19630oQ.A3O, c19700oY, (bArr[7] << 24) | bArr[4] | (bArr[5] << 8) | (bArr[6] << 16));
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException | IOException e) {
                AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A1C), e, null);
            }
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
