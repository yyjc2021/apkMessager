package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5km */
/* loaded from: classes4.dex */
public final class C119785km {
    public MutableLiveData A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;

    public C119785km(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = AnonymousClass016.A01(new C186688qS(11, fbUserSession, this));
        this.A02 = C273518x.A00(67682);
        this.A03 = C273518x.A00(16436);
        this.A01 = C273518x.A00(131160);
        this.A04 = C273318u.A00(68005);
    }

    public final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C1XT c1xt = (C1XT) C1C7.A05(fbUserSession, 65548);
        long jA00 = C273418w.A00(this.A01);
        long millis = TimeUnit.DAYS.toMillis(1L);
        C273418w.A0G(this.A04);
        C273418w.A0J(this.A03, new C22478AmI(this, 0), c1xt.A06(jA00 - (millis * C1XP.A00(fbUserSession))));
    }
}
