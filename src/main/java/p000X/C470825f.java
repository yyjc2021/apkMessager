package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.25f */
/* loaded from: classes2.dex */
public final class C470825f {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C4GU A07;
    public final C0K4 A08;
    public final C0WC A09;

    public C470825f(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A06 = C273518x.A00(16398);
        this.A02 = C273518x.A00(65663);
        this.A03 = C273318u.A01(context, 66318);
        this.A05 = C273318u.A01(context, 68318);
        this.A04 = C273318u.A01(context, 98373);
        this.A08 = AnonymousClass016.A00(C0RG.A01, new C61812rB(this, 15));
        this.A07 = new C63152tP(this, 3);
        this.A09 = AbstractC07270Ab.A00(C40291pP.A00);
    }

    public static final void A00(C470825f c470825f) {
        Object value = c470825f.A08.getValue();
        C24750yX.A0C(value);
        C1E6.A0E(new C62602sU(c470825f, 3), ((C40311pR) value).A0u(), (Executor) c470825f.A06.A00.get());
    }
}
