package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bmc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24861Bmc extends C1H4 {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public ColorStateList A04;
    public ColorStateList A05;
    public View A06;
    public Fragment A07;
    public FbUserSession A08;
    public ThreadKey A09;
    public C146426sY A0A;
    public InterfaceC22548AnS A0B;
    public C4H5 A0C;
    public InterfaceC30135E9v A0D;
    public InterfaceC163967lM A0E;
    public InterfaceC30112E8y A0F;
    public InterfaceC30112E8y A0G;
    public Boolean A0H;
    public List A0I;
    public List A0J;
    public List A0K;
    public Function1 A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    /* JADX WARN: Removed duplicated region for block: B:64:0x01ff  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        CQ3 cq3;
        Iterator it;
        C1GB c1gbA0Z;
        int i;
        C2J4.A00(c479229a, C29589Dv6.A00, AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C2J4.A00(c479229a, C29592Dv9.A00, new Object[0]);
        C27857DAn c27857DAn = (C27857DAn) C2J4.A00(c479229a, C29675DwU.A00(this, 48), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29591Dv8.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29590Dv7.A00);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C36627Hac(4, c27857DAn, this));
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C29675DwU.A00(c27857DAn, 47));
        Function2 function2A022 = AbstractC76923hg.A02(c479229a, new E49(20, objA00, c27857DAn, this, c479229a));
        C2JI.A00(c479229a, new C187348rc(10, c2jgA00, c2jgA002, c27857DAn), new Object[]{c27857DAn});
        int iA00 = AbstractC22359AkK.A00(c479229a, new C187438rn(9, c479229a, this), new Object[0]);
        C29Y c29y = C29X.A02;
        C22611AoV c22611AoV = new C22611AoV(c27857DAn, 48);
        Integer num = C0RG.A00;
        String str = null;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c22611AoV);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(c29xA0Y, num2, 1.0f, 1), num, 0, AbstractC165617oR.A07(AbstractC1732086v.A01(AbstractC480329m.A00(c479229a))));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean zA1X = C18N.A1X(C1CO.A0A(this.A08), 36317483246301775L);
        List list = this.A0I;
        CQ5 cq5 = (CQ5) c2jgA00.A00();
        CQ4 cq4 = (CQ4) c2jgA002.A00();
        List list2 = this.A0K;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (this.A0S) {
            arrayListA0t.add(this.A0N ? CGR.A00 : CGS.A00);
        }
        if (c27857DAn.A0G.length() == 0 && list != null && !list.isEmpty()) {
            arrayListA0t.add(this.A0Q ? CGV.A00 : CGU.A00);
            boolean z2 = this.A0O;
            if (z2) {
                arrayListA0t.add(CGL.A00);
            }
            if (this.A0P && !this.A0R && !z2) {
                arrayListA0t.add(CGT.A00);
            }
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                arrayListA0t.add(new CGK((Sticker) obj, COR.A0B, i2));
                i2 = i3;
            }
            C271818c c271818cA00 = C271818c.A00(68452);
            List list3 = this.A0J;
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z3 = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s62);
            it = arrayListA0t.iterator();
            while (it.hasNext()) {
            }
            return AbstractC22355AkG.A0I(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A00(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), iA00, z3), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, list3, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA00);
        }
        if (cq4 instanceof CGX) {
            arrayListA0t.add(CGO.A00);
            arrayListA0t.add(CGN.A00);
        } else if (cq4 instanceof CGW) {
            List list4 = ((CGW) cq4).A00;
            if (!list4.isEmpty()) {
                arrayListA0t.add(CGO.A00);
                int i4 = 0;
                for (Object obj2 : list4) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        break;
                    }
                    arrayListA0t.add(new CGK((Sticker) obj2, COR.A0A, i4));
                    i4 = i5;
                }
            }
        }
        arrayListA0t.add(CGU.A00);
        if (cq5 instanceof CGZ) {
            List list5 = ((CGZ) cq5).A00;
            if (!list5.isEmpty()) {
                int i6 = 0;
                for (Object obj3 : list5) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    arrayListA0t.add(new CGK((Sticker) obj3, COR.A0A, i6));
                    i6 = i7;
                }
            }
            cq3 = CGP.A00;
            arrayListA0t.add(cq3);
        } else {
            if (cq5 instanceof C25832CGa) {
                cq3 = CGQ.A00;
            } else if (cq5 instanceof CGY) {
                boolean z4 = this.A0O;
                if (z4) {
                    arrayListA0t.add(CGL.A00);
                }
                if (this.A0P && c27857DAn.A0G.length() == 0 && !(this.A0R && z4)) {
                    arrayListA0t.add(CGT.A00);
                    z = true;
                } else {
                    z = false;
                }
                List list6 = ((CGY) cq5).A00;
                if (!list6.isEmpty() || z) {
                    int i8 = 0;
                    for (Object obj4 : list6) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        arrayListA0t.add(new CGK((Sticker) obj4, COR.A0A, i8));
                        i8 = i9;
                    }
                } else {
                    cq3 = CGM.A00;
                }
            }
            arrayListA0t.add(cq3);
        }
        C271818c c271818cA002 = C271818c.A00(68452);
        List list32 = this.A0J;
        long jA042 = AbstractC165617oR.A04();
        C4FK c4fk2 = C120885mr.A0S;
        C41681s6 c41681s622 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass0502 = c41681s622.A03.A01;
        C77983jn c77983jn2 = anonymousClass0502.A02;
        boolean z32 = anonymousClass0502.A0Y;
        C120895ms c120895ms2 = new C120895ms(c41681s622);
        it = arrayListA0t.iterator();
        while (it.hasNext()) {
            CQ3 cq32 = (CQ3) it.next();
            if (cq32 instanceof CGK) {
                CGK cgk = (CGK) cq32;
                Integer numA0Y = C18O.A0Y(cgk);
                Sticker sticker = cgk.A01;
                C120895ms.A05(c120895ms2, numA0Y, new C29728DxL(5, this, c27857DAn, cq32, zA1X), new Object[]{sticker.A0D, sticker.A01, sticker.A08}, false);
            } else {
                if (C24750yX.areEqual(cq32, CGP.A00)) {
                    C29X c29xA002 = C61672qw.A00(null, num2, 1.0f, 1);
                    C41681s6 c41681s63 = c120895ms2.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                    C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V2.A00, 0);
                    c1071951tA05.A0v(25.0f);
                    c1071951tA05.A0p(25.0f);
                    c1071951tA05.A0a(25.0f);
                    c1071951tA05.A2O();
                    c1071951tA05.A0D();
                    c1gbA0Z = AbstractC165607oQ.A0Z(c1071951tA05.A01, c41681s63, c2h4A0V2, c29xA002);
                } else if (C24750yX.areEqual(cq32, CGM.A00)) {
                    InterfaceC22548AnS interfaceC22548AnS = this.A0B;
                    C29X c29xA0W = AbstractC22362AkN.A0W(C61672qw.A00(null, num2, 1.0f, 1), AbstractC165607oQ.A0r(0, C8t6.A02(C0RG.A0C)), 0, C8t6.A02(num));
                    C28u c28u = C28u.CENTER;
                    C41681s6 c41681s64 = c120895ms2.A00;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                    C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num2, 1.0f, 1), num, c28u, 1);
                    String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132022433);
                    int iCsH = interfaceC22548AnS.CsH(C0RG.A0e);
                    long jA06 = AbstractC165617oR.A06();
                    Typeface typeface = Typeface.DEFAULT;
                    C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V3.A00, strA08, 0, iCsH);
                    AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA06);
                    AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y, jA042);
                    AbstractC22363AkO.A1M(c2imA0Y, false);
                    AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y, jA042), true, false);
                    AbstractC165637oT.A14(null, c2h4A0V3, c29xA0N, c2imA0Y);
                    c1gbA0Z = C2H5.A0W(c41681s64, c2h4A0V3, c29xA0W);
                } else if (C24750yX.areEqual(cq32, CGQ.A00)) {
                    BZ3 bz3A05 = C25470Bx8.A05(c120895ms2.A00);
                    bz3A05.A01.A00 = this.A0B.CsH(C0RG.A0e);
                    bz3A05.A2P(2132022432);
                    C25470Bx8 c25470Bx8 = bz3A05.A01;
                    c25470Bx8.A04 = true;
                    c25470Bx8.A03 = new RunnableC28669Des(c27857DAn);
                    c1gbA0Z = bz3A05.A2N();
                    C24750yX.A0C(c1gbA0Z);
                } else if (C24750yX.areEqual(cq32, CGR.A00)) {
                    C29X c29xA003 = C61672qw.A00(null, num2, 1.0f, 1);
                    Integer num3 = C0RG.A0C;
                    C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(C61692qy.A01(AbstractC22362AkN.A0a(c29xA003, AbstractC22355AkG.A0e(num3, 1), num, 0), num, C28u.CENTER, 1), 0, C8t6.A02(num)), AbstractC22353AkE.A0l(0, C8t6.A02(C0RG.A0Y)), 0, C8t6.A02(num3));
                    C41681s6 c41681s65 = c120895ms2.A00;
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
                    InterfaceC22548AnS interfaceC22548AnS2 = this.A0B;
                    boolean z5 = this.A0M;
                    c1gbA0Z = AbstractC165617oR.A0J(new C25116Bqj(this.A04, this.A05, interfaceC22548AnS2, this.A0D, Boolean.valueOf(C18O.A1Y(this.A0H, true) && z5), str, function2A02, this.A01, 416, z5), c41681s65, c2h4A0V4, c29xA0K);
                } else if (C24750yX.areEqual(cq32, CGS.A00)) {
                    C120895ms.A05(c120895ms2, Integer.valueOf(cq32.hashCode()), new C22419AlJ(41, this, function2A02, function2A022, objA00, list2), new Object[]{Boolean.valueOf(this.A0M), list2}, true);
                } else {
                    if (C24750yX.areEqual(cq32, CGU.A00)) {
                        i = 2132022434;
                    } else if (C24750yX.areEqual(cq32, CGV.A00)) {
                        i = 2132022436;
                    } else if (C24750yX.areEqual(cq32, CGO.A00)) {
                        boolean z6 = cq4 instanceof CGX;
                        C29X c29xA004 = C61672qw.A00(null, num2, 1.0f, 1);
                        long jA062 = AbstractC165617oR.A06();
                        long jA0G = AbstractC165627oS.A0G();
                        long jA05 = AbstractC22356AkH.A05();
                        Integer num4 = C0RG.A1G;
                        C29X c29xA0K2 = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA004, AbstractC165607oQ.A0s(num4, 0, jA062), 0, jA05), AbstractC165607oQ.A0s(C0RG.A02, 0, jA062), 0, jA0G);
                        C41681s6 c41681s66 = c120895ms2.A00;
                        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
                        String strA082 = AbstractC480029j.A08(c2h4A0V5, 2132022430);
                        long jA0C = AbstractC165627oS.A0C();
                        int i10 = this.A02;
                        C29W c29w = C29W.A08;
                        Typeface typeface2 = Typeface.DEFAULT;
                        C41681s6 c41681s67 = c2h4A0V5.A00;
                        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s67, strA082, 0, i10);
                        AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y2, 1, jA0C);
                        AbstractC165647oU.A0r(typeface2, c2h4A0V5, c2imA0Y2, jA042);
                        AbstractC165637oT.A1G(c2imA0Y2, c29w, false);
                        c2imA0Y2.A2T();
                        c2imA0Y2.A33(null);
                        AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V5, c2imA0Y2, jA042), true, false);
                        AbstractC165627oS.A1K(c2h4A0V5, c2imA0Y2);
                        C29X c29xA01 = C61692qy.A01(null, num4, new C22611AoV(function0A00, 49), 2);
                        String strA083 = AbstractC480029j.A08(c2h4A0V5, 2132022431);
                        if (!z6) {
                            i10 = this.A03;
                        }
                        C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s67, strA083, 0, i10);
                        AbstractC165637oT.A1D(c2h4A0V5, c2imA0Y3, 1, jA0C);
                        AbstractC165647oU.A0r(typeface2, c2h4A0V5, c2imA0Y3, jA042);
                        AbstractC165637oT.A1G(c2imA0Y3, c29w, false);
                        c2imA0Y3.A2T();
                        c2imA0Y3.A33(null);
                        AbstractC165647oU.A17(c2imA0Y3, AbstractC165627oS.A07(c2h4A0V5, c2imA0Y3, jA042), true, false);
                        AbstractC165637oT.A14(null, c2h4A0V5, c29xA01, c2imA0Y3);
                        c1gbA0Z = C2H5.A0b(c41681s66, c2h4A0V5, c29xA0K2);
                    } else if (C24750yX.areEqual(cq32, CGN.A00)) {
                        InterfaceC22548AnS interfaceC22548AnS3 = this.A0B;
                        c1gbA0Z = new C24964BoH(interfaceC22548AnS3.CsH(C0RG.A0C), interfaceC22548AnS3.CsH(C0RG.A0Q), iA00, 1);
                    } else if (C24750yX.areEqual(cq32, CGT.A00)) {
                        InterfaceC22548AnS interfaceC22548AnS4 = this.A0B;
                        C120895ms.A01(new C25187Brs(((C146606sq) c271818cA002.get()).A02() ? EnumC34141dR.A1i : EnumC34141dR.A3P, null, interfaceC22548AnS4, C28u.CENTER, ((C146606sq) c271818cA002.get()).A02() ? null : 2132023151, null, new C22461Am1(this, 32), 78.0f, 2132018330), c120895ms2, null, C18O.A0Y(cq32), false, false);
                    } else {
                        if (!C24750yX.areEqual(cq32, CGL.A00)) {
                            throw C18N.A16();
                        }
                        C120895ms.A01(new C25187Brs(this.A0R ? EnumC34141dR.A2n : EnumC34141dR.A3Q, null, this.A0B, C28u.CENTER, null, null, new C22461Am1(this, 33), 78.0f, 2132018330), c120895ms2, null, C18O.A0Y(cq32), false, false);
                    }
                    String strA084 = AbstractC480029j.A08(c120895ms2, i);
                    C29X c29xA0K3 = AbstractC165637oT.A0K(C61682qx.A00(C61672qw.A00(null, num2, 1.0f, 1), C0RG.A1G, 0, AbstractC165617oR.A06()), AbstractC22353AkE.A0l(0, AbstractC22356AkH.A05()), 0, AbstractC165627oS.A0G());
                    C41681s6 c41681s68 = c120895ms2.A00;
                    C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s68);
                    C29X c29xA012 = C61692qy.A01(C61692qy.A01(null, num, true, 0), C0RG.A0u, true, 2);
                    long jA0C2 = AbstractC165627oS.A0C();
                    int i11 = this.A02;
                    C29W c29w2 = C29W.A08;
                    Typeface typeface3 = Typeface.DEFAULT;
                    C2IM c2imA0Y4 = AbstractC165637oT.A0Y(c2h4A0V6.A00, strA084, 0, i11);
                    AbstractC165637oT.A1D(c2h4A0V6, c2imA0Y4, 1, jA0C2);
                    AbstractC165647oU.A0r(typeface3, c2h4A0V6, c2imA0Y4, jA042);
                    AbstractC165637oT.A1G(c2imA0Y4, c29w2, false);
                    c2imA0Y4.A2T();
                    c2imA0Y4.A33(null);
                    AbstractC165647oU.A17(c2imA0Y4, AbstractC165627oS.A07(c2h4A0V6, c2imA0Y4, jA042), true, false);
                    AbstractC165637oT.A14(null, c2h4A0V6, c29xA012, c2imA0Y4);
                    c1gbA0Z = C2H5.A0Y(c41681s68, c2h4A0V6, c29xA0K3);
                }
                C120895ms.A02(c1gbA0Z, c120895ms2, C18O.A0Y(cq32));
            }
        }
        return AbstractC22355AkG.A0I(new C120995n2(c4fk2, null, null, null, null, null, null, AnonymousClass657.A00(c41681s622, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), iA00, z32), c120895ms2.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, list32, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA00);
    }
}
