package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nt */
/* loaded from: classes5.dex */
public final class C196509Nt extends C1H4 {
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final MigColorScheme A03;
    public final Function0 A04;
    public final Function2 A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final int A0B;
    public final int A0C;
    public final List A0D;

    public C196509Nt(FbUserSession fbUserSession, MigColorScheme migColorScheme, List list, Function0 function0, Function2 function2, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C18Q.A0W(fbUserSession, migColorScheme, list);
        this.A02 = fbUserSession;
        this.A03 = migColorScheme;
        this.A0D = list;
        this.A07 = z;
        this.A05 = function2;
        this.A0C = i;
        this.A0B = i2;
        this.A06 = z2;
        this.A0A = z3;
        this.A09 = z4;
        this.A08 = z5;
        this.A01 = i3;
        this.A00 = i4;
        this.A04 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29V c29v;
        int iAsk;
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C187458rp(this, 18));
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22476AmG(47, this, c479229a));
        List<EAW> list = this.A0D;
        if (list.isEmpty()) {
            return null;
        }
        Object objA00 = C2J4.A00(c479229a, C21709AXw.A00, new Object[0]);
        if (this.A07) {
            c29v = C29V.A05;
            iAsk = this.A03.Ask();
        } else {
            c29v = C29V.A09;
            iAsk = this.A01;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (this.A0A) {
            arrayListA0t.add(C9R4.A00);
        }
        for (EAW eaw : list) {
            C24750yX.A0G(eaw, 1);
            C9R2 c9r2 = new C9R2();
            c9r2.A00 = eaw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c9r2);
        }
        if (this.A09) {
            arrayListA0t.add(this.A08 ? 0 : arrayListA0t.size(), C9R3.A00);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0P(null, C0RG.A00, 0), C0RG.A0u, 0, Double.doubleToRawLongBits(36.0d)), C0RG.A0A, 0, Double.doubleToRawLongBits(this.A0C)), C0RG.A0D, 0, Double.doubleToRawLongBits(this.A0B)), C0RG.A0Y, function1A01);
        long jA06 = AbstractC165617oR.A06();
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, new C2H6(AbstractC165627oS.A0B()), new C2H6(jA06), new C2H6(jA06));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655 = new AnonymousClass655(c41681s6);
        AnonymousClass655.A02(anonymousClass655, arrayListA0t, C21792AaT.A00, new C21843AbI(iAsk, 1, this, objA00, c29v, function2A02));
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0Y, null, AnonymousClass657.A07(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
