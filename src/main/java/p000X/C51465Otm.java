package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.Otm */
/* loaded from: classes10.dex */
public final class C51465Otm extends C132986Mz {
    public int A00;

    @Override // p000X.C132986Mz, p000X.InterfaceC55610RlX
    public long BAx(QJS qjs) {
        IOException iOException = qjs.A03;
        int i = qjs.A00;
        if (iOException instanceof C127345zI) {
            C127345zI c127345zI = (C127345zI) iOException;
            if (C158077bC.A02(c127345zI.headerFields, this.A00)) {
                return C158077bC.A00(c127345zI.headerFields, c127345zI.responseCode, i);
            }
        }
        if ((iOException instanceof C152217Ae) || (iOException instanceof FileNotFoundException) || (iOException instanceof C52139Pcn)) {
            return -9223372036854775807L;
        }
        return AbstractC50863Ofy.A09(AbstractC22355AkG.A04(i - 1) + 500, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }
}
