package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E46 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1575$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E46(int i, int i2, Object obj, Object obj2) {
        super(2);
        this.f1575$t = i2;
        this.A00 = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f1575$t) {
            case 0:
                AbstractC22352AkD.A1P(obj2);
                AndroidCompositionLocals_androidKt.A00((InterfaceC10960Sg) obj, (AndroidComposeView) this.A02, (Function2) this.A01, AbstractC58458THb.A01(this.A00 | 1));
                return C0Es.A00;
            case 1:
                C120955my c120955my = (C120955my) obj;
                C0BU c0bu = (C0BU) obj2;
                boolean zA0V = C24750yX.A0V(c120955my, c0bu);
                int i = c0bu.A00;
                EGI egi = (EGI) c0bu.A01;
                C29Y c29y = C29X.A02;
                C27802D5c c27802D5c = (C27802D5c) this.A01;
                C24624Bin c24624Bin = (C24624Bin) this.A02;
                int i2 = this.A00;
                C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, new C29723DxG(c27802D5c, egi, c24624Bin, i, i2));
                C2GO c2goA00 = C2GL.A00(c120955my.A00);
                MigColorScheme migColorScheme = c24624Bin.A04;
                C24750yX.A0F(egi);
                EAE eae = c24624Bin.A02;
                FbUserSession fbUserSession = c24624Bin.A00;
                HashMap mapA03 = C05A.A03(C18O.A0y("position", i), C18O.A0y("num_items", i2));
                C24750yX.A0G(migColorScheme, zA0V ? 1 : 0);
                C24750yX.A0G(egi, 2);
                C18O.A1Q(eae, 8, fbUserSession);
                C24764Bl3 c24764Bl3 = new C24764Bl3();
                c24764Bl3.A07 = migColorScheme;
                c24764Bl3.A05 = egi;
                c24764Bl3.A01 = 100.0d;
                c24764Bl3.A00 = 168.0d;
                c24764Bl3.A02 = 8;
                c24764Bl3.A03 = zA0V ? 1 : 0;
                c24764Bl3.A06 = eae;
                c24764Bl3.A04 = fbUserSession;
                c24764Bl3.A08 = mapA03;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22358AkJ.A0U(c24764Bl3, c29xA0Y, c2goA00);
            case 2:
                C120955my c120955my2 = (C120955my) obj;
                MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = (MsgrQuicksnapArchiveReaction) obj2;
                boolean zA0V2 = C24750yX.A0V(c120955my2, msgrQuicksnapArchiveReaction);
                C29Y c29y2 = C29X.A02;
                C28u c28u = C28u.CENTER;
                Integer num = C0RG.A00;
                C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC165637oT.A0V(num, c28u, zA0V2 ? 1 : 0), num, new C22691Apr(this.A00, 14, this.A01));
                C25059Bpo c25059Bpo = (C25059Bpo) this.A02;
                C41681s6 c41681s6 = c120955my2.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                long j = C25059Bpo.A07;
                FbUserSession fbUserSession2 = c25059Bpo.A01;
                MigColorScheme migColorScheme2 = c25059Bpo.A03;
                C24750yX.A0H(fbUserSession2, zA0V2 ? 1 : 0, migColorScheme2);
                C24267Bd2 c24267Bd2 = new C24267Bd2();
                c24267Bd2.A00 = fbUserSession2;
                c24267Bd2.A02 = migColorScheme2;
                c24267Bd2.A01 = msgrQuicksnapArchiveReaction;
                return AbstractC22358AkJ.A0S(c24267Bd2, c41681s6, c2h4A0V, c29xA0Y2);
            case 3:
                C41754Jmz c41754Jmz = (C41754Jmz) obj;
                C41744Jmp c41744Jmp = (C41744Jmp) obj2;
                C24750yX.A0I(c41754Jmz, c41744Jmp);
                IQT.A05(c41754Jmz, (IQT) this.A02, c41744Jmp, null, C29650Dw5.A00, this.A00, AbstractC22352AkD.A02(this.A01));
                return C0Es.A00;
            default:
                C479229a c479229a = (C479229a) obj;
                long j2 = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c479229a, 0);
                long j3 = IR2.A0A;
                int iA02 = AbstractC22356AkH.A02(c479229a, j3);
                int i3 = this.A00;
                int iA01 = C49502Gb.A01(j2);
                boolean zA1W = AbstractC165627oS.A1W(iA02 * i3, iA01);
                C29Y c29y3 = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A00, 0, zA1W ? C2H6.A03(j3, i3) : AbstractC165617oR.A07(iA01));
                IR2 ir2 = (IR2) this.A02;
                String strValueOf = String.valueOf(i3);
                Iterable iterable = (Iterable) this.A01;
                Integer num2 = ir2.A03;
                C2H6 c2h6A0f = num2 != null ? AbstractC22352AkD.A0f(AbstractC22352AkD.A05(num2.intValue())) : null;
                Integer num3 = ir2.A02;
                C2H6 c2h6A0f2 = num3 != null ? AbstractC22352AkD.A0f(AbstractC22352AkD.A05(num3.intValue())) : null;
                Integer numA0s = AbstractC22354AkF.A0s();
                C27977DGz c27977DGz = ir2.A06 ? null : new C27977DGz();
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s6AgU = c479229a.AgU();
                AnonymousClass050 anonymousClass050 = c41681s6AgU.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                C120895ms c120895ms = new C120895ms(c41681s6AgU);
                C120895ms.A03(c120895ms, iterable, E3T.A00, E3U.A00, E3V.A00, new C43995Koq(3, ir2, zA1W));
                C120995n2 c120995n2 = new C120995n2(c4fk, null, c27977DGz, null, null, c29xA00, null, AnonymousClass657.A00(c41681s6AgU, c77983jn, AbstractC165617oR.A02(c479229a, jA04), i3, z), c120895ms.A01, null, null, null, null, c2h6A0f, c2h6A0f2, null, false, null, null, numA0s, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
                AbstractC138016dJ.A01(c120995n2, strValueOf);
                if (ir2.A05) {
                    return new BtZ(C2H5.A0F(c41681s6AgU, AbstractC22360AkL.A0O(c120995n2, c41681s6AgU), ir2.A00), null, null, null, null, 1, jA04, Double.doubleToRawLongBits(-1.0d), false, false);
                }
                return c120995n2;
        }
    }
}
