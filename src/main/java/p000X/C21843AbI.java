package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AbI, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21843AbI extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f849$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21843AbI(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.f849$t = i2;
        this.A04 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A02 = obj4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f849$t) {
            case 0:
                C479229a c479229a = (C479229a) obj;
                C24750yX.A0G(c479229a, 0);
                C9OY c9oy = (C9OY) this.A04;
                C41681s6 c41681s6 = c479229a.A06;
                C9HX c9hx = (C9HX) this.A03;
                int i = this.A00;
                Function1 function1 = (Function1) this.A02;
                C44301x5 c44301x5 = new C44301x5();
                C9OY.A05(c479229a, c9oy, c9hx, null, function1, i).measure(c41681s6, 0, 0, c44301x5, false);
                C28u c28u = C28u.FLEX_END;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 0, AbstractC165627oS.A0B());
                C41681s6 c41681s6AgU = c479229a.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                C6G4 c6g4A06 = C9OY.A06(null, c2h4A0V, c9oy);
                c6g4A06.A2d(C9OY.A05(c2h4A0V, c9oy, c9hx, null, function1, 1));
                c6g4A06.A0f(100.0f);
                c6g4A06.A1J(AbstractC165617oR.A02(c2h4A0V, AbstractC165617oR.A07(c44301x5.A01)) + AbstractC165637oT.A05(c2h4A0V, 12.0d));
                c6g4A06.A1o(c28u);
                c6g4A06.A0v(4.0f);
                c2h4A0V.A00(c6g4A06.A2N());
                return C2H5.A0I(c41681s6AgU, c2h4A0V, c29xA00, c28u);
            case 1:
                C120955my c120955my = (C120955my) obj;
                AbstractC198719aB abstractC198719aB = (AbstractC198719aB) obj2;
                boolean zA0Q = C24750yX.A0Q(0, c120955my, abstractC198719aB);
                if (abstractC198719aB instanceof C9R2) {
                    C196509Nt c196509Nt = (C196509Nt) this.A04;
                    FbUserSession fbUserSession = c196509Nt.A02;
                    MigColorScheme migColorScheme = c196509Nt.A03;
                    EAW eaw = ((C9R2) abstractC198719aB).A00;
                    boolean z = c196509Nt.A07;
                    return new C25103BqW(fbUserSession, (C45761zk) this.A01, (C29V) this.A03, eaw, migColorScheme, (Function2) this.A02, c196509Nt.A01, c196509Nt.A00, z, c196509Nt.A06);
                }
                if (abstractC198719aB instanceof C9R4) {
                    C196509Nt c196509Nt2 = (C196509Nt) this.A04;
                    return new C25103BqW(c196509Nt2.A02, (C45761zk) this.A01, (C29V) this.A03, COD.A09, c196509Nt2.A03, (Function2) this.A02, c196509Nt2.A01, c196509Nt2.A00, c196509Nt2.A07, false);
                }
                if (!(abstractC198719aB instanceof C9R3)) {
                    throw C18N.A16();
                }
                C196509Nt c196509Nt3 = (C196509Nt) this.A04;
                C45761zk c45761zk = (C45761zk) this.A01;
                int i2 = this.A00;
                int i3 = c196509Nt3.A00;
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(18.0d);
                long jA04 = AbstractC165617oR.A04();
                C41681s6 c41681s6AgU2 = c120955my.AgU();
                C6G4 c6g4A05 = C6G3.A05(c41681s6AgU2);
                c6g4A05.A2i(zA0Q);
                c6g4A05.A2W(i3);
                c6g4A05.A2T(AbstractC165617oR.A02(c120955my, jDoubleToRawLongBits));
                AbstractC165647oU.A15(c120955my, c6g4A05, jA04, false);
                C29Y c29y2 = C29X.A02;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0B());
                String strA08 = AbstractC480029j.A08(c120955my, 2132035572);
                Integer num = C0RG.A0C;
                C29X c29xA01 = C61692qy.A01(C61692qy.A01(c29xA002, num, strA08, 0), C0RG.A1G, new C29974E3p(0, c196509Nt3, c120955my), 2);
                boolean z2 = !c196509Nt3.A07;
                Integer num2 = C0RG.A0F;
                Boolean boolValueOf = Boolean.valueOf(z2);
                C29X c29xA012 = C61692qy.A01(c29xA01, num2, boolValueOf, 2);
                Integer num3 = C0RG.A01;
                C29X c29xA013 = C61692qy.A01(C61692qy.A01(c29xA012, num3, boolValueOf, 2), num3, "android.widget.Button", 0);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
                C2GG c2ggA05 = C2GF.A05(c2h4A0V2.A00);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(20.0d);
                AbstractC49322Fi.A00(c2ggA05, C61682qx.A00(C61682qx.A00(null, C0RG.A00, 0, jDoubleToRawLongBits2), num, 0, jDoubleToRawLongBits2));
                c2ggA05.A2T(c45761zk.A0A(EnumC34131dQ.A5n, 0));
                c2ggA05.A2P(i2);
                AbstractC165617oR.A17(c2ggA05, c2h4A0V2);
                c6g4A05.A2d(C2H5.A0Y(c41681s6AgU2, c2h4A0V2, c29xA013));
                return c6g4A05.A2N();
            default:
                View view = (View) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(view, 0);
                ImmutableList immutableList = ((C7MC) this.A02).A00;
                int size = (immutableList.size() - iA01) - 1;
                if (size >= 0 && size < immutableList.size()) {
                    ((C21426AMg) this.A04).A07.Bud(C41681s6.A00((C41681s6) this.A01), view, immutableList.size() >= this.A00 ? (InterfaceC21908AcS) this.A03 : new C131016Ek((AbstractC187088rA) AbstractC93744aC.A0g(immutableList, size), ((C131016Ek) ((InterfaceC21908AcS) this.A03)).A01));
                }
                return C0Es.A00;
        }
    }
}
