package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IO6 extends C1H4 {
    public ColorStateList A00;
    public ColorStateList A01;
    public View A02;
    public Fragment A03;
    public FbUserSession A04;
    public D90 A05;
    public C40988JaI A06;
    public ThreadKey A07;
    public J0S A08;
    public C41998JtT A09;
    public C146426sY A0A;
    public InterfaceC22548AnS A0B;
    public C4H5 A0C;
    public InterfaceC30135E9v A0D;
    public List A0E;
    public boolean A0F;
    public boolean A0G;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01f7  */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.Il8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v42, types: [X.IMl] */
    /* JADX WARN: Type inference failed for: r1v48, types: [X.Il8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v51, types: [X.IlF] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.IlC] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        ArrayList arrayListA0t;
        C46408Lzd c46408Lzd;
        Iterator it;
        int iHashCode;
        C1GB c1gb;
        C1GB c1gbA0c;
        J0Y j0y;
        C26T c26tA0a;
        C39051IfN c39051IfN;
        C39281IlA c39281IlA;
        C39281IlA c39281IlA2;
        C39280Il9 c39280Il9;
        Object objA00 = C2J4.A00(c479229a, C43479Kg8.A00, AbstractC22352AkD.A1b(c479229a));
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29675DwU(this, 29));
        C2JG c2jgA002 = C2JB.A00(c479229a, C43480Kg9.A00);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C36627Hac(2, c2jgA00, this));
        FbUserSession fbUserSession = this.A04;
        C37551Hsk c37551Hsk = (C37551Hsk) C2J4.A00(c479229a, new C22688Apo(49, objA00, this), AnonymousClass001.A1Z(C141816kF.A00(fbUserSession)));
        C40742JQl c40742JQl = (C40742JQl) C2J4.A00(c479229a, C43481KgA.A00, new Object[0]);
        C41790Jnc c41790Jnc = (C41790Jnc) C2J4.A00(c479229a, new C29675DwU(this, 28), new Object[0]);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22611AoV(c2jgA002, 35));
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36317483246301775L);
        C41998JtT c41998JtT = this.A09;
        ThreadKey threadKey = c41998JtT.A00;
        J0S j0s = this.A08;
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        boolean zA1Y2 = AbstractC165627oS.A1Y(c2jgA002);
        boolean z = this.A0G;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(j0s, 2);
        boolean z2 = j0s instanceof C39051IfN;
        if (z2) {
            C39051IfN c39051IfN2 = (C39051IfN) j0s;
            arrayListA0t = AnonymousClass001.A0t();
            if (z) {
                C0M4 c0m4 = c40742JQl.A00.A00;
                if (!((C141816kF) c0m4.get()).A04(threadKey)) {
                    C141816kF c141816kF = (C141816kF) c0m4.get();
                    if (threadKey.A1T() && ((C34331dm) C273418w.A0D(c141816kF.A00)).A03(fbUserSession, 15) && C18N.A1X(C1CO.A08(), 36317483248136794L)) {
                        arrayListA0t.add(C39287IlG.A00);
                    }
                }
                int iA00 = AbstractC22359AkK.A00(c479229a, new C22688Apo(48, c479229a, this), new Object[0]);
                c46408Lzd = null;
                if (z2 && (c39051IfN = (C39051IfN) j0s) != null) {
                    c46408Lzd = c39051IfN.A00;
                }
                C2JI.A00(c479229a, new C22688Apo(47, c479229a, this), new Object[]{c46408Lzd});
                c37551Hsk.A01 = AbstractC76923hg.A00(c479229a, new C29675DwU(this, 27));
                ArrayList arrayListA0f = AbstractC12100Xa.A0f(c37551Hsk, this.A0E);
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s6 = c479229a.A06;
                AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z3 = anonymousClass050.A0Y;
                C120895ms c120895ms = new C120895ms(c41681s6);
                it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    J0Y j0y2 = (J0Y) it.next();
                    if (j0y2 instanceof C39282IlB) {
                        C22641Ap3 c22641Ap3 = ((C39282IlB) j0y2).A01;
                        C120895ms.A05(c120895ms, c22641Ap3.A08, new C22400Al0(24, this, j0y2, zA1X), new Object[]{c22641Ap3.A07, c22641Ap3.A01, c22641Ap3.A03}, false);
                    } else {
                        if (j0y2 instanceof C39279Il8) {
                            C39279Il8 c39279Il8 = (C39279Il8) j0y2;
                            boolean z4 = c39279Il8.A00;
                            C29Y c29y = C29X.A02;
                            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0d(C0RG.A01));
                            if (z4) {
                                c29xA0d = c29xA0d.A00(AbstractC36438HSt.A0i(null, 0, AbstractC165617oR.A07(AnonymousClass707.A00(AbstractC480329m.A00(c120895ms)))));
                            }
                            C41681s6 c41681s62 = c120895ms.A00;
                            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                            C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V.A00, 0);
                            c1071951tA05.A0v(25.0f);
                            c1071951tA05.A0p(25.0f);
                            c1071951tA05.A0a(25.0f);
                            c1071951tA05.A2O();
                            c1071951tA05.A0D();
                            C1GB c1gbA0a = AbstractC165607oQ.A0a(c1071951tA05.A01, c41681s62, c2h4A0V, c29xA0d);
                            iHashCode = c39279Il8.hashCode();
                            c1gb = c1gbA0a;
                        } else {
                            if (C24750yX.areEqual(j0y2, C39285IlE.A00)) {
                                IJZ ijzA05 = C38698IVn.A05(c120895ms.A00);
                                FbUserSession fbUserSession2 = this.A04;
                                C38698IVn c38698IVn = ijzA05.A01;
                                c38698IVn.A00 = fbUserSession2;
                                ijzA05.A02.set(0);
                                c38698IVn.A03 = EnumC39946IxT.A03;
                                C1GB c1gbA2N = ijzA05.A2N();
                                C24750yX.A0C(c1gbA2N);
                                c1gbA0c = c1gbA2N;
                            } else if (C24750yX.areEqual(j0y2, C39286IlF.A00)) {
                                InterfaceC22548AnS interfaceC22548AnS = this.A0B;
                                C29Y c29y2 = C29X.A02;
                                C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C8t6.A00(C0RG.A0C), 0);
                                C28u c28u = C28u.CENTER;
                                C41681s6 c41681s63 = c120895ms.A00;
                                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                                C2IM c2imA05 = C2IK.A05(c2h4A0V2.A00, 0);
                                c2imA05.A2W();
                                c2imA05.A2r(2132035673);
                                c2imA05.A2i(16.0f);
                                c2imA05.A2o(interfaceC22548AnS.CsH(C0RG.A0e));
                                c2imA05.A1o(c28u);
                                c2imA05.A0Y(1.0f);
                                c1gbA0c = AbstractC165607oQ.A0c(c2imA05.A2N(), c41681s63, c2h4A0V2, c29xA0I);
                            } else if (C24750yX.areEqual(j0y2, C39287IlG.A00)) {
                                C120895ms.A05(c120895ms, Integer.valueOf(j0y2.hashCode()), new C22477AmH(46, this, function2A02), AbstractC93744aC.A1a(this.A0F), true);
                            } else if (j0y2 instanceof C39278Il7) {
                                C46408Lzd c46408Lzd2 = ((C39278Il7) j0y2).A00;
                                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(c41998JtT, 2);
                                C24750yX.A0G(c46408Lzd2, 1);
                                C46137Lrr c46137Lrr = new C46137Lrr();
                                c46137Lrr.A00 = fbUserSession;
                                c46137Lrr.A01 = c46408Lzd2;
                                c46137Lrr.A02 = c43344KdoA1M;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c1gbA0c = c46137Lrr;
                            } else if (C24750yX.areEqual(j0y2, C39284IlD.A00)) {
                                Integer num = C0RG.A01;
                                InterfaceC22548AnS interfaceC22548AnS2 = this.A0B;
                                IJZ ijzA052 = C38698IVn.A05(c120895ms.AgU());
                                FbUserSession fbUserSession3 = this.A04;
                                C38698IVn c38698IVn2 = ijzA052.A01;
                                c38698IVn2.A00 = fbUserSession3;
                                ijzA052.A02.set(0);
                                c38698IVn2.A03 = EnumC39946IxT.A03;
                                C38698IVn c38698IVnA2N = ijzA052.A2N();
                                C24750yX.A0C(c38698IVnA2N);
                                Float fValueOf = Float.valueOf(11.0f);
                                C38466IMl c38466IMlA0A = AbstractC36441HSw.A0A(c38698IVnA2N, this.A0B, 2132019011);
                                c38466IMlA0A.A04 = fValueOf;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C120895ms.A02(new C25052Bph(fbUserSession, c38466IMlA0A, interfaceC22548AnS2, num, function1A01, iA00, false), c120895ms, C18O.A0Y(j0y2));
                            } else {
                                if (j0y2 instanceof C39280Il9) {
                                    C39280Il9 c39280Il92 = (C39280Il9) j0y2;
                                    ?? A0A = AbstractC36441HSw.A0A(null, this.A0B, c39280Il92.A00);
                                    A0A.A04 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c26tA0a = A0A;
                                    j0y = c39280Il92;
                                } else if (j0y2 instanceof C39283IlC) {
                                    C29Y c29y3 = C29X.A02;
                                    C29X c29xA0i = AbstractC36438HSt.A0i(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), 0, AbstractC165617oR.A07(AnonymousClass707.A00(AbstractC480329m.A00(c120895ms))));
                                    C41681s6 c41681s64 = c120895ms.A00;
                                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                                    C38353IIc c38353IIcA05 = C38689IVe.A05(c2h4A0V3.A00);
                                    c38353IIcA05.A01.A00 = this.A04;
                                    BitSet bitSet = c38353IIcA05.A02;
                                    bitSet.set(0);
                                    AbstractC88894Cm.A05(bitSet, c38353IIcA05.A03, 1);
                                    c38353IIcA05.A0D();
                                    c26tA0a = AbstractC165607oQ.A0a(c38353IIcA05.A01, c41681s64, c2h4A0V3, c29xA0i);
                                    j0y = j0y2;
                                } else {
                                    if (!(j0y2 instanceof C39281IlA)) {
                                        throw C18N.A16();
                                    }
                                    C39281IlA c39281IlA3 = (C39281IlA) j0y2;
                                    boolean z5 = c39281IlA3.A00;
                                    C29Y c29y4 = C29X.A02;
                                    C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0d(C0RG.A01));
                                    if (z5) {
                                        c29xA0d2 = c29xA0d2.A00(AbstractC36438HSt.A0i(null, 0, AbstractC165617oR.A07(AnonymousClass707.A00(AbstractC480329m.A00(c120895ms)))));
                                    }
                                    C41681s6 c41681s65 = c120895ms.A00;
                                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
                                    BZ3 bz3A05 = C25470Bx8.A05(c2h4A0V4.A00);
                                    bz3A05.A01.A00 = this.A0B.CsH(C0RG.A0e);
                                    bz3A05.A2P(2132019006);
                                    C25470Bx8 c25470Bx8 = bz3A05.A01;
                                    c25470Bx8.A04 = true;
                                    c25470Bx8.A03 = new KVR(c41790Jnc, this);
                                    c26tA0a = AbstractC165607oQ.A0a(bz3A05.A2N(), c41681s65, c2h4A0V4, c29xA0d2);
                                    j0y = c39281IlA3;
                                }
                                C120895ms.A02(c26tA0a, c120895ms, Integer.valueOf(j0y.hashCode()));
                            }
                            iHashCode = j0y2.hashCode();
                            c1gb = c1gbA0c;
                        }
                        C120895ms.A02(c1gb, c120895ms, Integer.valueOf(iHashCode));
                    }
                }
                return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A00(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), iA00, z3), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayListA0f, null, null, null, null, true, true, true, true, true, false, false);
            }
            C46408Lzd c46408Lzd3 = c39051IfN2.A00;
            if (c46408Lzd3 != null) {
                C39278Il7 c39278Il7 = new C39278Il7();
                c39278Il7.A00 = c46408Lzd3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c39278Il7);
            }
            if (zA1Y) {
                if (!zA1Y2) {
                    arrayListA0t.add(C39285IlE.A00);
                }
                if (C18N.A1X(AbstractC165617oR.A0Q(c40742JQl.A01), 72342633837765600L)) {
                    arrayListA0t.add(C39284IlD.A00);
                }
            }
            List list = c39051IfN2.A01;
            if (!list.isEmpty()) {
                if (zA1Y && zA1Y2) {
                    C39280Il9 c39280Il93 = new C39280Il9();
                    c39280Il93.A00 = 2132019012;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39280Il9 = c39280Il93;
                }
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C22641Ap3 c22641Ap32 = (C22641Ap3) obj;
                    C24750yX.A0G(c22641Ap32, 1);
                    C39282IlB c39282IlB = new C39282IlB();
                    c39282IlB.A01 = c22641Ap32;
                    c39282IlB.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c39282IlB);
                    i = i2;
                }
                if (c39051IfN2.A03) {
                    ?? c39279Il82 = new C39279Il8();
                    c39279Il82.A00 = false;
                    c39281IlA2 = c39279Il82;
                }
                int iA002 = AbstractC22359AkK.A00(c479229a, new C22688Apo(48, c479229a, this), new Object[0]);
                c46408Lzd = null;
                if (z2) {
                    c46408Lzd = c39051IfN.A00;
                }
                C2JI.A00(c479229a, new C22688Apo(47, c479229a, this), new Object[]{c46408Lzd});
                c37551Hsk.A01 = AbstractC76923hg.A00(c479229a, new C29675DwU(this, 27));
                ArrayList arrayListA0f2 = AbstractC12100Xa.A0f(c37551Hsk, this.A0E);
                long jA042 = AbstractC165617oR.A04();
                C4FK c4fk2 = C120885mr.A0S;
                C41681s6 c41681s66 = c479229a.A06;
                AnonymousClass050 anonymousClass0502 = c41681s66.A03.A01;
                C77983jn c77983jn2 = anonymousClass0502.A02;
                boolean z32 = anonymousClass0502.A0Y;
                C120895ms c120895ms2 = new C120895ms(c41681s66);
                it = arrayListA0t.iterator();
                while (it.hasNext()) {
                }
                return new C120995n2(c4fk2, null, null, null, null, null, null, AnonymousClass657.A00(c41681s66, c77983jn2, AbstractC165617oR.A02(c479229a, jA042), iA002, z32), c120895ms2.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayListA0f2, null, null, null, null, true, true, true, true, true, false, false);
            }
            c39280Il9 = C39286IlF.A00;
            arrayListA0t.add(c39280Il9);
            int i3 = 0;
            while (r13.hasNext()) {
            }
            if (c39051IfN2.A03) {
            }
            int iA0022 = AbstractC22359AkK.A00(c479229a, new C22688Apo(48, c479229a, this), new Object[0]);
            c46408Lzd = null;
            if (z2) {
            }
            C2JI.A00(c479229a, new C22688Apo(47, c479229a, this), new Object[]{c46408Lzd});
            c37551Hsk.A01 = AbstractC76923hg.A00(c479229a, new C29675DwU(this, 27));
            ArrayList arrayListA0f22 = AbstractC12100Xa.A0f(c37551Hsk, this.A0E);
            long jA0422 = AbstractC165617oR.A04();
            C4FK c4fk22 = C120885mr.A0S;
            C41681s6 c41681s662 = c479229a.A06;
            AnonymousClass050 anonymousClass05022 = c41681s662.A03.A01;
            C77983jn c77983jn22 = anonymousClass05022.A02;
            boolean z322 = anonymousClass05022.A0Y;
            C120895ms c120895ms22 = new C120895ms(c41681s662);
            it = arrayListA0t.iterator();
            while (it.hasNext()) {
            }
            return new C120995n2(c4fk22, null, null, null, null, null, null, AnonymousClass657.A00(c41681s662, c77983jn22, AbstractC165617oR.A02(c479229a, jA0422), iA0022, z322), c120895ms22.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayListA0f22, null, null, null, null, true, true, true, true, true, false, false);
        }
        if (j0s instanceof C39053IfP) {
            arrayListA0t = AnonymousClass001.A0t();
            if (zA1Y && C18N.A1X(AbstractC165617oR.A0Q(c40742JQl.A01), 72342633837765600L)) {
                arrayListA0t.add(C39284IlD.A00);
            }
            ?? c39279Il83 = new C39279Il8();
            c39279Il83.A00 = !zA1Y2;
            c39281IlA2 = c39279Il83;
        } else {
            if (j0s instanceof C39054IfQ) {
                arrayListA0t = AnonymousClass001.A0t();
                c39281IlA = C39283IlC.A00;
                arrayListA0t.add(c39281IlA);
                int iA00222 = AbstractC22359AkK.A00(c479229a, new C22688Apo(48, c479229a, this), new Object[0]);
                c46408Lzd = null;
                if (z2) {
                }
                C2JI.A00(c479229a, new C22688Apo(47, c479229a, this), new Object[]{c46408Lzd});
                c37551Hsk.A01 = AbstractC76923hg.A00(c479229a, new C29675DwU(this, 27));
                ArrayList arrayListA0f222 = AbstractC12100Xa.A0f(c37551Hsk, this.A0E);
                long jA04222 = AbstractC165617oR.A04();
                C4FK c4fk222 = C120885mr.A0S;
                C41681s6 c41681s6622 = c479229a.A06;
                AnonymousClass050 anonymousClass050222 = c41681s6622.A03.A01;
                C77983jn c77983jn222 = anonymousClass050222.A02;
                boolean z3222 = anonymousClass050222.A0Y;
                C120895ms c120895ms222 = new C120895ms(c41681s6622);
                it = arrayListA0t.iterator();
                while (it.hasNext()) {
                }
                return new C120995n2(c4fk222, null, null, null, null, null, null, AnonymousClass657.A00(c41681s6622, c77983jn222, AbstractC165617oR.A02(c479229a, jA04222), iA00222, z3222), c120895ms222.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayListA0f222, null, null, null, null, true, true, true, true, true, false, false);
            }
            if (!(j0s instanceof C39052IfO)) {
                throw C18N.A16();
            }
            arrayListA0t = AnonymousClass001.A0t();
            if (zA1Y && C18N.A1X(AbstractC165617oR.A0Q(c40742JQl.A01), 72342633837765600L)) {
                arrayListA0t.add(C39284IlD.A00);
            }
            C39281IlA c39281IlA4 = new C39281IlA();
            c39281IlA4.A00 = !zA1Y2;
            c39281IlA2 = c39281IlA4;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39281IlA = c39281IlA2;
        arrayListA0t.add(c39281IlA);
        int iA002222 = AbstractC22359AkK.A00(c479229a, new C22688Apo(48, c479229a, this), new Object[0]);
        c46408Lzd = null;
        if (z2) {
        }
        C2JI.A00(c479229a, new C22688Apo(47, c479229a, this), new Object[]{c46408Lzd});
        c37551Hsk.A01 = AbstractC76923hg.A00(c479229a, new C29675DwU(this, 27));
        ArrayList arrayListA0f2222 = AbstractC12100Xa.A0f(c37551Hsk, this.A0E);
        long jA042222 = AbstractC165617oR.A04();
        C4FK c4fk2222 = C120885mr.A0S;
        C41681s6 c41681s66222 = c479229a.A06;
        AnonymousClass050 anonymousClass0502222 = c41681s66222.A03.A01;
        C77983jn c77983jn2222 = anonymousClass0502222.A02;
        boolean z32222 = anonymousClass0502222.A0Y;
        C120895ms c120895ms2222 = new C120895ms(c41681s66222);
        it = arrayListA0t.iterator();
        while (it.hasNext()) {
        }
        return new C120995n2(c4fk2222, null, null, null, null, null, null, AnonymousClass657.A00(c41681s66222, c77983jn2222, AbstractC165617oR.A02(c479229a, jA042222), iA002222, z32222), c120895ms2222.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayListA0f2222, null, null, null, null, true, true, true, true, true, false, false);
    }
}
