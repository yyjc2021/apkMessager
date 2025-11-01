package p000X;

import android.content.res.Resources;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bm2 */
/* loaded from: classes6.dex */
public final class C24825Bm2 extends C1H4 {
    public float A00;
    public int A01;
    public InputFilter A02;
    public TextWatcher A03;
    public FbUserSession A04;
    public C57162hE A05;
    public MigColorScheme A06;
    public NotePrompt A07;
    public C81433qH A08;
    public DUN A09;
    public HU6 A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        NotePrompt notePrompt = this.A07;
        boolean zA1O = AnonymousClass001.A1O(notePrompt.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29558Dub.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, new AXI(zA1O, 1));
        int iA00 = AbstractC22359AkK.A00(c479229a, new C22464Am4(c2jgA00, 16), new Object[]{c2jgA00.A00()});
        C2JI.A00(c479229a, new C22688Apo(3, c2jgA002, this), new Object[]{this.A0A});
        FbUserSession fbUserSession = this.A04;
        String strA08 = AbstractC480029j.A08(c479229a, 2132029244);
        MigColorScheme migColorScheme = this.A06;
        if (AbstractC26561Cfk.A00(AbstractC22352AkD.A0q(c2jgA00)) <= this.A01) {
            z = AbstractC93744aC.A0r(AbstractC22352AkD.A0q(c2jgA00)).length() > 0;
        }
        DUN dun = this.A09;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC165617oR.A1U(migColorScheme, 3, dun);
        C24747Bkm c24747Bkm = new C24747Bkm();
        c24747Bkm.A00 = fbUserSession;
        c24747Bkm.A03 = strA08;
        c24747Bkm.A01 = migColorScheme;
        c24747Bkm.A05 = false;
        c24747Bkm.A06 = false;
        c24747Bkm.A07 = true;
        c24747Bkm.A04 = z;
        c24747Bkm.A02 = dun;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z2 = this.A0B;
        C25160BrR c25160BrR = new C25160BrR(fbUserSession, migColorScheme, notePrompt, z2);
        C57162hE c57162hE = this.A05;
        String str = (String) c2jgA00.A00();
        String strA082 = AbstractC480029j.A08(c479229a, 2132029243);
        float f = this.A00;
        boolean z3 = !AbstractC165627oS.A1Y(c2jgA002);
        InputFilter inputFilter = this.A02;
        TextWatcher textWatcher = this.A03;
        C29976E3r c29976E3rA01 = C29976E3r.A01(this, 4);
        C29978E3t c29978E3tA00 = C29978E3t.A00(c2jgA00, this, 45);
        C29552DuV c29552DuV = C29552DuV.A00;
        C29553DuW c29553DuW = C29553DuW.A00;
        C18Q.A0W(fbUserSession, migColorScheme, c57162hE);
        C24750yX.A0G(dun, 11);
        AbstractC165617oR.A1X(inputFilter, 14, textWatcher);
        C25143BrA c25143BrA = new C25143BrA();
        c25143BrA.A03 = fbUserSession;
        c25143BrA.A06 = migColorScheme;
        c25143BrA.A05 = c57162hE;
        c25143BrA.A0B = str;
        c25143BrA.A0A = strA082;
        c25143BrA.A07 = null;
        c25143BrA.A00 = f;
        c25143BrA.A04 = null;
        c25143BrA.A08 = null;
        c25143BrA.A09 = dun;
        c25143BrA.A0H = true;
        c25143BrA.A0G = z3;
        c25143BrA.A01 = inputFilter;
        c25143BrA.A02 = textWatcher;
        c25143BrA.A0E = c29976E3rA01;
        c25143BrA.A0F = c29978E3tA00;
        c25143BrA.A0D = c29552DuV;
        c25143BrA.A0C = c29553DuW;
        c25143BrA.A0I = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C81433qH c81433qH = this.A08;
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24750yX.A0G(c57162hE, 3);
        AbstractC22360AkL.A1P(c81433qH, dun);
        C24706Bk7 c24706Bk7 = new C24706Bk7();
        c24706Bk7.A00 = fbUserSession;
        c24706Bk7.A02 = migColorScheme;
        c24706Bk7.A01 = c57162hE;
        c24706Bk7.A03 = notePrompt;
        c24706Bk7.A06 = z2;
        c24706Bk7.A04 = c81433qH;
        c24706Bk7.A05 = dun;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, C0RG.A00, migColorScheme.BHB(), iA04);
        Integer num = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22362AkN.A0b(AbstractC165637oT.A0R(c29xA0Q, num, iA04, true), EnumC49692Gu.A04, C0RG.A0j, 0), C0RG.A0C, iA04, false);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c24747Bkm, c41681s62);
        C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A0O.A00;
        C2H4 c2h4A0O2 = AbstractC22360AkL.A0O(c25160BrR, c41681s63);
        c2h4A0O2.A00(c25143BrA);
        if (AbstractC165627oS.A1Y(c2jgA002)) {
            String str2 = C18P.A0Y().A0a.firstName;
            MigColorScheme migColorScheme2 = this.A06;
            C29T c29t = C29T.A03;
            C29V c29v = C29V.A09;
            c2h4A0O2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22363AkO.A0K(null, EnumC45451zD.A05, 0), C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        } else if (AbstractC26558Cfh.A00(fbUserSession, iA00)) {
            int i = this.A01;
            C24440Bfp c24440Bfp = new C24440Bfp();
            c24440Bfp.A02 = fbUserSession;
            c24440Bfp.A03 = migColorScheme;
            c24440Bfp.A01 = iA00;
            c24440Bfp.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0O2.A00(c24440Bfp);
        }
        AbstractC165627oS.A1I(C2H5.A0C(c41681s63, c2h4A0O2, c29xA002), c41681s62, c2h4A0O, c2h4A0V, c29xA00);
        if (zA1O && AbstractC165627oS.A1Y(c2jgA002)) {
            c2h4A0V.A00(c24706Bk7);
        } else {
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
            String strA09 = AbstractC480029j.A09(c2h4A0V, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132029242);
            MigColorScheme migColorScheme3 = this.A06;
            C29T c29t2 = C29T.A04;
            C29V c29v2 = C29V.A0B;
            c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22363AkO.A0N(null, EnumC45451zD.A06, 0, AbstractC22359AkK.A07()), C29W.A02, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme3, null, strA09, null, AbstractC480029j.A09(c2h4A0V, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132029242), 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, true));
        }
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA0R);
    }
}
