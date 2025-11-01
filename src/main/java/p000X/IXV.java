package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXV extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    public IXV() {
        super("SurveyBodySection");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C1GB c1gbA0X;
        C1GB c1gbA0X2;
        boolean z;
        C26u c26uA01;
        C1GB c1gbA2N;
        if (c89744Gn.A01 != 239257522) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C40165J3e c40165J3e = (C40165J3e) ((C2QO) obj).A01;
        IXV ixv = (IXV) c4aq;
        FbUserSession fbUserSession = ixv.A01;
        C89744Gn c89744Gn2 = ixv.A02;
        int i = ixv.A00;
        C35261ff c35261ff = (C35261ff) C272118f.A01(16661);
        C2Q5 c2q5 = new C2Q5();
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        boolean z2 = c40165J3e.A01;
        AbstractC40188J4c abstractC40188J4c = c40165J3e.A00;
        if (z2) {
            switch (abstractC40188J4c.A01.ordinal()) {
                case 3:
                    c1gbA0X2 = null;
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 10:
                case 13:
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A14(EnumC41571rt.A0I.attr);
                    C38370IIt c38370IItA05 = IVO.A05(c41681s6, i);
                    c38370IItA05.A01.A06 = (AbstractC39072Ifi) abstractC40188J4c;
                    BitSet bitSet = c38370IItA05.A02;
                    bitSet.set(0);
                    AbstractC88894Cm.A01(bitSet, c38370IItA05.A03);
                    c38370IItA05.A0D();
                    c1gbA2N = c38370IItA05.A01;
                    c1gbA0X2 = AbstractC165607oQ.A0X(c26uA01, c1gbA2N);
                    break;
                case 8:
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A14(EnumC41571rt.A0I.attr);
                    C38370IIt c38370IItA052 = IVO.A05(c41681s6, 0);
                    c38370IItA052.A01.A06 = (AbstractC39072Ifi) abstractC40188J4c;
                    BitSet bitSet2 = c38370IItA052.A02;
                    bitSet2.set(0);
                    AbstractC88894Cm.A01(bitSet2, c38370IItA052.A03);
                    c38370IItA052.A0D();
                    c26uA01.A2P(c38370IItA052.A01);
                    C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA05.A2R(C01903.remix_response_divider);
                    c49312FhA05.A2T(ImageView.ScaleType.CENTER);
                    c49312FhA05.A0K();
                    c49312FhA05.A19(2);
                    c1gbA2N = c49312FhA05.A2N();
                    c1gbA0X2 = AbstractC165607oQ.A0X(c26uA01, c1gbA2N);
                    break;
                case 9:
                case 11:
                case 12:
                default:
                    c35261ff.A00("remix_invalid_survey_content");
                    C2IM c2imA05 = C2IK.A05(c41681s6, 0);
                    c2imA05.A34("Unknown Question Type");
                    c1gbA0X2 = c2imA05.A2N();
                    break;
            }
        } else {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            if (!abstractC40188J4c.A02.isEmpty()) {
                C38657ITy c38657ITy = new C38657ITy();
                C38369IIs c38369IIs = new C38369IIs(c38657ITy, c41681s6, 0, 0);
                String[] strArr = {"content"};
                c38369IIs.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                c38369IIs.A02 = bitSetA1D;
                c38369IIs.A01 = c38657ITy;
                c38369IIs.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38657ITy.A00 = abstractC40188J4c;
                AbstractC93744aC.A1G(c38369IIs, bitSetA1D, strArr, 0, 1);
                c26uA013.A2P(c38369IIs.A01);
            }
            switch (abstractC40188J4c.A01.ordinal()) {
                case 3:
                    IUS ius = new IUS();
                    C38366IIp c38366IIp = new C38366IIp(ius, c41681s6, 0, i);
                    String[] strArr2 = {"fbUserSession", "message"};
                    c38366IIp.A03 = strArr2;
                    BitSet bitSetA1D2 = AbstractC93734aB.A1D(2);
                    c38366IIp.A02 = bitSetA1D2;
                    c38366IIp.A01 = ius;
                    c38366IIp.A00 = c41681s6;
                    bitSetA1D2.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ius.A06 = fbUserSession;
                    bitSetA1D2.set(0);
                    ius.A07 = (C39067Ifd) abstractC40188J4c;
                    AbstractC93744aC.A1G(c38366IIp, bitSetA1D2, strArr2, 1, 2);
                    c1gbA0X = c38366IIp.A01;
                    break;
                case 4:
                    ITH ith = new ITH();
                    C38371IIu c38371IIu = new C38371IIu(ith, c41681s6, 0, 0);
                    String[] strArr3 = {"question", "questionAnsweredHandler"};
                    c38371IIu.A03 = strArr3;
                    BitSet bitSetA1D3 = AbstractC93734aB.A1D(2);
                    c38371IIu.A02 = bitSetA1D3;
                    c38371IIu.A01 = ith;
                    c38371IIu.A00 = c41681s6;
                    bitSetA1D3.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ith.A02 = (C39070Ifg) abstractC40188J4c;
                    bitSetA1D3.set(0);
                    ith.A00 = i;
                    ith.A01 = c89744Gn2;
                    AbstractC93744aC.A1G(c38371IIu, bitSetA1D3, strArr3, 1, 2);
                    c1gbA0X = c38371IIu.A01;
                    break;
                case 5:
                    ITK itk = new ITK();
                    C38359IIi c38359IIi = new C38359IIi(itk, c41681s6, 0, 0);
                    String[] strArr4 = {"fbUserSession", "question", "questionAnsweredHandler"};
                    c38359IIi.A03 = strArr4;
                    BitSet bitSetA1D4 = AbstractC93734aB.A1D(3);
                    c38359IIi.A02 = bitSetA1D4;
                    c38359IIi.A01 = itk;
                    c38359IIi.A00 = c41681s6;
                    bitSetA1D4.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    itk.A01 = fbUserSession;
                    bitSetA1D4.set(0);
                    itk.A03 = (C39068Ife) abstractC40188J4c;
                    bitSetA1D4.set(1);
                    itk.A02 = c89744Gn2;
                    bitSetA1D4.set(2);
                    itk.A00 = i;
                    AbstractC88894Cm.A05(bitSetA1D4, strArr4, 3);
                    c38359IIi.A0D();
                    c1gbA0X = c38359IIi.A01;
                    break;
                case 6:
                    ITF itf = new ITF();
                    C38360IIj c38360IIj = new C38360IIj(itf, c41681s6, 0, 0);
                    String[] strArr5 = {"fbUserSession", "question", "questionAnsweredHandler"};
                    c38360IIj.A03 = strArr5;
                    BitSet bitSetA1D5 = AbstractC93734aB.A1D(3);
                    c38360IIj.A02 = bitSetA1D5;
                    c38360IIj.A01 = itf;
                    c38360IIj.A00 = c41681s6;
                    bitSetA1D5.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    itf.A00 = fbUserSession;
                    bitSetA1D5.set(0);
                    itf.A02 = (C39070Ifg) abstractC40188J4c;
                    bitSetA1D5.set(1);
                    itf.A01 = c89744Gn2;
                    AbstractC93744aC.A1G(c38360IIj, bitSetA1D5, strArr5, 2, 3);
                    c1gbA0X = c38360IIj.A01;
                    break;
                case 7:
                    C38630ISw c38630ISw = new C38630ISw();
                    C38375IIy c38375IIy = new C38375IIy(c38630ISw, c41681s6, 0, i);
                    String[] strArr6 = {"openEndedQuestion", "questionAnsweredHandler"};
                    c38375IIy.A03 = strArr6;
                    BitSet bitSetA1D6 = AbstractC93734aB.A1D(2);
                    c38375IIy.A02 = bitSetA1D6;
                    c38375IIy.A01 = c38630ISw;
                    c38375IIy.A00 = c41681s6;
                    bitSetA1D6.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38630ISw.A02 = (C39069Iff) abstractC40188J4c;
                    bitSetA1D6.set(0);
                    c38630ISw.A01 = c89744Gn2;
                    AbstractC93744aC.A1G(c38375IIy, bitSetA1D6, strArr6, 1, 2);
                    c1gbA0X = c38375IIy.A01;
                    break;
                case 8:
                    C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                    ISN isn = new ISN();
                    C38372IIv c38372IIv = new C38372IIv(isn, c41681s6, 0, 0);
                    String[] strArr7 = {"fbUserSession", "question", "questionAnsweredHandler"};
                    c38372IIv.A03 = strArr7;
                    BitSet bitSetA1D7 = AbstractC93734aB.A1D(3);
                    c38372IIv.A02 = bitSetA1D7;
                    c38372IIv.A01 = isn;
                    c38372IIv.A00 = c41681s6;
                    bitSetA1D7.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    isn.A00 = fbUserSession;
                    bitSetA1D7.set(0);
                    isn.A02 = (C39071Ifh) abstractC40188J4c;
                    bitSetA1D7.set(1);
                    isn.A01 = c89744Gn2;
                    AbstractC93744aC.A1G(c38372IIv, bitSetA1D7, strArr7, 2, 3);
                    c1gbA0X = AbstractC165607oQ.A0X(c26uA014, c38372IIv.A01);
                    break;
                case 9:
                case 11:
                case 12:
                default:
                    c35261ff.A00("remix_invalid_survey_content");
                    C2IM c2imA052 = C2IK.A05(c41681s6, 0);
                    c2imA052.A34("Unknown Question Type");
                    c1gbA0X = c2imA052.A2N();
                    break;
                case 10:
                    ITD itd = new ITD();
                    C38365IIo c38365IIo = new C38365IIo(itd, c41681s6, 0, 0);
                    String[] strArr8 = {"question", "questionAnsweredHandler"};
                    c38365IIo.A03 = strArr8;
                    BitSet bitSetA1D8 = AbstractC93734aB.A1D(2);
                    c38365IIo.A02 = bitSetA1D8;
                    c38365IIo.A01 = itd;
                    c38365IIo.A00 = c41681s6;
                    bitSetA1D8.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    itd.A01 = (C39070Ifg) abstractC40188J4c;
                    bitSetA1D8.set(0);
                    itd.A00 = c89744Gn2;
                    AbstractC93744aC.A1G(c38365IIo, bitSetA1D8, strArr8, 1, 2);
                    c1gbA0X = c38365IIo.A01;
                    break;
                case 13:
                    ITG itg = new ITG();
                    C38362IIl c38362IIl = new C38362IIl(itg, c41681s6, 0, 0);
                    String[] strArr9 = {"fbUserSession", "question", "questionAnsweredHandler"};
                    c38362IIl.A03 = strArr9;
                    BitSet bitSetA1D9 = AbstractC93734aB.A1D(3);
                    c38362IIl.A02 = bitSetA1D9;
                    c38362IIl.A01 = itg;
                    c38362IIl.A00 = c41681s6;
                    bitSetA1D9.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    itg.A00 = fbUserSession;
                    bitSetA1D9.set(0);
                    itg.A02 = (C39070Ifg) abstractC40188J4c;
                    bitSetA1D9.set(1);
                    itg.A01 = c89744Gn2;
                    AbstractC93744aC.A1G(c38362IIl, bitSetA1D9, strArr9, 2, 3);
                    c1gbA0X = c38362IIl.A01;
                    break;
            }
            c1gbA0X2 = AbstractC165607oQ.A0X(c26uA013, c1gbA0X);
        }
        c26uA012.A2P(c1gbA0X2);
        c2q5.A03(c26uA012);
        if (z2) {
            z = abstractC40188J4c.A01.equals(EnumC40023Iyn.RATINGMATRIX);
        }
        c2q5.A02(z);
        return new C2Q6(c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List<AbstractC40188J4c> list = this.A03;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (AbstractC40188J4c abstractC40188J4c : list) {
            C40165J3e c40165J3e = new C40165J3e();
            c40165J3e.A01 = true;
            c40165J3e.A00 = abstractC40188J4c;
            arrayListA0t.add(c40165J3e);
            C40165J3e c40165J3e2 = new C40165J3e();
            c40165J3e2.A01 = false;
            c40165J3e2.A00 = abstractC40188J4c;
            arrayListA0t.add(c40165J3e2);
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, arrayListA0t);
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, IXV.class, "SurveyBodySection"));
        c45131yYA0W.A00(c2q1A0U);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXV ixv = (IXV) abstractC874845h;
                List list = this.A03;
                List list2 = ixv.A03;
                if (list != null) {
                    if (list.equals(list2)) {
                    }
                } else if (list2 != null) {
                    return false;
                }
                if (this.A00 == ixv.A00) {
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = ixv.A01;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C89744Gn c89744Gn = this.A02;
                    C89744Gn c89744Gn2 = ixv.A02;
                    if (c89744Gn != null) {
                        if (!c89744Gn.isEquivalentTo(c89744Gn2)) {
                            return false;
                        }
                    } else if (c89744Gn2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
