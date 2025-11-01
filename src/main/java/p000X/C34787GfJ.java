package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GfJ */
/* loaded from: classes7.dex */
public final class C34787GfJ implements InterfaceC162087iA {
    public final C0M4 A01 = C271818c.A00(16414);
    public final C0M4 A00 = C271918d.A00(99143);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        C124105sr c124105sr = (C124105sr) C1C7.A04(fbUserSessionA00, 100380);
        Object objA04 = C1C7.A04(fbUserSessionA00, 99138);
        C2AH c2ahA01 = c124105sr.A01();
        C1E6.A0C(this.A01, new EGA(10, c51k, objA04, this), c2ahA01);
        try {
            C1FZ.A00(c2ahA01);
            return true;
        } catch (ExecutionException e) {
            AbstractC19000nL.A04("ProfileBadgeMessageRequestSummaryLoggerConditionalWorker", "Failed to get message requests count", e);
            return false;
        }
    }
}
