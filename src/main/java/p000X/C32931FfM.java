package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Future;

/* renamed from: X.FfM */
/* loaded from: classes7.dex */
public final class C32931FfM {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Future A05;

    public final void A00(Context context, FbUserSession fbUserSession, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        Future future = this.A05;
        if (future != null) {
            future.cancel(false);
        }
        this.A05 = C2AA.A02(ECW.A01(new C29728DxL(2, this, fbUserSession, context, z), 34), C2AA.A00(new EL1(new HK8(fbUserSession, this, str, 18), 10), ((C30299EHe) C273418w.A0D(this.A04)).A01(C18N.A0a(str)), C273418w.A0E(this.A03)), C273418w.A0E(this.A03));
    }
}
