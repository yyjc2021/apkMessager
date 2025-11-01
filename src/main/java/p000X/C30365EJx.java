package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.EJx */
/* loaded from: classes7.dex */
public final class C30365EJx {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C0K4 A03;

    public C30365EJx(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273318u.A00(82762);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A01 = C273318u.A01(contextA0H, 49521);
        this.A03 = AnonymousClass016.A00(C0RG.A0C, new C50366OOc(this, 10));
    }
}
