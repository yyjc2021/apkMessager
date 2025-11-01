package p000X;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.2E5 */
/* loaded from: classes2.dex */
public final class C2E5 {
    public final C2Da A00(InputStream inputStream) {
        C24750yX.A0G(inputStream, 0);
        try {
            return ((C2E4) C2E4.A04.getValue()).A01(inputStream);
        } catch (IOException e) {
            AbstractC17230jx.A00(e);
            throw C0RU.createAndThrow();
        }
    }

    public final C2Da A01(String str) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    C2Da c2DaA01 = ((C2E4) C2E4.A04.getValue()).A01(fileInputStream2);
                    C4FW.A00(fileInputStream2);
                    return c2DaA01;
                } catch (IOException unused) {
                    fileInputStream = fileInputStream2;
                    C2Da c2Da = C2Da.A02;
                    C4FW.A00(fileInputStream);
                    return c2Da;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    C4FW.A00(fileInputStream);
                    throw th;
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
