package p000X;

import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public abstract class MYT {
    public void A01(OutputStream output) {
        Preconditions.checkNotNull(output);
        C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
        try {
            InputStream inputStreamA02 = A02();
            c101574oZ.A00(inputStreamA02);
            AbstractC112445Ot.A00(inputStreamA02, output);
        } finally {
        }
    }

    public abstract InputStream A02();
}
