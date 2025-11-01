package p000X;

import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24674Bjb extends C1H4 {
    public Drawable A00;
    public FbUserSession A01;
    public C26851Ckb A02;
    public MigColorScheme A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25443Bwh c25443Bwh;
        AnonymousClass271 anonymousClass271A0a;
        C22877At9 c22877At9A2N;
        C24750yX.A0G(c479229a, 0);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        C29Y c29y = C29X.A02;
        int iBHB = this.A03.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        MigColorScheme migColorScheme = this.A03;
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(false);
        C28261DSh.A02(migColorScheme, c93934aXA0X, this, 110);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA002, num, c28u, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s63);
        c22826AsKA05.A1o(c28u);
        C29X c29xA012 = C61692qy.A01(null, num, c28u, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s64, 0);
        c49312FhA05.A2R(d9fA0T.A03(COA.A0F, this.A03));
        c49312FhA05.A0p(245.0f);
        c49312FhA05.A0a(180.0f);
        AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA05);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s64, false);
        c2heA0o.A17(2132022829);
        c2heA0o.A2h(2132022829);
        c2heA0o.A2p(this.A03);
        c2heA0o.A2a();
        c2heA0o.A2U();
        c2heA0o.A0s(AbstractC26689Chx.A01);
        float f = AbstractC26689Chx.A00;
        c2heA0o.A0u(f);
        c2heA0o.A2Q();
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0o);
        String str = this.A04;
        if (AbstractC18130li.A0Q(str)) {
            anonymousClass271A0a = null;
        } else {
            C29X c29xA0X = AbstractC22362AkN.A0X(C61692qy.A01(null, num, C28u.STRETCH, 1), AbstractC22353AkE.A0n(0, AbstractC22352AkD.A04(f)), 0, Double.doubleToRawLongBits(30.0d));
            long jA08 = AbstractC22359AkK.A08(EnumC45451zD.A04);
            Integer num3 = C0RG.A08;
            C29X c29xA013 = C61692qy.A01(AbstractC165637oT.A0U(C61692qy.A01(C61682qx.A00(c29xA0X, num3, 0, jA08), num, this.A00, 2), AbstractC480029j.A09(c2h4A0V3, this.A04, 2132022827), 0), num3, "EncryptedBackupsFortyDigitCodeGenerationComponent-code", 2);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            if (this.A06) {
                MigColorScheme migColorScheme2 = this.A03;
                String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132022828);
                C29671DwQ c29671DwQA00 = C29671DwQ.A00(this, 8);
                ArrayList arrayListA1D = AbstractC16250gj.A1D(new InputFilter.AllCaps());
                C24750yX.A0G(fbUserSession, 1);
                AbstractC165617oR.A1W(arrayListA1D, 8, migColorScheme2);
                C25128Bqv c25128Bqv = new C25128Bqv();
                c25128Bqv.A04 = fbUserSession;
                c25128Bqv.A02 = 4;
                c25128Bqv.A03 = 2;
                c25128Bqv.A01 = 5;
                c25128Bqv.A0C = false;
                c25128Bqv.A07 = str;
                c25128Bqv.A05 = null;
                c25128Bqv.A09 = arrayListA1D;
                c25128Bqv.A00 = 4097;
                c25128Bqv.A08 = strA08;
                c25128Bqv.A06 = migColorScheme2;
                c25128Bqv.A0B = null;
                c25128Bqv.A0A = c29671DwQA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25443Bwh = c25128Bqv;
            } else {
                C41681s6 c41681s65 = c2h4A0V4.A00;
                C25443Bwh c25443Bwh2 = new C25443Bwh();
                C24042BYp c24042BYp = new C24042BYp(c25443Bwh2, c41681s65, 0, 0);
                c24042BYp.A03 = AbstractC22356AkH.A1a();
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                c24042BYp.A02 = bitSetA1D;
                c24042BYp.A01 = c25443Bwh2;
                c24042BYp.A00 = c41681s65;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25443Bwh2.A04 = fbUserSession;
                bitSetA1D.set(1);
                c25443Bwh2.A07 = this.A03;
                bitSetA1D.set(0);
                c24042BYp.A2L(AbstractC480029j.A09(c2h4A0V4, this.A04, 2132022827));
                c24042BYp.A2A("EncryptedBackupsFortyDigitCodeGenerationComponent-code");
                String strA082 = AbstractC480029j.A08(c2h4A0V4, 2132022828);
                C25443Bwh c25443Bwh3 = c24042BYp.A01;
                c25443Bwh3.A09 = strA082;
                c25443Bwh3.A0B = false;
                AbstractC165617oR.A1L(c24042BYp, C29966E3h.A00(this, 26));
                c24042BYp.A01.A08 = str;
                C25443Bwh c25443BwhA2N = c24042BYp.A2N();
                C24750yX.A0F(c25443BwhA2N);
                c25443Bwh = c25443BwhA2N;
            }
            c2h4A0V4.A00(c25443Bwh);
            anonymousClass271A0a = C2H5.A0a(c41681s64, c2h4A0V4, c29xA013);
        }
        c2h4A0V3.A00(anonymousClass271A0a);
        C29X c29xA014 = C61692qy.A01(null, num, c28u, 1);
        long jA04 = AbstractC22352AkD.A04(f);
        Integer num4 = C0RG.A0G;
        C29X c29xA003 = C61682qx.A00(c29xA014, num4, 0, jA04);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        C41681s6 c41681s66 = c2h4A0V5.A00;
        C2HE c2heA05 = C2H9.A05(c41681s66, 0);
        c2heA05.A2A("EncryptedBackupsFortyDigitCodeGenerationComponent-description");
        c2heA05.A2w(new Object[]{AbstractC22360AkL.A0q(c41681s66.A0C)}, 2132022825);
        c2heA05.A2p(this.A03);
        c2heA05.A2Q();
        c2heA05.A2Z();
        c2heA05.A2V();
        c2heA05.A2H(true);
        c2heA05.A0s(30.0f);
        c2heA05.A0u(f);
        AbstractC165627oS.A1H(c2heA05.A2N(), c41681s64, c2h4A0V5, c2h4A0V3, c29xA003);
        c22826AsKA05.A2R(C2H5.A0B(c41681s63, c2h4A0V3, c29xA012));
        AbstractC165627oS.A1I(c22826AsKA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        if (this.A05) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s62);
            c22876At8A05.A2P(25.0f);
            c22876At8A05.A2Q(this.A03);
            c22877At9A2N = c22876At8A05.A2N();
        } else {
            c22877At9A2N = null;
        }
        c2h4A0V.A00(c22877At9A2N);
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0t(num, c28u, 1), 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA0T, AbstractC165607oQ.A0s(num4, 0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V6.A00);
        c22824AsIA05.A2Q(2132022826);
        c22824AsIA05.A2R(this.A03);
        c22824AsIA05.A1o(c28u);
        AbstractC93744aC.A1E(c22824AsIA05, EnumC45451zD.A05);
        AbstractC165617oR.A1L(c22824AsIA05, C29966E3h.A00(this, 25));
        c22824AsIA05.A27("EncryptedBackupsFortyDigitCodeGenerationComponent-continue");
        AbstractC22358AkJ.A1C(c22824AsIA05.A2N(), c41681s62, c2h4A0V6, c2h4A0V, c29xA0Y);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
