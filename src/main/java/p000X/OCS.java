package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OCS implements Runnable {
    public static final String __redex_internal_original_name = "ZeroPaidPingRun$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NLY A01;

    public OCS(FbUserSession fbUserSession, NLY nly) {
        this.A01 = nly;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        NLY nly = this.A01;
        FbUserSession fbUserSession = this.A00;
        C61402qR c61402qRA00 = NLY.A00(nly);
        nly.A02 = c61402qRA00;
        synchronized (nly.A07) {
            if (!nly.A0A) {
                C1E6.A0C(nly.A04, new C49918O4d(fbUserSession, nly), ((C60192oE) nly.A03.get()).A00(c61402qRA00).A02);
                ((C5F2) nly.A05.get()).A02(nly.A01, "paid_ping_request_individual");
            }
        }
        nly.A00++;
    }
}
