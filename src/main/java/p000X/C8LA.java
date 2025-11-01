package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8LA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8LA implements InterfaceC22266Aim {
    public static final Integer[] A09 = C0RG.A00(3);
    public InterfaceC22301AjO A00;
    public AbstractC186988qx A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C8LB A05;
    public final C8RR A06;
    public final C8BY A07;
    public final String A08;

    public C8LA(Context context, FbUserSession fbUserSession, C8RR c8rr, InterfaceC22301AjO interfaceC22301AjO, C8BY c8by, String str) {
        C24750yX.A0G(c8rr, 1);
        C24750yX.A0G(str, 3);
        C8LC c8lc = C8LB.A00;
        C24750yX.A0G(c8lc, 5);
        this.A06 = c8rr;
        this.A00 = interfaceC22301AjO;
        this.A07 = c8by;
        this.A08 = str;
        this.A05 = c8lc;
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A01 = new C40581pu(C05A.A0E());
    }
}
