package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Br9 */
/* loaded from: classes6.dex */
public final class C25142Br9 extends C1H4 {
    public FbUserSession A00;
    public E6N A01;
    public InterfaceC30118E9e A02;
    public CJW A03;
    public C26974Cmc A04;
    public MigColorScheme A05;
    public EnumC34121dP A06;
    public ImmutableList A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    private final C25043BpY A05(ImmutableList immutableList, String str) {
        FbUserSession fbUserSession = this.A00;
        C29Y c29y = C29X.A02;
        return new C25043BpY(fbUserSession, AbstractC22361AkM.A0P(AbstractC165637oT.A0V(C0RG.A00, C28u.CENTER, 1), C22404Al4.A0B(this, 20)), this.A05, immutableList, str, 90.0f, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00cc  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        int i;
        String str;
        int i2;
        String strA08;
        C24750yX.A0G(c479229a, 0);
        C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A05;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC34121dP enumC34121dP = this.A06;
        if (enumC34121dP != null) {
            C24044BYr c24044BYrA05 = C25465Bx3.A05(c2h4A0V.A00);
            FbUserSession fbUserSession = this.A00;
            C25465Bx3 c25465Bx3 = c24044BYrA05.A01;
            c25465Bx3.A00 = fbUserSession;
            BitSet bitSet = c24044BYrA05.A02;
            bitSet.set(2);
            c25465Bx3.A03 = enumC34121dP;
            c25465Bx3.A01 = this.A02;
            bitSet.set(4);
            c25465Bx3.A07 = this.A0A;
            bitSet.set(3);
            c24044BYrA05.A01.A05 = AbstractC480029j.A08(c2h4A0V, this.A0B ? 2132029099 : 2132029106);
            c24044BYrA05.A02.set(5);
            String strA082 = AbstractC480029j.A08(c2h4A0V, 2132029101);
            C25465Bx3 c25465Bx32 = c24044BYrA05.A01;
            c25465Bx32.A04 = strA082;
            BitSet bitSet2 = c24044BYrA05.A02;
            bitSet2.set(0);
            c25465Bx32.A02 = migColorScheme;
            bitSet2.set(1);
            c2h4A0V.A00(c24044BYrA05.A2N());
        }
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num2 = C0RG.A08;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA05);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        String str2 = this.A08;
        if (str2 != null) {
            ImmutableList immutableList = this.A07;
            if (C27816D5r.A01(immutableList)) {
                c1gbA2N = A05(immutableList, str2);
            } else if (((C53222Yx) C272118f.A01(68618)).A01() && str2 == null && this.A07.isEmpty()) {
                InterfaceC78183kB interfaceC78183kBA0Q = AbstractC22356AkH.A0W(fbUserSession2).A0Q(C18P.A0Y());
                C53292Zf c53292Zf = AbstractC53282Ze.A00;
                C24750yX.A0D(c53292Zf);
                MigColorScheme migColorScheme2 = this.A05;
                C29X c29xA0P = AbstractC165647oU.A0P(AbstractC165637oT.A0S(null, num, C28u.CENTER), num, 0, Double.doubleToRawLongBits(90.0d));
                EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                c1gbA2N = new C53312Zh(fbUserSession2, c29xA0P, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme2, interfaceC78183kBA0Q, null, null, null);
            } else if (((C22937Au9) C272118f.A01(82551)).A02()) {
                E6N e6n = this.A01;
                if (e6n instanceof EmojiGradientModel) {
                    if (str2 == null) {
                        str2 = ((EmojiGradientModel) e6n).emoji;
                    }
                    ImmutableList immutableList2 = this.A07;
                    if (!C27816D5r.A01(immutableList2)) {
                        immutableList2 = ((EmojiGradientModel) e6n).integerGradientColors;
                    }
                    c1gbA2N = A05(immutableList2, str2);
                } else {
                    C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, 0);
                    c49312FhA0V.A2R(C01892.groups_communitymessaginggroupthreadimage_circle);
                    c49312FhA0V.A0G();
                    c49312FhA0V.A0p(90.0f);
                    c49312FhA0V.A0a(90.0f);
                    c1gbA2N = c49312FhA0V.A2N();
                    C24750yX.A0F(c1gbA2N);
                }
            }
            c2h4A0V2.A00(c1gbA2N);
            if (this.A08 == null || this.A07.isEmpty()) {
                int i3 = c53222Yx.A01() ? 2132019866 : 2132019852;
                AbstractC165627oS.A1I(new C25040BpV(AbstractC165607oQ.A0b(C22404Al4.A0B(this, 21)), C61692qy.A01(null, num, C28u.CENTER, 1), EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V2, i3), null, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
                C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD, num2, 0);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s63 = c2h4A0V3.A00;
                C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s63);
                c24072BZtA05.A2S(migColorScheme);
                c24072BZtA05.A01.A0M = this.A09;
                C24072BZt.A08(c24072BZtA05, C22404Al4.A0B(this, 22));
                C24072BZt.A07(c24072BZtA05, c2h4A0V3, 2132029097);
                C25503Bxf c25503Bxf = c24072BZtA05.A01;
                c25503Bxf.A0U = true;
                c25503Bxf.A05 = 30;
                c2h4A0V3.A00(c24072BZtA05.A2N());
                if (this.A0F) {
                    C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
                    c2heA0n.A2v(false);
                    if (this.A03 == CJW.A02) {
                        str = C18P.A0Y().A0a.displayName;
                        if (str == null || str.length() == 0) {
                            i = 2132029058;
                            strA08 = AbstractC480029j.A08(c2h4A0V3, i);
                        } else {
                            i2 = 2132029059;
                            strA08 = AbstractC480029j.A09(c2h4A0V3, str, i2);
                        }
                    } else {
                        boolean z = this.A0B;
                        if (z) {
                            if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787754839L)) {
                                str = C18P.A0Y().A0a.displayName;
                                if (str == null || str.length() == 0) {
                                    i = 2132029060;
                                } else {
                                    i2 = 2132029061;
                                    strA08 = AbstractC480029j.A09(c2h4A0V3, str, i2);
                                }
                            } else {
                                i = 2132029105;
                                if (z) {
                                    i = 2132029098;
                                }
                            }
                            strA08 = AbstractC480029j.A08(c2h4A0V3, i);
                        }
                    }
                    c2heA0n.A2q(strA08);
                    c2heA0n.A2W();
                    c2heA0n.A2U();
                    AbstractC93744aC.A1H(c2h4A0V3, c2heA0n);
                }
                if (this.A0G) {
                    String strA083 = AbstractC480029j.A08(c2h4A0V3, 2132030513);
                    String strA084 = AbstractC480029j.A08(c2h4A0V3, 2132030512);
                    C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22404Al4.A0B(this, 23));
                    boolean z2 = this.A0D;
                    C24750yX.A0G(fbUserSession2, 1);
                    C24627Biq c24627Biq = new C24627Biq();
                    c24627Biq.A00 = fbUserSession2;
                    c24627Biq.A04 = strA083;
                    c24627Biq.A03 = strA084;
                    c24627Biq.A01 = c49332FjA0b;
                    c24627Biq.A05 = z2;
                    c24627Biq.A02 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V3.A00(c24627Biq);
                }
                if (this.A0H) {
                    String strA085 = AbstractC480029j.A08(c2h4A0V3, 2132030515);
                    String strA086 = AbstractC480029j.A08(c2h4A0V3, 2132030514);
                    C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(C22404Al4.A0B(this, 24));
                    boolean z3 = this.A0E;
                    C24750yX.A0G(fbUserSession2, 1);
                    C24627Biq c24627Biq2 = new C24627Biq();
                    c24627Biq2.A00 = fbUserSession2;
                    c24627Biq2.A04 = strA085;
                    c24627Biq2.A03 = strA086;
                    c24627Biq2.A01 = c49332FjA0b2;
                    c24627Biq2.A05 = z3;
                    c24627Biq2.A02 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V3.A00(c24627Biq2);
                }
                if (!this.A0B) {
                    String strA087 = AbstractC480029j.A08(c2h4A0V3, 2132029100);
                    String strA088 = AbstractC480029j.A08(c2h4A0V3, 2132029104);
                    C49332Fj c49332FjA0b3 = AbstractC165607oQ.A0b(C22404Al4.A0B(this, 25));
                    boolean z4 = this.A0C;
                    C24750yX.A0G(fbUserSession2, 1);
                    C24627Biq c24627Biq3 = new C24627Biq();
                    c24627Biq3.A00 = fbUserSession2;
                    c24627Biq3.A04 = strA087;
                    c24627Biq3.A03 = strA088;
                    c24627Biq3.A01 = c49332FjA0b3;
                    c24627Biq3.A05 = z4;
                    c24627Biq3.A02 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V3.A00(c24627Biq3);
                }
                AbstractC22354AkF.A1J(c41681s62, c2h4A0V3, c2h4A0V, c29xA0c);
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
            }
        }
    }
}
