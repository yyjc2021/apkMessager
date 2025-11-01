package p000X;

import android.content.Context;
import android.view.animation.PathInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Anu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22575Anu extends C1H4 {
    public final E82 A00;
    public final E85 A01;
    public final MigColorScheme A02;
    public final ImmutableList A03;
    public final Function0 A04;
    public final Function0 A05;
    public final boolean A06;
    public final boolean A07;
    public final FbUserSession A08;
    public final boolean A09;

    public C22575Anu(FbUserSession fbUserSession, E82 e82, E85 e85, MigColorScheme migColorScheme, ImmutableList immutableList, Function0 function0, Function0 function02, boolean z, boolean z2) {
        C24750yX.A0G(function02, 10);
        this.A08 = fbUserSession;
        this.A03 = immutableList;
        this.A02 = migColorScheme;
        this.A01 = e85;
        this.A00 = e82;
        this.A09 = z;
        this.A05 = function0;
        this.A06 = z2;
        this.A07 = true;
        this.A04 = function02;
    }

    private final int A05(InterfaceC881248q interfaceC881248q) {
        C272118f.A01(69215);
        int iA05 = AbstractC81593qX.A05(AbstractC22358AkJ.A0E(interfaceC881248q.AgU()), AbstractC22356AkH.A0D().widthPixels);
        int i = 7;
        while (iA05 <= 48.0f + 12.0f + 72.0f + (i * 32) + ((i - 1) * 6)) {
            i--;
            if (3 >= i) {
                return 4;
            }
        }
        return i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC125495vT enumC125495vT = EnumC125495vT.A0E;
        int iA00 = enumC125495vT.A00();
        Integer num = C0RG.A0j;
        PathInterpolator pathInterpolatorA00 = AbstractC22577Anw.A00(num);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C2S0 c2s0 = new C2S0(pathInterpolatorA00, iA00);
        C2S0 c2s02 = new C2S0(AbstractC22577Anw.A00(C0RG.A0u), enumC125495vT.A00());
        EnumC125495vT enumC125495vT2 = EnumC125495vT.A0A;
        C2S0 c2s03 = new C2S0(AbstractC22577Anw.A00(num), enumC125495vT2.A00());
        boolean z = this.A07;
        float f = z ? 30.0f : 40.0f;
        Integer num2 = C0RG.A0C;
        C125505vU c125505vU = new C125505vU(num2, f);
        C125505vU c125505vU2 = new C125505vU(C0RG.A0N, z ? -50.0f : 50.0f);
        int iA05 = A05(c479229a);
        C09710Mg c09710Mg = new C09710Mg(iA05 - 1, 0, -1);
        ArrayList arrayListA1R = AnonymousClass177.A1R(c09710Mg);
        Iterator it = c09710Mg.iterator();
        while (it.hasNext()) {
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, AbstractC10760Rg.A0V("IN_CALL_REACTION_TRAY_REVEAL_EMOJI_", ((AbstractC09700Me) it).A00()));
            c51932RwA00.A03(C2IU.A03);
            c51932RwA00.A01(0.0f);
            c51932RwA00.A02 = c2s03;
            arrayListA1R.add(c51932RwA00);
        }
        Object[] array = arrayListA1R.toArray(new C51932Rw[0]);
        int iA002 = (enumC125495vT.A00() - enumC125495vT2.A00()) / iA05;
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        EnumC51922Rv enumC51922Rv2 = AbstractC51872Rq.A04;
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv2, "IN_CALL_REACTION_TRAY_REVEAL");
        AnonymousClass488 anonymousClass488 = C2IU.A03;
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A01(0.0f);
        c51932RwA002.A02 = c2s0;
        AnonymousClass488 anonymousClass4882 = C2IU.A07;
        c51932RwA002.A03(anonymousClass4882);
        c51932RwA002.A04(c125505vU);
        c51932RwA002.A02 = c2s0;
        AnonymousClass488 anonymousClass4883 = C2IU.A08;
        c51932RwA002.A03(anonymousClass4883);
        c51932RwA002.A04(c125505vU2);
        c51932RwA002.A02 = c2s0;
        arrayListA0u.add(c51932RwA002);
        C0MG.A00(array, arrayListA0u);
        C123295rH c123295rH = new C123295rH((AbstractC51872Rq[]) arrayListA0u.toArray(new C51932Rw[arrayListA0u.size()]), iA002);
        C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv2, "IN_CALL_REACTION_TRAY_REVEAL");
        c51932RwA003.A03(anonymousClass488);
        c51932RwA003.A02(0.0f);
        c51932RwA003.A02 = c2s02;
        c51932RwA003.A03(anonymousClass4882);
        c51932RwA003.A05(c125505vU);
        c51932RwA003.A02 = c2s02;
        c51932RwA003.A03(anonymousClass4883);
        c51932RwA003.A05(c125505vU2);
        c51932RwA003.A02 = c2s02;
        C2S1.A00(c479229a, new C123295rH(c123295rH, c51932RwA003));
        C29Y c29y = C29X.A02;
        Integer num3 = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num3, 100.0f, 0));
        Integer num4 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num4, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A09) {
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165647oU.A0Q(null, num3, num4, 100.0f, 0), new C22819AsD(this, 6), 2);
            Integer num5 = C0RG.A0D;
            C29X c29xA01 = C61692qy.A01(c29xA0W, num5, "EmojiReactionTrayBackground", 2);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C28u c28u = C28u.CENTER;
            C29X c29xA012 = C61692qy.A01(AbstractC22361AkM.A0O(AbstractC165637oT.A0O(null, num2, 108.0d, 0), num2, 1), num4, z ? C28u.FLEX_START : C28u.FLEX_END, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            EnumC51922Rv enumC51922Rv3 = EnumC51922Rv.LOCAL;
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(AbstractC165627oS.A0X(c41681s63, c29xA012, enumC51922Rv3, "IN_CALL_REACTION_TRAY_REVEAL"), C0RG.A0A, 0, Double.doubleToRawLongBits(z ? 50.0d : 24.0d)), num5, 0, Double.doubleToRawLongBits(z ? 24.0d : 60.0d));
            long jA03 = AbstractC165617oR.A03();
            long jA0G = AbstractC165627oS.A0G();
            Integer num6 = C0RG.A06;
            C29X c29xA0L = AbstractC165637oT.A0L(c29xA002, AbstractC165607oQ.A0s(num6, 0, jA03), 0, jA0G);
            C2GD c2gd = C2GD.RELATIVE;
            Integer num7 = C0RG.A0Y;
            C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(c29xA0L, num7, c2gd, 1), num7, 24.0d, 1);
            Context contextA00 = AbstractC480329m.A00(c2h4A0V2);
            MigColorScheme migColorScheme = this.A02;
            C29X c29xA013 = C61692qy.A01(c29xA0O, num4, new C64X(C0CS.A00(contextA00, 18.0f), migColorScheme.Ap3()), 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            FbUserSession fbUserSession = this.A08;
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num5, 0, AbstractC165627oS.A0C()), num4, c28u, 1);
            C41681s6 c41681s65 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            int i = 0;
            for (Object obj : AbstractC12100Xa.A0p(this.A03, A05(c2h4A0V5))) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                String str = (String) obj;
                C24750yX.A0F(str);
                c2h4A0V5.A00(new C25190Brv(fbUserSession, AbstractC165627oS.A0X(c2h4A0V5.A00, C61682qx.A00(null, C0RG.A0G, 0, jA03), enumC51922Rv3, AbstractC10760Rg.A0V("IN_CALL_REACTION_TRAY_REVEAL_EMOJI_", i)), this.A01, str, E1G.A00, AbstractC165627oS.A0D(), false, false));
                i = i2;
            }
            AbstractC22359AkK.A1J(new C24955Bo8(fbUserSession, AbstractC165607oQ.A0b(new C22819AsD(this, 5)), C61682qx.A00(null, C0RG.A0G, 0, jA03), migColorScheme), c41681s65, c2h4A0V5, c2h4A0V4, c29xA0N);
            AbstractC165627oS.A1H(new C24997Boo(fbUserSession, C61692qy.A01(null, num4, c28u, 1), this.A00, migColorScheme, this.A06), c41681s65, AbstractC165627oS.A0V(c41681s65), c2h4A0V4, C61682qx.A00(C61692qy.A01(null, num4, C28u.STRETCH, 1), num6, 0, jA03));
            c2h4A0V3.A00(C2H5.A0J(c41681s64, c2h4A0V4, null, c28u, c28u));
            c2h4A0V2.A00(C2H5.A0i(c41681s63, c2h4A0V3, c29xA013, c28u));
            c2h4A0V.A00(C2H5.A0e(c41681s62, c2h4A0V2, c29xA01));
        }
        return C2H5.A0e(c41681s6, c2h4A0V, c29xA00);
    }
}
