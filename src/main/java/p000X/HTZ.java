package p000X;

import android.graphics.Color;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class HTZ implements L02, InterfaceC89304El {
    public static final InterfaceC163337kH A0B = new HYJ();
    public int A00;
    public InterfaceC44570Kyq A01;
    public C40704JOx A02;
    public Set A03;
    public final int A04;
    public final int A05;
    public final SparseArray A06;
    public final HXX A07;
    public final HTZ A08;
    public final LinkedList A09;
    public final List A0A;

    public HTZ(List list, int i, int i2) {
        this.A07 = new HXX(new C36533HXl(this));
        this.A09 = null;
        this.A06 = new SparseArray(i2 + 1);
        this.A05 = i;
        this.A04 = HYY.A00.incrementAndGet();
        this.A0A = list;
        this.A08 = null;
        this.A01 = null;
        this.A02 = null;
        HYM.A04.incrementAndGet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:450:0x00eb, code lost:
    
        if (r0 == 0) goto L451;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x010e, code lost:
    
        if (r13 != false) goto L451;
     */
    /* JADX WARN: Removed duplicated region for block: B:400:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC44614KzY A00(C49632Go c49632Go, HTZ htz, C41973Jsq c41973Jsq, int i, int i2) {
        boolean z;
        long[] jArrA01;
        AbstractC89014Dc abstractC89014DcA06;
        InterfaceC44614KzY interfaceC44614KzYA1D;
        long[] jArr;
        J95 j95Abx;
        long[] jArr2;
        long[] jArr3;
        AbstractC22360AkL.A1O(c41973Jsq, c49632Go);
        C0K4 c0k4 = c49632Go.A06;
        C49592Gk c49592Gk = (C49592Gk) c0k4.getValue();
        int i3 = htz.A00;
        if ((i3 & 1) == 0) {
            z = (i3 & 2) == 0;
        }
        Object obj = AbstractC41189Jdd.A00()[1];
        C40917JXu c40917JXu = obj instanceof C40917JXu ? (C40917JXu) obj : null;
        Object obj2 = c49632Go.A05;
        C118825ig c118825ig = (C118825ig) obj2;
        if (c118825ig != null) {
            c118825ig.A01.get(R.id._name_removed__res_0x7f0b024e);
        }
        C38985Idj c38985Idj = (C38985Idj) c49592Gk.A00.get(htz);
        if (c38985Idj != null) {
            int i4 = c38985Idj.A01;
            InterfaceC44614KzY interfaceC44614KzY = c38985Idj.A03;
            if (A04(i4, i2, interfaceC44614KzY.getHeight()) && A04(c38985Idj.A02, i, interfaceC44614KzY.getWidth())) {
                if (c40917JXu != null && (jArr3 = c38985Idj.A05) != null) {
                    for (long j : jArr3) {
                        c40917JXu.A00(j);
                    }
                }
                return c38985Idj.A03;
            }
        }
        C38985Idj c38985Idj2 = (C38985Idj) c49592Gk.A00(htz);
        if (c38985Idj2 != null) {
            int i5 = c38985Idj2.A01;
            InterfaceC44614KzY interfaceC44614KzY2 = c38985Idj2.A03;
            if (A04(i5, i2, interfaceC44614KzY2.getHeight()) && A04(c38985Idj2.A02, i, interfaceC44614KzY2.getWidth())) {
                try {
                    if (z) {
                        AbstractC36438HSt.A1V(AbstractC10760Rg.A0V("Bloks cacheTraversal: ", htz.A05));
                        C36845HeF.A00(htz, new C42742KJp(c49632Go), 0);
                    } else {
                        HTZ htz2 = c38985Idj2.A04;
                        int i6 = htz2.A00;
                        if (((i6 & 1) != 0 || (i6 & 2) != 0) && c38985Idj2.A00 != c41973Jsq.A00) {
                            int i7 = htz2.A05;
                            if (i7 != 13317 && i7 != 13387 && i7 != 14093 && i7 != 16071 && i7 != 16181 && i7 != 16468) {
                                SparseIntArray sparseIntArrayA00 = AbstractC41833JqD.A00();
                                int i8 = htz2.A04;
                                int i9 = sparseIntArrayA00.get(i8, -1);
                                if (i9 == -1) {
                                    boolean zA00 = JGF.A00(c41973Jsq, c38985Idj2.A05);
                                    AbstractC41833JqD.A00().put(i8, !zA00 ? 1 : 0);
                                }
                            }
                        }
                        if (c40917JXu != null && (jArr2 = c38985Idj2.A05) != null) {
                            for (long j2 : jArr2) {
                                c40917JXu.A00(j2);
                            }
                        }
                        AbstractC36438HSt.A1V(AbstractC10760Rg.A0V("Bloks cacheTraversal: ", htz.A05));
                        A03(c49632Go, c38985Idj2);
                    }
                    AbstractC36438HSt.A11();
                    return c38985Idj2.A03;
                } finally {
                    AbstractC36438HSt.A11();
                }
            }
        }
        boolean zBc3 = AbstractC40851qU.A01.Bc3();
        if (zBc3) {
            if (htz.A0D() != null) {
                AbstractC40851qU.A01(AbstractC10760Rg.A0Z("Bloks Layout: ", htz.A0D()));
            }
            String strA0V = AbstractC10760Rg.A0V("Bloks Layout: ", htz.A05);
            C24750yX.A0G(strA0V, 0);
            C4Lt c4LtABL = AbstractC40851qU.A01.ABL(strA0V);
            String string = htz.getString(128);
            if (string != null) {
                c4LtABL.A9T(string, "bloks_debug_metadata");
            }
            InterfaceC44570Kyq interfaceC44570Kyq = htz.A01;
            if (interfaceC44570Kyq != null && (j95Abx = interfaceC44570Kyq.Abx()) != null) {
                c4LtABL.A9T(j95Abx.A01, "bloks_raw_stack_frame");
            }
            c4LtABL.flush();
        }
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        HY0 hy0A00 = HY0.A00();
        C24750yX.A0C(hy0A00);
        C40917JXu c40917JXu2 = z ? null : new C40917JXu(c38985Idj2 != null ? c38985Idj2.A05 : null);
        AbstractC36435HSq.A1X(c40917JXu2, 1);
        C36538HXr c36538HXr = HYU.A02;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(null);
        try {
            int i10 = htz.A05;
            if (AbstractC33121bL.A0R(i10)) {
                AbstractC33121bL.A0F(i10);
                long j3 = (htz.A04 << 27) | 3458764513820540928L;
                C40196J4k c40196J4k = new C40196J4k();
                c40196J4k.A00 = htz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object obj3 = AbstractC41189Jdd.A00()[0];
                AbstractC36435HSq.A1X(c40196J4k, 0);
                try {
                    C40197J4l c40197J4lA05 = c41973Jsq.A05(j3);
                    AbstractC36435HSq.A1X(obj3, 0);
                    InterfaceC89304El interfaceC89304El = ((C40176J3q) c40197J4lA05.A01).A00;
                    C24750yX.A0K(interfaceC89304El, "null cannot be cast to non-null type com.facebook.rendercore.Node<com.instagram.common.bloks.BloksContext>");
                    interfaceC44614KzYA1D = interfaceC89304El.AD9(c49632Go, i, i2);
                    if (interfaceC44614KzYA1D instanceof C36665HbE) {
                        abstractC89014DcA06 = null;
                    } else {
                        AbstractC89014Dc abstractC89014DcB9f = interfaceC44614KzYA1D.B9f();
                        if (abstractC89014DcB9f != null) {
                            abstractC89014DcB9f = new C4O5(abstractC89014DcB9f);
                        }
                        abstractC89014DcA06 = htz.A06(abstractC89014DcB9f, c118825ig);
                    }
                    jArrA01 = null;
                } catch (Throwable th) {
                    AbstractC36435HSq.A1X(obj3, 0);
                    throw th;
                }
            } else {
                if (c38985Idj != null) {
                    abstractC89014DcA06 = c38985Idj.A03.B9f();
                    jArrA01 = c38985Idj.A06;
                } else if (c38985Idj2 != null) {
                    jArrA01 = c38985Idj2.A06;
                    if (JGF.A00(c41973Jsq, jArrA01)) {
                        abstractC89014DcA06 = c38985Idj2.A03.B9f();
                    } else {
                        try {
                            AbstractC36438HSt.A1V("createRenderUnit");
                            C40917JXu c40917JXu3 = new C40917JXu(c38985Idj2 != null ? c38985Idj2.A06 : null);
                            Object obj4 = AbstractC41189Jdd.A00()[1];
                            AbstractC36435HSq.A1X(c40917JXu3, 1);
                            try {
                                AbstractC89014Dc abstractC89014DcA1E = hy0A00.A03.A1E(c118825ig, htz);
                                AbstractC36435HSq.A1X(obj4, 1);
                                jArrA01 = c40917JXu3.A01();
                                abstractC89014DcA06 = htz.A06(abstractC89014DcA1E, c118825ig);
                            } catch (Throwable th2) {
                                AbstractC36435HSq.A1X(obj4, 1);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                if (c40917JXu2 != null && jArrA01 != null) {
                    for (long j4 : jArrA01) {
                        c40917JXu2.A00(j4);
                    }
                }
                if (!z && ((i10 == 13317 || i10 == 13387 || i10 == 14093 || i10 == 16071 || i10 == 16181 || i10 == 16468) && c40917JXu2 != null)) {
                    c40917JXu2.A00((htz.A04 << 27) | 4611686018427387904L);
                }
                interfaceC44614KzYA1D = HY0.A00().A03.A1D(c49632Go, abstractC89014DcA06, htz, i, i2);
            }
            AbstractC36435HSq.A1X(c40917JXu, 1);
            c36538HXr.A02(objA01);
            HY0.A00();
            if (!(interfaceC44614KzYA1D instanceof C36665HbE)) {
                interfaceC44614KzYA1D = new C36665HbE(interfaceC44614KzYA1D, abstractC89014DcA06);
            }
            long[] jArrA012 = c40917JXu2 != null ? c40917JXu2.A01() : null;
            int i11 = c41973Jsq.A00;
            C24750yX.A0G(interfaceC44614KzYA1D, 2);
            C38985Idj c38985Idj3 = new C38985Idj(interfaceC44614KzYA1D, i, i2);
            c38985Idj3.A04 = htz;
            c38985Idj3.A03 = interfaceC44614KzYA1D;
            c38985Idj3.A02 = i;
            c38985Idj3.A01 = i2;
            c38985Idj3.A05 = jArrA012;
            c38985Idj3.A06 = jArrA01;
            c38985Idj3.A00 = i11;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C49592Gk c49592Gk2 = (C49592Gk) c0k4.getValue();
            c49592Gk2.A01(c38985Idj3.A04, c38985Idj3);
            c49592Gk2.A01(c38985Idj3.A03, c38985Idj3);
            if (c40917JXu != null && (jArr = c38985Idj3.A05) != null) {
                for (long j5 : jArr) {
                    c40917JXu.A00(j5);
                }
            }
            if (!zBc3) {
                return interfaceC44614KzYA1D;
            }
            AbstractC40851qU.A00();
            if (htz.A0D() == null) {
                return interfaceC44614KzYA1D;
            }
            AbstractC40851qU.A00();
            return interfaceC44614KzYA1D;
        } catch (Throwable th4) {
            AbstractC36435HSq.A1X(c40917JXu, 1);
            c36538HXr.A02(objA01);
            throw th4;
        }
    }

    public static Object A01(HTZ htz, int i) {
        C40197J4l c40197J4lA05;
        InterfaceC44543KyP interfaceC44543KyP;
        SparseArray sparseArray = htz.A06;
        Object obj = sparseArray.get(i);
        if ((htz.A00 & 1) != 0) {
            C41973Jsq c41973Jsq = (C41973Jsq) HYU.A00.A01();
            if (c41973Jsq == null) {
                C40704JOx c40704JOx = htz.A02;
                c41973Jsq = c40704JOx != null ? c40704JOx.A00 : null;
            }
            Number number = (Number) HYU.A01.A01();
            int iIntValue = number != null ? number.intValue() : 0;
            if (c41973Jsq != null && iIntValue != 2) {
                SparseArray sparseArray2 = (SparseArray) htz.A07.A00();
                if (sparseArray2.size() != 0 && (interfaceC44543KyP = (InterfaceC44543KyP) sparseArray2.get(i)) != null) {
                    long j = i | (htz.A04 << 27) | 1152921504606846976L;
                    if (iIntValue == 3) {
                        c40197J4lA05 = c41973Jsq.A03.A00(j);
                        if (c40197J4lA05 == null) {
                            return null;
                        }
                    } else {
                        JT4 jt4 = new JT4(htz, interfaceC44543KyP, obj, i);
                        Object obj2 = AbstractC41189Jdd.A00()[0];
                        AbstractC36435HSq.A1X(jt4, 0);
                        try {
                            c40197J4lA05 = c41973Jsq.A05(j);
                        } finally {
                            AbstractC36435HSq.A1X(obj2, 0);
                        }
                    }
                } else if ((htz.A00 & 4) != 0) {
                    int[] iArrB6T = AbstractC36539HXs.A00().B6T(htz.A05);
                    int length = iArrB6T.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        int i3 = iArrB6T[i2];
                        if (i3 == i) {
                            List list = (List) sparseArray.get(i3);
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (((HTZ) it.next()).A05 == 16851) {
                                        long j2 = i | (htz.A04 << 27) | 2305843009213693952L;
                                        if (iIntValue == 3) {
                                            c40197J4lA05 = c41973Jsq.A03.A00(j2);
                                            if (c40197J4lA05 == null) {
                                                return null;
                                            }
                                        } else {
                                            Object obj3 = AbstractC41189Jdd.A00()[0];
                                            AbstractC36435HSq.A1X(list, 0);
                                            try {
                                                c40197J4lA05 = c41973Jsq.A05(j2);
                                            } finally {
                                                AbstractC36435HSq.A1X(obj3, 0);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                return ((J2Z) c40197J4lA05.A01).A00;
            }
        }
        return obj;
    }

    private final Object A02(Class cls, Object obj, Object obj2) {
        if (cls.isInstance(obj)) {
            return obj;
        }
        if (obj != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Unsupported value type: ");
            sbA0k.append(AnonymousClass001.A0X(obj));
            sbA0k.append(" for expected type: ");
            sbA0k.append(cls);
            sbA0k.append(" on model with styleId: ");
            AbstractC36971HgL.A02("BloksModel", AbstractC93734aB.A1A(sbA0k, this.A05));
        }
        return obj2;
    }

    public static final void A03(C49632Go c49632Go, C38985Idj c38985Idj) {
        C0K4 c0k4 = c49632Go.A06;
        Map map = ((C49592Gk) c0k4.getValue()).A00;
        HTZ htz = c38985Idj.A04;
        if (map.get(htz) == null) {
            C49592Gk c49592Gk = (C49592Gk) c0k4.getValue();
            c49592Gk.A01(htz, c38985Idj);
            InterfaceC44614KzY interfaceC44614KzY = c38985Idj.A03;
            c49592Gk.A01(interfaceC44614KzY, c38985Idj);
            Integer numValueOf = Integer.valueOf(htz.A04);
            Object objA00 = c49592Gk.A00(numValueOf);
            if ((objA00 instanceof SparseArray) && objA00 != null) {
                c49592Gk.A01(numValueOf, objA00);
            }
            int iAea = interfaceC44614KzY.Aea();
            for (int i = 0; i < iAea; i++) {
                C38985Idj c38985Idj2 = (C38985Idj) c49592Gk.A00(interfaceC44614KzY.AeS(i));
                if (c38985Idj2 != null) {
                    A03(c49632Go, c38985Idj2);
                }
            }
        }
    }

    public static boolean A04(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i);
        if (i == i2) {
            return true;
        }
        if (mode2 == 0 && mode == 0) {
            return true;
        }
        if (mode == 1073741824 && size == i3) {
            return true;
        }
        return mode2 == Integer.MIN_VALUE && mode == Integer.MIN_VALUE && size2 > size && i3 <= size;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AbstractC89014Dc A06(AbstractC89014Dc abstractC89014Dc, C118825ig c118825ig) {
        boolean z;
        AbstractC89014Dc hZy = abstractC89014Dc;
        if (Ap7(136, 1.0f) == 1.0f && Ap7(137, 1.0f) == 1.0f && Ap7(138, 0.0f) == 0.0f && Ap7(141, 1.0f) == 1.0f && Ap7(144, 0.0f) == 0.0f) {
            z = false;
            if (Ap7(145, 0.0f) != 0.0f) {
            }
        } else {
            z = true;
        }
        List listAwH = AwH(133);
        if (z || !listAwH.isEmpty() || (abstractC89014Dc != null && abstractC89014Dc.A04 == C0RG.A01)) {
            if (abstractC89014Dc == null) {
                hZy = new HZy(c118825ig, null, this.A04, HYL.A09(c118825ig));
            } else if (abstractC89014Dc.A04 == C0RG.A00) {
                throw AnonymousClass001.A0P("Trying to apply View attributes to a Drawable Node is not yet supported");
            }
            hZy.A0I(new C49452Fw(new C36635Hak((C40705JOy) c118825ig.A01(this, A0B, R.id._name_removed__res_0x7f0b0236)), hZy));
            if (z) {
                hZy.A0I(new C49452Fw(new C36984HgY(c118825ig), this));
            }
            if (!listAwH.isEmpty()) {
                if (!HYL.A0A(c118825ig)) {
                    hZy.A0I(new C49452Fw(new C36675HbO(c118825ig, this, Collections.unmodifiableList(listAwH)), hZy));
                    return hZy;
                }
                Iterator it = listAwH.iterator();
                while (it.hasNext()) {
                    hZy.A0I(new C49452Fw(new C42646KFp(c118825ig, (HTZ) it.next()), this));
                }
            }
        }
        return hZy;
    }

    public View A05(C118825ig c118825ig) {
        if (c118825ig == null) {
            return null;
        }
        return ((C40705JOy) c118825ig.A01(this, A0B, R.id._name_removed__res_0x7f0b0236)).A00;
    }

    public HTZ A07() {
        int i = this.A04;
        return new HTZ(this.A01, this.A02, this, null, this.A0A, i);
    }

    public final HTZ A08() {
        return B0l(35);
    }

    @Override // p000X.L02
    /* renamed from: A09 */
    public HTZ B0l(int i) {
        Object objA01 = A01(this, i);
        if (objA01 instanceof List) {
            List listAeZ = AeZ(i);
            if (listAeZ.isEmpty()) {
                return null;
            }
            objA01 = C18N.A0p(listAeZ);
        } else if (!(objA01 instanceof HTZ)) {
            return null;
        }
        return (HTZ) objA01;
    }

    public final InterfaceC44543KyP A0A() {
        return AnO(36);
    }

    public final InterfaceC44543KyP A0B() {
        return AnO(35);
    }

    public final InterfaceC44543KyP A0C() {
        return AnO(38);
    }

    public String A0D() {
        return (String) A02(String.class, A01(this, 158), null);
    }

    public final String A0E() {
        return getString(35);
    }

    public final String A0F() {
        return getString(40);
    }

    public final String A0G() {
        return getString(36);
    }

    public final String A0H() {
        return getString(38);
    }

    public final String A0I() {
        return getString(41);
    }

    public List A0J() {
        return AeZ(HY0.A00().A03.A1B(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:463:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.HY9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K() {
        ?? A0r;
        int iA00;
        HXn hXn;
        if (this instanceof C36537HXq) {
            C36538HXr c36538HXr = HYU.A01;
            Object objA01 = c36538HXr.A01();
            c36538HXr.A02(2);
            try {
                int[] iArr = C36537HXq.A00;
                int i = 0;
                do {
                    int i2 = iArr[i];
                    Object objA012 = A01(this, i2);
                    if (objA012 instanceof String) {
                        String str = (String) objA012;
                        InterfaceC44570Kyq interfaceC44570Kyq = this.A01;
                        if (interfaceC44570Kyq != null) {
                            C36534HXm c36534HXm = new C36534HXm(interfaceC44570Kyq);
                            c36534HXm.A00(i2);
                            hXn = new HXn(c36534HXm.A01, c36534HXm.A00);
                        } else {
                            hXn = null;
                        }
                        A0r = new HY9(hXn, str, null, this.A04);
                    } else {
                        if (objA012 instanceof List) {
                            List list = (List) objA012;
                            A0r = C18O.A0r(list);
                            C09710Mg c09710MgA08 = AbstractC066207a.A08(AbstractC066207a.A09(0, list.size()), 2);
                            int i3 = c09710MgA08.A00;
                            int i4 = c09710MgA08.A01;
                            int i5 = c09710MgA08.A02;
                            if (i5 > 0) {
                                if (i3 <= i4) {
                                    while (true) {
                                        Object obj = list.get(i3 + 1);
                                        if (obj != null) {
                                            Object obj2 = list.get(i3);
                                            if (obj2 instanceof Integer) {
                                                iA00 = AnonymousClass001.A01(obj2);
                                            } else if (obj2 instanceof String) {
                                                iA00 = AbstractC36527HXe.A00((String) obj2);
                                            }
                                            InterfaceC44543KyP interfaceC44543KyPA00 = HY7.A00(this, obj, AbstractC16250gj.A1H(Integer.valueOf(i2), Integer.valueOf(i3 + 1)), iA00);
                                            if (interfaceC44543KyPA00 != null) {
                                                AnonymousClass001.A1J(A0r, iA00);
                                                A0r.add(interfaceC44543KyPA00);
                                            }
                                        }
                                        if (i3 == i4) {
                                            break;
                                        } else {
                                            i3 += i5;
                                        }
                                    }
                                }
                            } else if (i5 < 0 && i4 <= i3) {
                            }
                        }
                        i++;
                    }
                    this.A06.put(i2, A0r);
                    i++;
                } while (i < 3);
                boolean z = true;
                if (!AbstractC36540HXt.A02(this)) {
                    HY8 hy8A00 = AbstractC36539HXs.A00();
                    int i6 = this.A05;
                    int[] iArrBGb = hy8A00.BGb(i6);
                    int length = iArrBGb.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 < length) {
                            HTZ htzB0l = B0l(iArrBGb[i7]);
                            if (htzB0l != null && (htzB0l.A00 & 1) != 0) {
                                break;
                            } else {
                                i7++;
                            }
                        } else {
                            int[] iArrB6T = hy8A00.B6T(i6);
                            int length2 = iArrB6T.length;
                            int i8 = 0;
                            loop2: while (true) {
                                if (i8 >= length2) {
                                    z = false;
                                    break;
                                }
                                for (HTZ htz : AeZ(iArrB6T[i8])) {
                                    if (htz != null && (htz.A00 & 1) != 0) {
                                        break loop2;
                                    }
                                }
                                i8++;
                            }
                        }
                    }
                }
                int i9 = this.A00;
                int i10 = i9 & (-2);
                if (z) {
                    i10 = i9 | 1;
                }
                this.A00 = i10;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i11 = this.A05;
                if (AbstractC33121bL.A0R(i11)) {
                    AnonymousClass001.A1J(hashSetA0x, this.A04);
                }
                HY8 hy8A002 = AbstractC36539HXs.A00();
                for (int i12 : hy8A002.BGb(i11)) {
                    HTZ htzB0l2 = B0l(i12);
                    if (htzB0l2 != null) {
                        Set setEmptySet = htzB0l2.A03;
                        if (setEmptySet == null) {
                            setEmptySet = Collections.emptySet();
                        }
                        C24750yX.A0F(setEmptySet);
                        if (!setEmptySet.isEmpty()) {
                            hashSetA0x.addAll(setEmptySet);
                        }
                    }
                }
                for (int i13 : hy8A002.B6T(i11)) {
                    for (HTZ htz2 : AeZ(i13)) {
                        if (htz2 != null) {
                            Set setEmptySet2 = htz2.A03;
                            if (setEmptySet2 == null) {
                                setEmptySet2 = Collections.emptySet();
                            }
                            C24750yX.A0F(setEmptySet2);
                            if (!setEmptySet2.isEmpty()) {
                                hashSetA0x.addAll(setEmptySet2);
                            }
                        }
                    }
                }
                HashSet hashSet = hashSetA0x;
                if (hashSetA0x.isEmpty()) {
                    hashSet = null;
                }
                this.A03 = hashSet;
                boolean z2 = !hashSetA0x.isEmpty();
                int i14 = this.A00;
                int i15 = i14 & (-3);
                if (z2) {
                    i15 = i14 | 2;
                }
                this.A00 = i15;
                int[] iArrB6T2 = AbstractC36539HXs.A00().B6T(i11);
                int length3 = iArrB6T2.length;
                boolean z3 = false;
                int i16 = 0;
                loop7: while (true) {
                    if (i16 >= length3) {
                        break;
                    }
                    for (HTZ htz3 : AeZ(iArrB6T2[i16])) {
                        if (htz3 != null && htz3.A05 == 16851) {
                            z3 = true;
                            break loop7;
                        }
                    }
                    i16++;
                }
                int i17 = this.A00;
                int i18 = i17 & (-5);
                if (z3) {
                    i18 = i17 | 4;
                }
                this.A00 = i18;
            } finally {
                c36538HXr.A02(objA01);
            }
        }
    }

    public boolean A0L(int i) {
        return this.A06.indexOfKey(i) >= 0 || ((SparseArray) this.A07.A00()).indexOfKey(i) >= 0;
    }

    @Override // p000X.L02
    @Deprecated
    public InterfaceC44369KvX ACq() {
        throw AnonymousClass001.A0P("This method is not implemented yet");
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x006f A[Catch: RuntimeException -> 0x0133, 39n -> 0x013d, Kc1 -> 0x0194, TryCatch #3 {39n -> 0x013d, Kc1 -> 0x0194, RuntimeException -> 0x0133, blocks: (B:192:0x0000, B:194:0x000e, B:196:0x0012, B:198:0x0016, B:200:0x002a, B:202:0x002e, B:204:0x0040, B:206:0x004e, B:208:0x0056, B:209:0x0061, B:210:0x006a, B:211:0x006f, B:213:0x0077, B:215:0x007f, B:216:0x0086, B:218:0x009e, B:219:0x00a3, B:221:0x00a7, B:223:0x00ad, B:225:0x00b1, B:226:0x00b6, B:227:0x00b9, B:229:0x00ca, B:231:0x00d2, B:233:0x00d8, B:234:0x00de, B:240:0x0101, B:242:0x0108, B:245:0x0112, B:247:0x0122, B:236:0x00e5, B:238:0x00e9, B:239:0x00ed, B:243:0x010e, B:251:0x012e), top: B:279:0x0000 }] */
    @Override // p000X.InterfaceC89304El
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC44614KzY AD9(C49632Go c49632Go, int i, int i2) {
        String str;
        C40704JOx c40704JOx;
        AbstractC89014Dc abstractC89014DcA06;
        InterfaceC44614KzY interfaceC44614KzYA1D;
        J95 j95Abx;
        String str2;
        C49662Gr c49662Gr;
        try {
            C41973Jsq c41973Jsq = (C41973Jsq) HYU.A00.A01();
            if (c41973Jsq != null || ((c40704JOx = this.A02) != null && (c41973Jsq = c40704JOx.A00) != null)) {
                return A00(c49632Go, this, c41973Jsq, i, i2);
            }
            C24750yX.A0G(c49632Go, 1);
            C0K4 c0k4 = c49632Go.A06;
            Object objA00 = ((C49592Gk) c0k4.getValue()).A00(this);
            if (!(objA00 instanceof C49662Gr) || (c49662Gr = (C49662Gr) objA00) == null) {
                boolean zBc3 = AbstractC40851qU.A01.Bc3();
                if (zBc3) {
                    String strA0D = A0D();
                    if (strA0D != null) {
                        AbstractC40851qU.A01(AbstractC10760Rg.A0Z("Bloks Layout: ", strA0D));
                    }
                    String strA0V = AbstractC10760Rg.A0V("Bloks Layout: ", this.A05);
                    C24750yX.A0G(strA0V, 0);
                    C4Lt c4LtABL = AbstractC40851qU.A01.ABL(strA0V);
                    String string = getString(128);
                    if (string != null) {
                        c4LtABL.A9T(string, "bloks_debug_metadata");
                    }
                    InterfaceC44570Kyq interfaceC44570Kyq = this.A01;
                    if (interfaceC44570Kyq != null && (j95Abx = interfaceC44570Kyq.Abx()) != null && (str2 = j95Abx.A01) != null) {
                        c4LtABL.A9T(str2, "bloks_raw_stack_frame");
                    }
                    c4LtABL.flush();
                }
                C118825ig c118825ig = (C118825ig) c49632Go.A05;
                c118825ig.getClass();
                InterfaceC89304El interfaceC89304El = (InterfaceC89304El) A01(this, 156);
                if (interfaceC89304El != null) {
                    interfaceC44614KzYA1D = interfaceC89304El.AD9(c49632Go, i, i2);
                    if (interfaceC44614KzYA1D instanceof C36665HbE) {
                        abstractC89014DcA06 = null;
                    } else {
                        AbstractC89014Dc abstractC89014DcB9f = interfaceC44614KzYA1D.B9f();
                        if (abstractC89014DcB9f != null) {
                            abstractC89014DcB9f = new C4O5(abstractC89014DcB9f);
                        }
                        abstractC89014DcA06 = A06(abstractC89014DcB9f, c118825ig);
                    }
                } else {
                    abstractC89014DcA06 = A06((HY0.A0D == null ? HY0.A00() : HY0.A0D).A03.A1E(c118825ig, this), c118825ig);
                    interfaceC44614KzYA1D = HY0.A00().A03.A1D(c49632Go, abstractC89014DcA06, this, i, i2);
                }
                HY0.A00();
                if (!(interfaceC44614KzYA1D instanceof C36665HbE)) {
                    interfaceC44614KzYA1D = new C36665HbE(interfaceC44614KzYA1D, abstractC89014DcA06);
                }
                ((C49592Gk) c0k4.getValue()).A01(this, new C49662Gr(interfaceC44614KzYA1D, i, i2));
                if (!zBc3) {
                    return interfaceC44614KzYA1D;
                }
                AbstractC40851qU.A00();
                if (A0D() == null) {
                    return interfaceC44614KzYA1D;
                }
            } else {
                int iA01 = c49662Gr.A01();
                interfaceC44614KzYA1D = c49662Gr.A02();
                if (A04(iA01, i, interfaceC44614KzYA1D.getWidth()) && A04(c49662Gr.A00(), i2, interfaceC44614KzYA1D.getHeight())) {
                    if (AbstractC40851qU.A01.Bc3()) {
                        AbstractC40851qU.A01(AbstractC10760Rg.A0V("Bloks cacheTraversal: ", this.A05));
                    }
                    C36845HeF.A00(this, new C36861HeW(c49632Go, this), 0);
                }
            }
            AbstractC40851qU.A00();
            return interfaceC44614KzYA1D;
        } catch (C683239n e) {
            JGA.A00(this);
            C118825ig c118825ig2 = (C118825ig) c49632Go.A05;
            c118825ig2.getClass();
            long j = e.f295id;
            C36601HaC c36601HaC = (C36601HaC) c118825ig2.A00(R.id._name_removed__res_0x7f0b024d);
            int i3 = (int) j;
            synchronized (c36601HaC.A00) {
                Iterator itA12 = AnonymousClass001.A12(c36601HaC.A01);
                while (true) {
                    if (!itA12.hasNext()) {
                        break;
                    }
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (((Integer) entryA13.getValue()).intValue() == i3) {
                        C36693Hbg c36693Hbg = (C36693Hbg) entryA13.getKey();
                        str = c36693Hbg != null ? c36693Hbg.A02 : "";
                    }
                }
                throw new C43272Kc1(AbstractC10760Rg.A0t("Duplicate RenderUnit IDs - scope key: ", str, ", client ID: ", j), e);
            }
        } catch (C43272Kc1 e2) {
            throw e2;
        } catch (RuntimeException e3) {
            JGA.A00(this);
            throw new C43272Kc1(e3);
        }
    }

    @Override // p000X.InterfaceC89304El
    public /* synthetic */ InterfaceC44614KzY ADA(C49632Go c49632Go, long j) {
        return JFA.A00(c49632Go, this, j);
    }

    @Override // p000X.L02
    public List AeZ(int i) {
        Object objA01 = A01(this, i);
        if (objA01 instanceof HTZ) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(1);
            arrayListA0u.add(objA01);
            return arrayListA0u;
        }
        Object objA02 = A02(List.class, objA01, Collections.emptyList());
        if (objA02 != null) {
            return (List) objA02;
        }
        C0OO.A00(objA02);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.L02
    public int Aeo() {
        return this.A04;
    }

    @Override // p000X.L02
    public int Af3(InterfaceC44388Kvr interfaceC44388Kvr, int i, int i2, int i3) {
        Object objA01;
        if (!interfaceC44388Kvr.BWL() || (objA01 = A01(this, i2)) == null) {
            objA01 = A01(this, i);
        }
        if (!(objA01 instanceof String)) {
            if (objA01 != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unsupported value type: ");
                sbA0k.append(AnonymousClass001.A0X(objA01));
                C18P.A1M(" for Color with keyLight: ", " and keyDark: ", sbA0k, i, i2);
                AbstractC36971HgL.A02("BloksModel", sbA0k.toString());
            }
            return i3;
        }
        String strA0Z = (String) objA01;
        try {
            if (!strA0Z.startsWith("#")) {
                strA0Z = AnonymousClass001.A0Z(objA01, "#", AnonymousClass001.A0k());
            }
            i3 = Color.parseColor(strA0Z);
            return i3;
        } catch (NumberFormatException unused) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Unsupported color string: ");
            sbA0k2.append(objA01);
            C18P.A1M(" for Color with keyLight: ", " and keyDark: ", sbA0k2, i, i2);
            AbstractC36971HgL.A02("BloksModel", sbA0k2.toString());
            return i3;
        }
    }

    @Override // p000X.L02
    public InterfaceC44543KyP AnO(int i) {
        Object obj = this.A06.get(i);
        if (obj == null) {
            return null;
        }
        return HY7.A00(this, obj, Collections.singletonList(Integer.valueOf(i)), i);
    }

    @Override // p000X.L02
    public float Ap7(int i, float f) {
        Object objA02 = A02(Number.class, A01(this, i), Float.valueOf(f));
        if (objA02 != null) {
            return ((Number) objA02).floatValue();
        }
        C0OO.A00(objA02);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.L02
    public List Av5() {
        return this.A0A;
    }

    @Override // p000X.L02
    public List AwH(int i) {
        Object objA02 = A02(List.class, A01(this, i), Collections.emptyList());
        if (objA02 != null) {
            return (List) objA02;
        }
        C0OO.A00(objA02);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.L02
    public InterfaceC44570Kyq BEt() {
        return this.A01;
    }

    @Override // p000X.L02
    public String BGC(int i, String str) {
        String string = getString(i);
        return string != null ? string : str;
    }

    @Override // p000X.L02
    public int BGX() {
        return this.A05;
    }

    @Override // p000X.L02
    public Object BLy(int i) {
        return A01(this, i);
    }

    @Override // p000X.L02
    public boolean DFs(InterfaceC44368KvW interfaceC44368KvW) {
        SparseArray sparseArray = this.A06;
        int size = sparseArray.size();
        SparseArray sparseArray2 = (SparseArray) this.A07.A00();
        int size2 = sparseArray2.size() + size;
        int i = 0;
        while (i < size2) {
            int iKeyAt = i <= size + (-1) ? sparseArray.keyAt(i) : sparseArray2.keyAt(i - size);
            Object objA01 = A01(this, iKeyAt);
            if (objA01 != null && interfaceC44368KvW.DL1(iKeyAt, objA01)) {
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // p000X.L02
    public boolean getBoolean(int i, boolean z) {
        Boolean boolA00 = HXV.A00(A01(this, i));
        return boolA00 != null ? boolA00.booleanValue() : z;
    }

    @Override // p000X.L02
    public String getId() {
        Object objA01 = A01(this, 33);
        if (objA01 != null) {
            if (objA01 instanceof String) {
                return (String) objA01;
            }
            if (objA01 instanceof Number) {
                return String.valueOf(AnonymousClass001.A07(objA01));
            }
            AbstractC36971HgL.A02("BloksModel", AbstractC10760Rg.A0k("Unsupported value type: ", AnonymousClass001.A0X(objA01), " for Server Id Value"));
        }
        return null;
    }

    @Override // p000X.L02
    public int getInt(int i, int i2) {
        Object objA01 = A01(this, i);
        if (objA01 instanceof String) {
            try {
                return Integer.parseInt((String) objA01);
            } catch (NumberFormatException unused) {
                AbstractC36971HgL.A02("BloksModel", "Non-int string parsed as int");
                return i2;
            }
        }
        Object objA02 = A02(Number.class, objA01, Integer.valueOf(i2));
        if (objA02 != null) {
            return ((Number) objA02).intValue();
        }
        C0OO.A00(objA02);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.L02
    public long getLong(int i, long j) {
        Object objA01 = A01(this, i);
        if (objA01 instanceof String) {
            try {
                return Long.parseLong((String) objA01);
            } catch (NumberFormatException unused) {
                AbstractC36971HgL.A02("BloksModel", "Non-long string parsed as long");
                return j;
            }
        }
        Object objA02 = A02(Number.class, objA01, Long.valueOf(j));
        C0OO.A00(objA02);
        return AnonymousClass001.A07(objA02);
    }

    @Override // p000X.L02
    public String getString(int i) {
        return (String) A02(String.class, A01(this, i), null);
    }

    public HTZ(int i) {
        this.A07 = new HXX(new C36533HXl(this));
        this.A09 = null;
        this.A06 = AbstractC36435HSq.A0f();
        this.A05 = i;
        this.A04 = HYY.A00.incrementAndGet();
        this.A0A = null;
        this.A08 = null;
        this.A01 = null;
        this.A02 = null;
        HYM.A04.incrementAndGet();
    }

    public HTZ(InterfaceC44570Kyq interfaceC44570Kyq, C40704JOx c40704JOx, HTZ htz, HTZ htz2, List list, int i) {
        this.A07 = new HXX(new C36533HXl(this));
        this.A09 = htz.A09;
        this.A06 = htz.A06.clone();
        this.A05 = htz.A05;
        this.A04 = i;
        this.A0A = list;
        this.A08 = htz2;
        this.A01 = interfaceC44570Kyq;
        this.A02 = c40704JOx;
        this.A00 = htz.A00;
        this.A03 = htz.A03;
        HYM.A04.incrementAndGet();
    }

    public HTZ(HTZ htz, JT2 jt2) {
        this.A07 = new HXX(new C36533HXl(this));
        LinkedList linkedListA11 = htz.A09;
        linkedListA11 = linkedListA11 == null ? C18N.A11() : linkedListA11;
        this.A09 = linkedListA11;
        linkedListA11.addFirst(jt2);
        this.A06 = htz.A06;
        this.A05 = htz.A05;
        this.A04 = htz.A04;
        this.A0A = htz.A0A;
        HTZ htz2 = htz.A08;
        this.A08 = htz2 == null ? null : htz2;
        this.A01 = htz.A01;
        this.A02 = htz.A02;
        this.A00 = htz.A00;
        this.A03 = htz.A03;
        HYM.A04.incrementAndGet();
    }
}
