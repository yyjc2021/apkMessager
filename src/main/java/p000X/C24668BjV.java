package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.BitSet;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BjV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24668BjV extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public BSe A03;
    public MigColorScheme A04;
    public String A05;
    public Function2 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29279Dq4.A00);
        Object objA05 = AbstractC272018e.A05(83048);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        MigColorScheme migColorScheme = this.A04;
        int[] iArr = (int[]) C2J4.A00(c479229a, C22592AoB.A00(this, 38), AnonymousClass001.A1Z(migColorScheme.B7L()));
        int[] iArr2 = (int[]) C2J4.A00(c479229a, C22592AoB.A00(this, 37), AnonymousClass001.A1a(Integer.valueOf(migColorScheme.B7L()), migColorScheme.Aw7()));
        C2JG c2jgA00 = C2JB.A00(c479229a, C29282Dq7.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29280Dq5.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29281Dq6.A00);
        boolean zA1S = AbstractC93754aD.A1S(((fbSharedPreferencesA0W.AxM(C18O.A0K(C1DM.A0q, String.valueOf(this.A00)), interfaceC17960lNA0P.now()) + LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) > interfaceC17960lNA0P.now() ? 1 : ((fbSharedPreferencesA0W.AxM(C18O.A0K(C1DM.A0q, String.valueOf(this.A00)), interfaceC17960lNA0P.now()) + LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == interfaceC17960lNA0P.now() ? 0 : -1)));
        BSe bSe = this.A03;
        int i = bSe.A00;
        Integer numValueOf = Integer.valueOf(i);
        int i2 = bSe.A01;
        C2JI.A00(c479229a, C22496Ama.A00(c2jgA00, this, c2jgA002, 7), AnonymousClass001.A1a(numValueOf, i2));
        float fA02 = zA1S ? AbstractC22358AkJ.A02(c2jgA00) : i == 0 ? 0.03f : i / i2;
        if (AbstractC165627oS.A1Y(c2jgA003)) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C24046BYt c24046BYtA05 = C25410BwA.A05(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, C0RG.A00, migColorScheme.Ab7(), 2);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A08;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61682qx.A00(c29xA0Q, num, 0, jA05), C0RG.A0C, new C22419AlJ(14, this, objA05, interfaceC17960lNA0P, fbSharedPreferencesA0W, c1075453gA00));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0c = AbstractC22362AkN.A0c(AbstractC22361AkM.A0I(null), EnumC45451zD.A07, num, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s64, migColorScheme, 0);
        c2heA0n.A2U();
        c2heA0n.A2d();
        c2heA0n.A2q(bSe.A09);
        c2heA0n.A2H(true);
        c2heA0n.A2D(true);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s64, c2h4A0V3, migColorScheme, c2heA0n, 0);
        c2heA0Y.A2V();
        c2heA0Y.A2W();
        c2heA0Y.A2q(bSe.A08);
        c2heA0Y.A2H(true);
        AbstractC22361AkM.A1E(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0c, c2heA0Y);
        if (bSe.A0A) {
            c2h4A0V2.A00(new C9NO(AbstractC165607oQ.A0b(C29979E3u.A00(objA05, fbSharedPreferencesA0W, this, c2jgA003, 21)), null, C9YR.A04, migColorScheme, "", true));
        }
        c2h4A0V.A00(C2H5.A0T(c41681s62, c2h4A0V2));
        BZ8 bz8A05 = C25471Bx9.A05(c41681s62);
        bz8A05.A2Q(fA02);
        bz8A05.A00.A02 = migColorScheme.AbD();
        bz8A05.A2P(6.0f);
        bz8A05.A00.A05 = true;
        if (AbstractC165627oS.A1Y(c2jgA002)) {
            iArr = iArr2;
        }
        bz8A05.A00.A06 = iArr;
        AbstractC93744aC.A1E(bz8A05, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC165617oR.A1G(bz8A05, enumC45451zD2);
        bz8A05.A2H(true);
        c2h4A0V.A00(bz8A05.A2N());
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        c2heA0n2.A2V();
        c2heA0n2.A2o(C29T.A0A);
        c2heA0n2.A2O(Layout.Alignment.ALIGN_OPPOSITE);
        c2heA0n2.A2q(bSe.A04);
        c2heA0n2.A2H(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n2);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s62);
        c22765ArHA05.A2R(migColorScheme);
        c22765ArHA05.A2T(bSe.A03);
        AbstractC93744aC.A1E(c22765ArHA05, enumC45451zD2);
        c24046BYtA05.A2O(AbstractC165607oQ.A0Y(C22765ArH.A06(DFJ.A01(objA05, c2h4A0V, this, 15), c22765ArHA05), c41681s6, c2h4A0V, c29xA0Y));
        c24046BYtA05.A01.A02 = migColorScheme;
        BitSet bitSet = c24046BYtA05.A02;
        bitSet.set(0);
        AbstractC88894Cm.A00(bitSet, c24046BYtA05.A03);
        c24046BYtA05.A0D();
        return c24046BYtA05.A01;
    }
}
