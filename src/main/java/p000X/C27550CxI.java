package p000X;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.CxI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27550CxI {
    public final C4JT A00;
    public final C27511CwS A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0WC A06;
    public final C0WF A07;

    public C27550CxI(Context context, AnonymousClass473 anonymousClass473) {
        Integer num = C0RG.A0C;
        this.A02 = AnonymousClass016.A00(num, C29624Dvf.A00);
        this.A00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        C25861CHh c25861CHh = C25861CHh.A00;
        C24750yX.A0G(c25861CHh, 0);
        C27511CwS c27511CwS = new C27511CwS();
        c27511CwS.A00 = c25861CHh;
        c27511CwS.A01 = new ConcurrentHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c27511CwS;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41909JrY(EnumC39956Ixd.A03, null, "", null, null, U5H.A01, false));
        this.A06 = c0vwA10;
        this.A07 = AbstractC22352AkD.A0z(c0vwA10);
        this.A05 = AnonymousClass016.A00(num, C29627Dvi.A00);
        this.A03 = AnonymousClass016.A00(num, C29625Dvg.A00);
        this.A04 = AnonymousClass016.A00(num, C29626Dvh.A00);
    }

    public final void A00() {
        this.A01.A00();
        C0WC c0wc = this.A06;
        while (!c0wc.AH4(c0wc.getValue(), new C41909JrY(EnumC39956Ixd.A03, null, "", null, null, U5H.A01, false))) {
        }
    }
}
