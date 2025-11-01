package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Blx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24820Blx extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public CZ4 A03;
    public CZ4 A04;
    public CZ5 A05;
    public C28551Dcf A06;
    public String A07;
    public String A08;
    public Function0 A09;
    public C4D0 A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C28551Dcf c28551Dcf;
        CZ5 cz5;
        C1GB c22828AsM;
        D8T d8t = (D8T) C2J4.A00(c479229a, C29684Dwd.A01(this, 26), AbstractC22352AkD.A1b(c479229a));
        D5T d5t = (D5T) AbstractC51082Nu.A00(c479229a, d8t.A04);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29684Dwd.A01(this, 25));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29189Doa.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29188DoZ.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29186DoX.A00);
        C2JG c2jgA005 = C2JB.A00(c479229a, C29684Dwd.A01(this, 24));
        JLH jlh = (JLH) C2J4.A00(c479229a, C29187DoY.A00, new Object[0]);
        C2JI.A00(c479229a, new C22534AnD(5, c2jgA004, c2jgA005, d8t, this, c2jgA002), new Object[]{this.A07});
        C2JI.A00(c479229a, C29692Dwl.A00(this, c2jgA00, 28), new Object[]{this.A05});
        C2JI.A00(c479229a, C29692Dwl.A00(c2jgA003, jlh, 29), new Object[]{c2jgA003.A00()});
        C28u c28u = C28u.CENTER;
        String str = this.A08;
        EnumC49622Gn enumC49622Gn = str.length() == 0 ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_END;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0N = AbstractC22362AkN.A0N(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), 16.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0B) {
            c22828AsM = new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A09, this.A02, null, AbstractC480029j.A08(c2h4A0V, 2132034749), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        } else if (str.length() > 0) {
            MigColorScheme migColorScheme = this.A02;
            C24750yX.A0G(migColorScheme, 2);
            C24163BbM c24163BbM = new C24163BbM();
            c24163BbM.A01 = str;
            c24163BbM.A00 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22828AsM = c24163BbM;
        } else {
            C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
            Integer num2 = C0RG.A01;
            C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
            C2IH c2ih = C2IH.A0B;
            C29X c29xA0I = AbstractC22362AkN.A0I(C61682qx.A00(c29xA002, C0RG.A15, 0, C2H6.A03(Float.floatToRawIntBits(c2ih.textSizeSp) | 9221683186994511872L, 5)), 28.0d, 0);
            long jA04 = AbstractC22363AkO.A04(c2ih.textSizeSp);
            C22602AoL c22602AoLA01 = C22602AoL.A01(c2jgA004, 17);
            long jA042 = AbstractC165617oR.A04();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            CZ4 cz4 = this.A04;
            if (cz4 != null) {
                FbUserSession fbUserSession = this.A00;
                ThreadKey threadKey = this.A01;
                C29670DwP c29670DwP = C29670DwP.A00;
                C18O.A1M(fbUserSession, 1, num2);
                C24750yX.A0G(c29670DwP, 5);
                C24570Bhv c24570Bhv = new C24570Bhv();
                c24570Bhv.A00 = fbUserSession;
                c24570Bhv.A01 = threadKey;
                c24570Bhv.A02 = cz4;
                c24570Bhv.A03 = num2;
                c24570Bhv.A04 = c29670DwP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c24570Bhv);
            }
            CZ4 cz42 = this.A03;
            if (cz42 != null) {
                FbUserSession fbUserSession2 = this.A00;
                ThreadKey threadKey2 = this.A01;
                C29670DwP c29670DwP2 = C29670DwP.A00;
                C18O.A1M(fbUserSession2, 1, num);
                C24750yX.A0G(c29670DwP2, 5);
                C24570Bhv c24570Bhv2 = new C24570Bhv();
                c24570Bhv2.A00 = fbUserSession2;
                c24570Bhv2.A01 = threadKey2;
                c24570Bhv2.A02 = cz42;
                c24570Bhv2.A03 = num;
                c24570Bhv2.A04 = c29670DwP2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c24570Bhv2);
            }
            if (AbstractC165627oS.A1Y(c2jgA00) && (cz5 = this.A05) != null) {
                ThreadKey threadKey3 = this.A01;
                FbUserSession fbUserSession3 = this.A00;
                C24750yX.A0G(fbUserSession3, 3);
                C24314Bdn c24314Bdn = new C24314Bdn();
                c24314Bdn.A01 = threadKey3;
                c24314Bdn.A02 = cz5;
                c24314Bdn.A00 = fbUserSession3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c24314Bdn);
            }
            String str2 = d5t.A00;
            if (str2 == null) {
                str2 = "";
            }
            int iB7S = this.A02.B7S();
            C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
            JLH jlh2 = null;
            if (AbstractC165627oS.A1Y(c2jgA004)) {
                jlh2 = jlh;
            }
            L8D l8d = new L8D(38, c2jgA002, d5t, this);
            C29W c29w = C29W.A08;
            C25183Bro c25183Bro = new C25183Bro();
            c25183Bro.A05 = str2;
            c25183Bro.A00 = iB7S;
            c25183Bro.A02 = c29xA003;
            c25183Bro.A04 = jlh2;
            c25183Bro.A03 = c29w;
            c25183Bro.A01 = 45L;
            c25183Bro.A07 = true;
            c25183Bro.A06 = l8d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c25183Bro);
            if (AbstractC165627oS.A1Y(c2jgA002) && (c28551Dcf = this.A06) != null) {
                C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0N(null, AbstractC22353AkE.A0n(0, AbstractC165627oS.A0E()), num, c28u, 1), num, C29967E3i.A00(this, 36));
                if (AbstractC165627oS.A1Y(c2jgA004)) {
                    c2jgA003.A05(Dy8.A00);
                }
                List list = c28551Dcf.A02;
                if (list == null || list.isEmpty()) {
                    String str3 = c28551Dcf.A00;
                    boolean z = c28551Dcf.A04;
                    Function2 function2 = c28551Dcf.A03;
                    IMM imm = new IMM();
                    imm.A01 = str3;
                    imm.A03 = z;
                    imm.A00 = c29xA0Y;
                    imm.A02 = function2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V2.A00(imm);
                } else {
                    List list2 = c28551Dcf.A01;
                    FbUserSession fbUserSession4 = this.A00;
                    C24750yX.A0G(fbUserSession4, 0);
                    IMW imw = new IMW();
                    imw.A03 = list;
                    imw.A00 = c29xA0Y;
                    imw.A02 = list2;
                    imw.A01 = fbUserSession4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V2.A00(imw);
                }
            }
            c22828AsM = new C22828AsM(C2H5.A03(c41681s62, c2h4A0V2), c29xA0I, null, jlh, c22602AoLA01, null, jA04, jA042, false, false, true, false, true, true);
        }
        return AbstractC22354AkF.A0Z(c22828AsM, c41681s6, c2h4A0V, c29xA0N, enumC49622Gn);
    }
}
