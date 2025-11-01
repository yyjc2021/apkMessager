package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.8bG */
/* loaded from: classes5.dex */
public final class C179028bG {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;

    public C179028bG(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = C273318u.A01(contextA00, 67000);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0B = C273318u.A01(contextA002, 66991);
        this.A0A = C273318u.A00(68097);
        this.A09 = C273318u.A00(68096);
        this.A03 = C273318u.A00(82820);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0D = C273318u.A01(contextA003, 67070);
        this.A02 = C273318u.A00(67773);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A0C = C273318u.A01(contextA004, 66736);
        this.A06 = C273318u.A00(68323);
        this.A05 = C273318u.A00(67525);
        this.A04 = C273318u.A00(67524);
        this.A07 = C273318u.A00(68003);
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68324);
    }
}
