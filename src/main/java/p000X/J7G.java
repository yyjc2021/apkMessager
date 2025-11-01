package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class J7G {
    public FbUserSession A00;
    public C273418w A01;
    public ListenableFuture A02;

    public final boolean A00(FbUserSession fbUserSession, C6HV c6hv) {
        C24750yX.A0G(fbUserSession, 0);
        if (!C6HW.A03(c6hv) || AbstractC12100Xa.A15(AbstractC16250gj.A1H(C6HV.A03, C6HV.A0Y), c6hv) || C6HW.A07(c6hv)) {
            return false;
        }
        try {
            if (((C45611zV) C273418w.A0D(this.A01)).A0H()) {
                if (AnonymousClass001.A1U(this.A02.get(3L, TimeUnit.SECONDS))) {
                    return false;
                }
            }
            return C18N.A1X(C1CO.A03(), 72341328170654509L);
        } catch (Exception unused) {
            return false;
        }
    }
}
