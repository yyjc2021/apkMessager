package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GBF {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A05;
    public final Context A07;
    public final C273418w A04 = C273318u.A00(98604);
    public final C273418w A06 = AbstractC165607oQ.A0K();

    public GBF() {
        Context contextA0D = C18N.A0D();
        this.A07 = contextA0D;
        this.A03 = C27791Ba.A00(contextA0D, 83093);
        this.A05 = C273518x.A00(100340);
        this.A00 = AbstractC22354AkF.A0I();
        this.A02 = C273518x.A00(68129);
        this.A01 = C273318u.A00(67868);
    }

    public final void A00(Context context, Intent intent, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36374HPz interfaceC36374HPz) {
        AbstractC165637oT.A1P(context, c0x0, fbUserSession);
        ((G9R) C273418w.A0D(this.A04)).A00(intent, fbUserSession, new C35139GlE(context, intent, c0x0, fbUserSession, interfaceC36374HPz, this), C273418w.A0E(this.A06));
    }
}
