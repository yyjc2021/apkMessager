package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.2EF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2EF {
    public final C2DU A00;

    public C2EF(C2DU c2du) {
        this.A00 = c2du;
    }

    public void A00(InputStream inputStream, OutputStream outputStream) {
        C2DU c2du = this.A00;
        byte[] bArr = (byte[]) c2du.get(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                if (i == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i);
                }
            } finally {
                c2du.Cml(bArr);
            }
        }
    }
}
