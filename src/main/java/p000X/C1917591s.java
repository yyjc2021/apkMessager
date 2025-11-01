package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.91s */
/* loaded from: classes5.dex */
public final class C1917591s {
    public C63012tB A00;
    public String A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final InterfaceC09450Kv A0A;

    public C1917591s(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A07 = C273318u.A00(68171);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A05 = C273318u.A01(contextA0H, 69423);
        Context contextA0H2 = C18P.A0H();
        this.A03 = contextA0H2;
        C24750yX.A0C(contextA0H2);
        this.A09 = C27791Ba.A00(contextA0H2, 49494);
        this.A08 = C273318u.A00(66461);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A0A = new C21300AGg(this, 1);
    }
}
