package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7E implements InterfaceC44236KtI, InterfaceC44237KtJ, InterfaceC44238KtK {
    public final Drawable A00;
    public final CallerContext A01;
    public final EnumC40083Izx A02;
    public final EnumC39734Iu3 A03;
    public final String A04;
    public final String A05;

    public K7E(Drawable drawable, CallerContext callerContext, EnumC40083Izx enumC40083Izx, EnumC39734Iu3 enumC39734Iu3, String str, String str2) {
        AbstractC22360AkL.A1N(str, str2);
        this.A05 = str;
        this.A02 = enumC40083Izx;
        this.A03 = enumC39734Iu3;
        this.A04 = str2;
        this.A00 = drawable;
        this.A01 = callerContext;
    }

    private final I1Z A00(C41681s6 c41681s6) {
        String str = this.A05;
        return new IRB(this.A00, this.A01, EnumC41571rt.A29, null, this.A02, this.A03, null, null, str, this.A04, null, false).A06(c41681s6);
    }

    @Override // p000X.InterfaceC44236KtI
    public C40121J1k AIA(C41681s6 c41681s6) {
        I1Z i1zA00 = A00(c41681s6);
        C40121J1k c40121J1k = new C40121J1k();
        c40121J1k.A00 = i1zA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40121J1k;
    }

    @Override // p000X.InterfaceC44237KtJ
    public C40126J1p BUM(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        C37930I1a c37930I1a = new C37930I1a(c41681s6);
        EnumC39932IxF enumC39932IxF = EnumC39932IxF.A02;
        c37930I1a.A01 = enumC39932IxF;
        c37930I1a.A00 = Uri.EMPTY;
        c37930I1a.A00 = C0C4.A04(this.A05);
        if (this.A03.ordinal() == 0) {
            enumC39932IxF = EnumC39932IxF.A03;
        }
        c37930I1a.A01 = enumC39932IxF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40126J1p c40126J1p = new C40126J1p();
        c40126J1p.A00 = c37930I1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40126J1p;
    }

    @Override // p000X.InterfaceC44238KtK
    public C40601JKs Bdh(C41681s6 c41681s6, boolean z) {
        return new C40601JKs(A00(c41681s6));
    }
}
