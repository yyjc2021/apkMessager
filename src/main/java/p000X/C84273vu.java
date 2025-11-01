package p000X;

import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.3vu */
/* loaded from: classes3.dex */
public final class C84273vu extends AbstractC91034Mu {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public C84333w0 A06;
    public C84313vy A07;
    public InterfaceC93214Yh A08;
    public C84303vx A09 = new C84303vx(this);
    public C84323vz A0A;
    public WeakReference A0B;
    public WeakReference A0C;
    public WeakReference A0D;
    public WeakReference A0E;
    public HashSet A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public C84413w8[] A0J;
    public C84413w8[] A0K;

    public C84273vu() {
        C84323vz c84323vz = new C84323vz();
        c84323vz.A07 = true;
        c84323vz.A08 = true;
        c84323vz.A06 = new ArrayList();
        c84323vz.A05 = new ArrayList();
        c84323vz.A03 = null;
        c84323vz.A02 = new C84313vy();
        c84323vz.A04 = new ArrayList();
        c84323vz.A01 = this;
        c84323vz.A00 = this;
        this.A0A = c84323vz;
        this.A08 = null;
        this.A0H = false;
        this.A06 = new C84333w0();
        this.A00 = 0;
        this.A05 = 0;
        this.A0K = new C84413w8[4];
        this.A0J = new C84413w8[4];
        this.A01 = 257;
        this.A0I = false;
        this.A0G = false;
        this.A0E = null;
        this.A0C = null;
        this.A0D = null;
        this.A0B = null;
        this.A0F = new HashSet();
        this.A07 = new C84313vy();
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C91044Mv c91044Mv, C84313vy c84313vy, InterfaceC93214Yh interfaceC93214Yh) {
        boolean z;
        boolean z2;
        if (interfaceC93214Yh != null) {
            if (c91044Mv.A0R == 8 || (c91044Mv instanceof C125625vi) || (c91044Mv instanceof C125635vj)) {
                c84313vy.A04 = 0;
                c84313vy.A03 = 0;
                return;
            }
            Integer[] numArr = c91044Mv.A11;
            Integer num = numArr[0];
            c84313vy.A06 = num;
            Integer num2 = numArr[1];
            c84313vy.A07 = num2;
            int iA07 = c91044Mv.A07();
            c84313vy.A00 = iA07;
            int iA06 = c91044Mv.A06();
            c84313vy.A05 = iA06;
            c84313vy.A09 = false;
            c84313vy.A01 = 0;
            Integer num3 = C0RG.A0C;
            boolean zA1W = C18O.A1W(num, num3);
            boolean zA1W2 = C18O.A1W(num2, num3);
            if (zA1W) {
                z = c91044Mv.A01 > 0.0f;
            }
            if (zA1W2) {
                z2 = c91044Mv.A01 > 0.0f;
            }
            if (zA1W && c91044Mv.A0V(0) && c91044Mv.A0H == 0 && !z) {
                num = C0RG.A01;
                c84313vy.A06 = num;
                if (zA1W2 && c91044Mv.A0G == 0) {
                    num = C0RG.A00;
                    c84313vy.A06 = num;
                }
                zA1W = false;
            }
            if (zA1W2 && c91044Mv.A0V(1) && c91044Mv.A0G == 0 && !z2) {
                num2 = C0RG.A01;
                c84313vy.A07 = num2;
                if (zA1W && c91044Mv.A0H == 0) {
                    num2 = C0RG.A00;
                    c84313vy.A07 = num2;
                }
                zA1W2 = false;
            }
            if (c91044Mv.A0T()) {
                num = C0RG.A00;
                c84313vy.A06 = num;
                zA1W = false;
            }
            if (c91044Mv.A0U()) {
                num2 = C0RG.A00;
                c84313vy.A07 = num2;
                zA1W2 = false;
            }
            if (z) {
                if (c91044Mv.A0x[0] == 4) {
                    num = C0RG.A00;
                    c84313vy.A06 = num;
                } else if (!zA1W2) {
                    num = C0RG.A00;
                    if (num2 != num) {
                        c84313vy.A06 = C0RG.A01;
                        interfaceC93214Yh.Bjq(c91044Mv, c84313vy);
                        iA06 = c84313vy.A03;
                    }
                    c84313vy.A06 = num;
                    iA07 = (int) (c91044Mv.A01 * iA06);
                    c84313vy.A00 = iA07;
                }
            }
            if (z2) {
                if (c91044Mv.A0x[1] == 4) {
                    c84313vy.A07 = C0RG.A00;
                } else if (!zA1W) {
                    Integer num4 = C0RG.A00;
                    if (num != num4) {
                        c84313vy.A07 = C0RG.A01;
                        interfaceC93214Yh.Bjq(c91044Mv, c84313vy);
                        iA07 = c84313vy.A04;
                    }
                    c84313vy.A07 = num4;
                    c84313vy.A05 = (int) (c91044Mv.A09 == -1 ? iA07 / c91044Mv.A01 : c91044Mv.A01 * iA07);
                }
            }
            interfaceC93214Yh.Bjq(c91044Mv, c84313vy);
            c91044Mv.A0F(c84313vy.A04);
            c91044Mv.A0E(c84313vy.A03);
            c91044Mv.A0p = c84313vy.A08;
            int i = c84313vy.A02;
            c91044Mv.A08 = i;
            c91044Mv.A0p = C18O.A1T(i);
            c84313vy.A01 = 0;
        }
    }

    public static boolean A01(ConstraintLayout constraintLayout) {
        constraintLayout.A06 = new SparseArray();
        constraintLayout.A0C = new ArrayList(4);
        constraintLayout.A08 = new C84273vu();
        constraintLayout.A04 = 0;
        return false;
    }

    public static boolean A02(Integer num, Integer num2, Integer num3, Integer num4) {
        Integer num5;
        Integer num6;
        Integer num7 = C0RG.A00;
        return (num3 == num7 || num3 == (num6 = C0RG.A01) || (num3 == C0RG.A0N && num != num6)) || (num4 == num7 || num4 == (num5 = C0RG.A01) || (num4 == C0RG.A0N && num2 != num5));
    }

    @Override // p000X.AbstractC91034Mu, p000X.C91044Mv
    public void A0C() {
        this.A06.A0B();
        this.A02 = 0;
        this.A03 = 0;
        super.A0C();
    }

    @Override // p000X.C91044Mv
    public void A0O(boolean z, boolean z2) {
        super.A0O(z, z2);
        int size = ((AbstractC91034Mu) this).A00.size();
        for (int i = 0; i < size; i++) {
            ((C91044Mv) ((AbstractC91034Mu) this).A00.get(i)).A0O(z, z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1015:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:1213:0x0896 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1328:0x08d1 A[EDGE_INSN: B:1328:0x08d1->B:1228:0x08d1 BREAK  A[LOOP:30: B:1050:0x0598->B:1330:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:842:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x0292  */
    @Override // p000X.AbstractC91034Mu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        Integer num;
        int iA00;
        int iA002;
        C4T7 c4t7;
        C4T7 c4t72;
        C91044Mv c91044Mv;
        ArrayList arrayList;
        int iA06;
        int iA07;
        this.A0V = 0;
        this.A0W = 0;
        this.A0I = false;
        this.A0G = false;
        int size = ((AbstractC91034Mu) this).A00.size();
        int iMax = Math.max(0, A07());
        int iMax2 = Math.max(0, A06());
        Integer[] numArr = this.A11;
        Integer num2 = numArr[1];
        Integer num3 = numArr[0];
        if (this.A04 == 0 && (this.A01 & 1) == 1) {
            InterfaceC93214Yh interfaceC93214Yh = this.A08;
            AbstractC125645vk.A00 = 0;
            AbstractC125645vk.A01 = 0;
            A0D();
            ArrayList arrayList2 = ((AbstractC91034Mu) this).A00;
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((C91044Mv) arrayList2.get(i2)).A0D();
            }
            boolean z5 = this.A0H;
            Integer num4 = C0RG.A00;
            if (num3 == num4) {
                A0G(0, A07());
            } else {
                C84293vw c84293vw = this.A0e;
                c84293vw.A00 = 0;
                c84293vw.A06 = true;
                this.A0V = 0;
            }
            boolean z6 = false;
            boolean z7 = false;
            for (int i3 = 0; i3 < size2; i3++) {
                C91044Mv c91044Mv2 = (C91044Mv) arrayList2.get(i3);
                if (c91044Mv2 instanceof C125625vi) {
                    C125625vi c125625vi = (C125625vi) c91044Mv2;
                    if (c125625vi.A01 == 1) {
                        if (c125625vi.A02 != -1) {
                            iA07 = c125625vi.A02;
                        } else if (c125625vi.A03 == -1 || !A0T()) {
                            if (A0T()) {
                                iA07 = (int) ((c125625vi.A00 * A07()) + 0.5f);
                            }
                            z6 = true;
                        } else {
                            iA07 = A07() - c125625vi.A03;
                        }
                        C84293vw c84293vw2 = c125625vi.A04;
                        c84293vw2.A00 = iA07;
                        c84293vw2.A06 = true;
                        c125625vi.A05 = true;
                        z6 = true;
                    }
                } else if ((c91044Mv2 instanceof C125635vj) && ((C125635vj) c91044Mv2).A0X() == 0) {
                    z7 = true;
                }
            }
            if (z6) {
                for (int i4 = 0; i4 < size2; i4++) {
                    C91044Mv c91044Mv3 = (C91044Mv) arrayList2.get(i4);
                    if (c91044Mv3 instanceof C125625vi) {
                        C125625vi c125625vi2 = (C125625vi) c91044Mv3;
                        if (c125625vi2.A01 == 1) {
                            AbstractC125645vk.A05(c125625vi2, interfaceC93214Yh, 0, z5);
                        }
                    }
                }
            }
            AbstractC125645vk.A05(this, interfaceC93214Yh, 0, z5);
            if (z7) {
                for (int i5 = 0; i5 < size2; i5++) {
                    C91044Mv c91044Mv4 = (C91044Mv) arrayList2.get(i5);
                    if (c91044Mv4 instanceof C125635vj) {
                        C125635vj c125635vj = (C125635vj) c91044Mv4;
                        if (c125635vj.A0X() == 0 && c125635vj.A0Y()) {
                            AbstractC125645vk.A05(c125635vj, interfaceC93214Yh, 1, z5);
                        }
                    }
                }
            }
            if (num2 == num4) {
                A0H(0, A06());
            } else {
                C84293vw c84293vw3 = this.A0g;
                c84293vw3.A00 = 0;
                c84293vw3.A06 = true;
                this.A0W = 0;
            }
            boolean z8 = false;
            boolean z9 = false;
            for (int i6 = 0; i6 < size2; i6++) {
                C91044Mv c91044Mv5 = (C91044Mv) arrayList2.get(i6);
                if (c91044Mv5 instanceof C125625vi) {
                    C125625vi c125625vi3 = (C125625vi) c91044Mv5;
                    if (c125625vi3.A01 == 0) {
                        if (c125625vi3.A02 != -1) {
                            iA06 = c125625vi3.A02;
                        } else if (c125625vi3.A03 == -1 || !A0U()) {
                            if (A0U()) {
                                iA06 = (int) ((c125625vi3.A00 * A06()) + 0.5f);
                            }
                            z8 = true;
                        } else {
                            iA06 = A06() - c125625vi3.A03;
                        }
                        C84293vw c84293vw4 = c125625vi3.A04;
                        c84293vw4.A00 = iA06;
                        c84293vw4.A06 = true;
                        c125625vi3.A05 = true;
                        z8 = true;
                    }
                } else if ((c91044Mv5 instanceof C125635vj) && ((C125635vj) c91044Mv5).A0X() == 1) {
                    z9 = true;
                }
            }
            if (z8) {
                for (int i7 = 0; i7 < size2; i7++) {
                    C91044Mv c91044Mv6 = (C91044Mv) arrayList2.get(i7);
                    if (c91044Mv6 instanceof C125625vi) {
                        C125625vi c125625vi4 = (C125625vi) c91044Mv6;
                        if (c125625vi4.A01 == 0) {
                            AbstractC125645vk.A03(c125625vi4, interfaceC93214Yh, 1);
                        }
                    }
                }
            }
            AbstractC125645vk.A03(this, interfaceC93214Yh, 0);
            if (z9) {
                for (int i8 = 0; i8 < size2; i8++) {
                    C91044Mv c91044Mv7 = (C91044Mv) arrayList2.get(i8);
                    if (c91044Mv7 instanceof C125635vj) {
                        C125635vj c125635vj2 = (C125635vj) c91044Mv7;
                        if (c125635vj2.A0X() == 1 && c125635vj2.A0Y()) {
                            AbstractC125645vk.A03(c125635vj2, interfaceC93214Yh, 1);
                        }
                    }
                }
            }
            for (int i9 = 0; i9 < size2; i9++) {
                C91044Mv c91044Mv8 = (C91044Mv) arrayList2.get(i9);
                if (c91044Mv8.A0S() && AbstractC125645vk.A07(c91044Mv8)) {
                    A00(c91044Mv8, AbstractC125645vk.A02, interfaceC93214Yh);
                    if (!(c91044Mv8 instanceof C125625vi)) {
                        AbstractC125645vk.A05(c91044Mv8, interfaceC93214Yh, 0, z5);
                    } else if (((C125625vi) c91044Mv8).A01 != 0) {
                        AbstractC125645vk.A05(c91044Mv8, interfaceC93214Yh, 0, z5);
                    }
                    AbstractC125645vk.A03(c91044Mv8, interfaceC93214Yh, 0);
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                C91044Mv c91044Mv9 = (C91044Mv) ((AbstractC91034Mu) this).A00.get(i10);
                if (c91044Mv9.A0S() && !(c91044Mv9 instanceof C125625vi) && !(c91044Mv9 instanceof C125635vj)) {
                    Integer[] numArr2 = c91044Mv9.A11;
                    Integer num5 = numArr2[0];
                    Integer num6 = numArr2[1];
                    Integer num7 = C0RG.A0C;
                    if (num5 != num7 || c91044Mv9.A0H == 1 || num6 != num7 || c91044Mv9.A0G == 1) {
                        A00(c91044Mv9, new C84313vy(), this.A08);
                    }
                }
            }
        }
        if (size <= 2 || !((num3 == (num = C0RG.A01) || num2 == num) && (this.A01 & 1024) == 1024)) {
            z = false;
        } else {
            InterfaceC93214Yh interfaceC93214Yh2 = this.A08;
            ArrayList arrayList3 = ((AbstractC91034Mu) this).A00;
            int size3 = arrayList3.size();
            int i11 = 0;
            while (true) {
                if (i11 < size3) {
                    C91044Mv c91044Mv10 = (C91044Mv) arrayList3.get(i11);
                    Integer num8 = numArr[0];
                    Integer num9 = numArr[1];
                    Integer[] numArr3 = c91044Mv10.A11;
                    i11++;
                    if (!A02(num8, num9, numArr3[0], numArr3[1])) {
                        break;
                    }
                } else {
                    ArrayList arrayListA0q = null;
                    ArrayList arrayListA0q2 = null;
                    ArrayList arrayListA0q3 = null;
                    ArrayList arrayListA0q4 = null;
                    ArrayList arrayListA0q5 = null;
                    ArrayList arrayListA0t = null;
                    for (int i12 = 0; i12 < size3; i12++) {
                        C91044Mv c91044Mv11 = (C91044Mv) arrayList3.get(i12);
                        Integer num10 = numArr[0];
                        Integer num11 = numArr[1];
                        Integer[] numArr4 = c91044Mv11.A11;
                        if (!A02(num10, num11, numArr4[0], numArr4[1])) {
                            A00(c91044Mv11, this.A07, interfaceC93214Yh2);
                        }
                        boolean z10 = c91044Mv11 instanceof C125625vi;
                        if (z10) {
                            C125625vi c125625vi5 = (C125625vi) c91044Mv11;
                            int i13 = c125625vi5.A01;
                            if (i13 == 0) {
                                arrayListA0q3 = C18O.A0q(arrayListA0q3);
                                arrayList = arrayListA0q3;
                            } else if (i13 == 1) {
                                arrayListA0q = C18O.A0q(arrayListA0q);
                                arrayList = arrayListA0q;
                            }
                            arrayList.add(c125625vi5);
                        }
                        if (c91044Mv11 instanceof C4OE) {
                            C91044Mv c91044Mv12 = c91044Mv11;
                            if (c91044Mv11 instanceof C125635vj) {
                                C125635vj c125635vj3 = (C125635vj) c91044Mv12;
                                int iA0X = c125635vj3.A0X();
                                c91044Mv = c125635vj3;
                                if (iA0X == 0) {
                                    arrayListA0q2 = C18O.A0q(arrayListA0q2);
                                    arrayListA0q2.add(c125635vj3);
                                } else if (iA0X == 1) {
                                }
                            } else {
                                arrayListA0q2 = C18O.A0q(arrayListA0q2);
                                arrayListA0q2.add(c91044Mv11);
                                c91044Mv = c91044Mv12;
                            }
                            arrayListA0q4 = C18O.A0q(arrayListA0q4);
                            arrayListA0q4.add(c91044Mv);
                        }
                        if (c91044Mv11.A0e.A04 == null && c91044Mv11.A0f.A04 == null && !z10 && !(c91044Mv11 instanceof C125635vj)) {
                            arrayListA0q5 = C18O.A0q(arrayListA0q5);
                            arrayListA0q5.add(c91044Mv11);
                        }
                        if (c91044Mv11.A0g.A04 == null && c91044Mv11.A0a.A04 == null && c91044Mv11.A0Z.A04 == null && !z10 && !(c91044Mv11 instanceof C125635vj)) {
                            if (arrayListA0t == null) {
                                arrayListA0t = AnonymousClass001.A0t();
                            }
                            arrayListA0t.add(c91044Mv11);
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    if (arrayListA0q != null) {
                        Iterator it = arrayListA0q.iterator();
                        while (it.hasNext()) {
                            C4TA.A00((C91044Mv) it.next(), null, arrayListA0t2, 0);
                        }
                    }
                    if (arrayListA0q2 != null) {
                        Iterator it2 = arrayListA0q2.iterator();
                        while (it2.hasNext()) {
                            C4OE c4oe = (C4OE) it2.next();
                            C4T7 c4t7A00 = C4TA.A00(c4oe, null, arrayListA0t2, 0);
                            c4oe.A0W(c4t7A00, arrayListA0t2, 0);
                            c4t7A00.A02(arrayListA0t2);
                        }
                    }
                    HashSet hashSet = A0A(num).A05;
                    if (hashSet != null) {
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it3, 0);
                        }
                    }
                    HashSet hashSet2 = A0A(C0RG.A0N).A05;
                    if (hashSet2 != null) {
                        Iterator it4 = hashSet2.iterator();
                        while (it4.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it4, 0);
                        }
                    }
                    Integer num12 = C0RG.A0u;
                    HashSet hashSet3 = A0A(num12).A05;
                    if (hashSet3 != null) {
                        Iterator it5 = hashSet3.iterator();
                        while (it5.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it5, 0);
                        }
                    }
                    if (arrayListA0q5 != null) {
                        Iterator it6 = arrayListA0q5.iterator();
                        while (it6.hasNext()) {
                            C4TA.A00((C91044Mv) it6.next(), null, arrayListA0t2, 0);
                        }
                    }
                    if (arrayListA0q3 != null) {
                        Iterator it7 = arrayListA0q3.iterator();
                        while (it7.hasNext()) {
                            C4TA.A00((C91044Mv) it7.next(), null, arrayListA0t2, 1);
                        }
                    }
                    if (arrayListA0q4 != null) {
                        Iterator it8 = arrayListA0q4.iterator();
                        while (it8.hasNext()) {
                            C4OE c4oe2 = (C4OE) it8.next();
                            C4T7 c4t7A002 = C4TA.A00(c4oe2, null, arrayListA0t2, 1);
                            c4oe2.A0W(c4t7A002, arrayListA0t2, 1);
                            c4t7A002.A02(arrayListA0t2);
                        }
                    }
                    Integer num13 = C0RG.A0C;
                    HashSet hashSet4 = A0A(num13).A05;
                    if (hashSet4 != null) {
                        Iterator it9 = hashSet4.iterator();
                        while (it9.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it9, 1);
                        }
                    }
                    HashSet hashSet5 = A0A(C0RG.A0j).A05;
                    if (hashSet5 != null) {
                        Iterator it10 = hashSet5.iterator();
                        while (it10.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it10, 1);
                        }
                    }
                    HashSet hashSet6 = A0A(C0RG.A0Y).A05;
                    if (hashSet6 != null) {
                        Iterator it11 = hashSet6.iterator();
                        while (it11.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it11, 1);
                        }
                    }
                    HashSet hashSet7 = A0A(num12).A05;
                    if (hashSet7 != null) {
                        Iterator it12 = hashSet7.iterator();
                        while (it12.hasNext()) {
                            C84293vw.A00(null, arrayListA0t2, it12, 1);
                        }
                    }
                    if (arrayListA0t != null) {
                        Iterator it13 = arrayListA0t.iterator();
                        while (it13.hasNext()) {
                            C4TA.A00((C91044Mv) it13.next(), null, arrayListA0t2, 1);
                        }
                    }
                    for (int i14 = 0; i14 < size3; i14++) {
                        C91044Mv c91044Mv13 = (C91044Mv) arrayList3.get(i14);
                        Integer[] numArr5 = c91044Mv13.A11;
                        if (numArr5[0] == num13 && numArr5[1] == num13) {
                            int i15 = c91044Mv13.A07;
                            int size4 = arrayListA0t2.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size4) {
                                    c4t7 = null;
                                    break;
                                }
                                c4t7 = (C4T7) arrayListA0t2.get(i16);
                                if (i15 == c4t7.A00) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            int i17 = c91044Mv13.A0X;
                            int size5 = arrayListA0t2.size();
                            int i18 = 0;
                            while (true) {
                                if (i18 >= size5) {
                                    c4t72 = null;
                                    break;
                                }
                                c4t72 = (C4T7) arrayListA0t2.get(i18);
                                if (i17 == c4t72.A00) {
                                    break;
                                } else {
                                    i18++;
                                }
                            }
                            if (c4t7 != null && c4t72 != null) {
                                c4t7.A01(c4t72, 0);
                                c4t72.A02 = 2;
                                arrayListA0t2.remove(c4t7);
                            }
                        }
                    }
                    if (arrayListA0t2.size() <= 1) {
                        break;
                    }
                    if (numArr[0] == num) {
                        Iterator it14 = arrayListA0t2.iterator();
                        C4T7 c4t73 = null;
                        int i19 = 0;
                        while (it14.hasNext()) {
                            C4T7 c4t74 = (C4T7) it14.next();
                            if (c4t74.A02 != 1 && (iA002 = c4t74.A00(this.A06, 0)) > i19) {
                                c4t73 = c4t74;
                                i19 = iA002;
                            }
                        }
                        if (c4t73 != null) {
                            numArr[0] = C0RG.A00;
                            A0F(i19);
                        } else {
                            c4t73 = null;
                        }
                        if (numArr[1] == num) {
                            Iterator it15 = arrayListA0t2.iterator();
                            C4T7 c4t75 = null;
                            int i20 = 0;
                            while (it15.hasNext()) {
                                C4T7 c4t76 = (C4T7) it15.next();
                                if (c4t76.A02 != 0 && (iA00 = c4t76.A00(this.A06, 1)) > i20) {
                                    c4t75 = c4t76;
                                    i20 = iA00;
                                }
                            }
                            if (c4t75 != null) {
                                numArr[1] = C0RG.A00;
                                A0E(i20);
                            } else {
                                c4t75 = null;
                            }
                            if (c4t73 != null || c4t75 != null) {
                                if (num3 == num) {
                                    int iA072 = A07();
                                    if (iMax >= iA072 || iMax <= 0) {
                                        iMax = iA072;
                                    } else {
                                        A0F(iMax);
                                        this.A0I = true;
                                    }
                                }
                                if (num2 == num) {
                                    int iA062 = A06();
                                    if (iMax2 >= iA062 || iMax2 <= 0) {
                                        iMax2 = iA062;
                                    } else {
                                        A0E(iMax2);
                                        this.A0G = true;
                                    }
                                }
                                z = true;
                            }
                        }
                    }
                }
            }
            z = false;
        }
        int i21 = this.A01;
        if ((i21 & 64) != 64) {
            z2 = (i21 & 128) == 128;
        }
        C84333w0 c84333w0 = this.A06;
        c84333w0.A05 = false;
        if (i21 != 0 && z2) {
            c84333w0.A05 = true;
        }
        ArrayList arrayList4 = ((AbstractC91034Mu) this).A00;
        Integer num14 = numArr[0];
        Integer num15 = C0RG.A01;
        if (num14 != num15) {
            z3 = numArr[1] == num15;
        }
        this.A00 = 0;
        this.A05 = 0;
        for (int i22 = 0; i22 < size; i22++) {
            C91044Mv c91044Mv14 = (C91044Mv) ((AbstractC91034Mu) this).A00.get(i22);
            if (c91044Mv14 instanceof AbstractC91034Mu) {
                ((AbstractC91034Mu) c91044Mv14).A0W();
            }
        }
        boolean z11 = (this.A01 & 64) == 64;
        int i23 = 0;
        boolean z12 = true;
        do {
            i23++;
            try {
                c84333w0.A0B();
                this.A00 = 0;
                this.A05 = 0;
                A0J(c84333w0);
                for (int i24 = 0; i24 < size; i24++) {
                    ((C91044Mv) ((AbstractC91034Mu) this).A00.get(i24)).A0J(c84333w0);
                }
                boolean z13 = (this.A01 & 64) == 64;
                A0L(c84333w0, z13);
                ArrayList arrayList5 = ((AbstractC91034Mu) this).A00;
                int size6 = arrayList5.size();
                boolean z14 = false;
                for (int i25 = 0; i25 < size6; i25++) {
                    C91044Mv c91044Mv15 = (C91044Mv) arrayList5.get(i25);
                    boolean[] zArr = c91044Mv15.A13;
                    zArr[0] = false;
                    zArr[1] = false;
                    if (c91044Mv15 instanceof C125635vj) {
                        z14 = true;
                    }
                }
                if (z14) {
                    for (int i26 = 0; i26 < size6; i26++) {
                        C91044Mv c91044Mv16 = (C91044Mv) arrayList5.get(i26);
                        if (c91044Mv16 instanceof C125635vj) {
                            C125635vj c125635vj4 = (C125635vj) c91044Mv16;
                            for (int i27 = 0; i27 < ((C4OE) c125635vj4).A00; i27++) {
                                C91044Mv c91044Mv17 = ((C4OE) c125635vj4).A01[i27];
                                if (c125635vj4.A02 || c91044Mv17.A0P()) {
                                    int i28 = c125635vj4.A00;
                                    if (i28 == 0 || i28 == 1) {
                                        c91044Mv17.A13[0] = true;
                                    } else if (i28 == 2 || i28 == 3) {
                                        c91044Mv17.A13[1] = true;
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet8 = this.A0F;
                hashSet8.clear();
                for (int i29 = 0; i29 < size6; i29++) {
                    C91044Mv c91044Mv18 = (C91044Mv) ((AbstractC91034Mu) this).A00.get(i29);
                    if (c91044Mv18 instanceof C125625vi) {
                        c91044Mv18.A0L(c84333w0, z13);
                    }
                }
                while (hashSet8.size() > 0) {
                    int size7 = hashSet8.size();
                    Iterator it16 = hashSet8.iterator();
                    if (it16.hasNext()) {
                        it16.next();
                        throw AnonymousClass001.A0R("contains");
                    }
                    if (size7 == hashSet8.size()) {
                        Iterator it17 = hashSet8.iterator();
                        while (it17.hasNext()) {
                            ((C91044Mv) it17.next()).A0L(c84333w0, z13);
                        }
                        hashSet8.clear();
                    }
                }
                if (C84333w0.A0H) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    for (int i30 = 0; i30 < size6; i30++) {
                        C91044Mv c91044Mv19 = (C91044Mv) ((AbstractC91034Mu) this).A00.get(i30);
                        if (!(c91044Mv19 instanceof C125625vi)) {
                            hashSetA0x.add(c91044Mv19);
                        }
                    }
                    A0K(c84333w0, this, hashSetA0x, numArr[0] == num15 ? 0 : 1, false);
                    Iterator it18 = hashSetA0x.iterator();
                    while (it18.hasNext()) {
                        C91044Mv c91044Mv20 = (C91044Mv) it18.next();
                        AbstractC125655vl.A00(c84333w0, c91044Mv20, this);
                        c91044Mv20.A0L(c84333w0, z13);
                    }
                } else {
                    for (int i31 = 0; i31 < size6; i31++) {
                        C91044Mv c91044Mv21 = (C91044Mv) ((AbstractC91034Mu) this).A00.get(i31);
                        if (c91044Mv21 instanceof C84273vu) {
                            Integer[] numArr6 = c91044Mv21.A11;
                            Integer num16 = numArr6[0];
                            Integer num17 = numArr6[1];
                            if (num16 == num15) {
                                numArr6[0] = C0RG.A00;
                            }
                            if (num17 == num15) {
                                numArr6[1] = C0RG.A00;
                            }
                            c91044Mv21.A0L(c84333w0, z13);
                            if (num16 == num15) {
                                numArr6[0] = num16;
                            }
                            if (num17 == num15) {
                                numArr6[1] = num17;
                            }
                        } else {
                            AbstractC125655vl.A00(c84333w0, c91044Mv21, this);
                            if (!(c91044Mv21 instanceof C125625vi)) {
                                c91044Mv21.A0L(c84333w0, z13);
                            }
                        }
                    }
                }
                if (this.A00 > 0) {
                    C4NZ.A00(c84333w0, this, null, 0);
                }
                if (this.A05 > 0) {
                    C4NZ.A00(c84333w0, this, null, 1);
                }
                WeakReference weakReference = this.A0E;
                if (weakReference != null && weakReference.get() != null) {
                    c84333w0.A0F(c84333w0.A09((C84293vw) weakReference.get()), c84333w0.A09(this.A0g), 0, 5);
                    this.A0E = null;
                }
                WeakReference weakReference2 = this.A0D;
                if (weakReference2 != null && weakReference2.get() != null) {
                    c84333w0.A0F(c84333w0.A09(this.A0a), c84333w0.A09((C84293vw) weakReference2.get()), 0, 5);
                    this.A0D = null;
                }
                WeakReference weakReference3 = this.A0C;
                if (weakReference3 != null && weakReference3.get() != null) {
                    c84333w0.A0F(c84333w0.A09((C84293vw) weakReference3.get()), c84333w0.A09(this.A0e), 0, 5);
                    this.A0C = null;
                }
                WeakReference weakReference4 = this.A0B;
                if (weakReference4 != null && weakReference4.get() != null) {
                    c84333w0.A0F(c84333w0.A09(this.A0f), c84333w0.A09((C84293vw) weakReference4.get()), 0, 5);
                    this.A0B = null;
                }
                c84333w0.A0A();
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println(AnonymousClass001.A0Z(e, "EXCEPTION : ", AnonymousClass001.A0k()));
                if (!z12) {
                    A0N(z11);
                    for (int i32 = 0; i32 < size; i32++) {
                        ((C91044Mv) ((AbstractC91034Mu) this).A00.get(i32)).A0N(z11);
                    }
                    z4 = false;
                }
            }
            AbstractC125655vl.A00[2] = false;
            boolean z15 = (this.A01 & 64) == 64;
            A0N(z15);
            ArrayList arrayList6 = ((AbstractC91034Mu) this).A00;
            int size8 = arrayList6.size();
            z4 = false;
            for (int i33 = 0; i33 < size8; i33++) {
                C91044Mv c91044Mv22 = (C91044Mv) arrayList6.get(i33);
                c91044Mv22.A0N(z15);
                if (c91044Mv22.A0T != -1 || c91044Mv22.A0B != -1) {
                    z4 = true;
                }
            }
            if (z3 && i23 < 8 && AbstractC125655vl.A00[2]) {
                int iMax3 = 0;
                int iMax4 = 0;
                for (int i34 = 0; i34 < size; i34++) {
                    C91044Mv c91044Mv23 = (C91044Mv) ((AbstractC91034Mu) this).A00.get(i34);
                    iMax4 = Math.max(iMax4, c91044Mv23.A0V + c91044Mv23.A07());
                    iMax3 = Math.max(iMax3, c91044Mv23.A0W + c91044Mv23.A06());
                }
                int iMax5 = Math.max(this.A0N, iMax4);
                int iMax6 = Math.max(this.A0M, iMax3);
                if (num3 == num15 && A07() < iMax5) {
                    A0F(iMax5);
                    numArr[0] = num15;
                    z = true;
                    z4 = true;
                }
                if (num2 == num15 && A06() < iMax6) {
                    A0E(iMax6);
                    numArr[1] = num15;
                    z = true;
                    z4 = true;
                }
            }
            int i35 = this.A0N;
            int iA073 = A07();
            int iMax7 = Math.max(i35, iA073);
            if (iMax7 > iA073) {
                A0F(iMax7);
                numArr[0] = C0RG.A00;
                z = true;
                z4 = true;
            }
            int i36 = this.A0M;
            int iA063 = A06();
            int iMax8 = Math.max(i36, iA063);
            if (iMax8 <= iA063) {
                z12 = true;
                if (!z) {
                    if (numArr[0] == num15 && iMax > 0 && A07() > iMax) {
                        this.A0I = true;
                        numArr[0] = C0RG.A00;
                        A0F(iMax);
                        z = true;
                        z4 = true;
                    }
                    if (numArr[1] == num15 && iMax2 > 0 && iA063 > iMax2) {
                        this.A0G = true;
                        numArr[1] = C0RG.A00;
                        A0E(iMax2);
                        i = 8;
                        z = true;
                    }
                }
                if (i23 <= i) {
                    break;
                }
            } else {
                A0E(iMax8);
                numArr[1] = C0RG.A00;
                z = true;
                z4 = true;
            }
            z12 = z4;
            i = 8;
            if (i23 <= i) {
            }
        } while (z12);
        ((AbstractC91034Mu) this).A00 = arrayList4;
        if (z) {
            numArr[0] = num3;
            numArr[1] = num2;
        }
        A0I(c84333w0.A0F);
    }

    public boolean A0X(int i, boolean z) {
        Integer num;
        C4OG c4og;
        int i2;
        boolean z2;
        Integer num2;
        Integer num3;
        C84323vz c84323vz = this.A0A;
        boolean z3 = true;
        boolean z4 = z & true;
        C84273vu c84273vu = c84323vz.A01;
        Integer[] numArr = c84273vu.A11;
        Integer num4 = numArr[0];
        Integer num5 = numArr[1];
        int iA08 = c84273vu.A08();
        int iA09 = c84273vu.A09();
        if (z4 && (num4 == (num3 = C0RG.A01) || num5 == num3)) {
            Iterator it = c84323vz.A06.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AbstractC92694Vo abstractC92694Vo = (AbstractC92694Vo) it.next();
                if (abstractC92694Vo.A01 == i && !abstractC92694Vo.A0G()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && num4 == num3) {
                    c84273vu.A11[0] = C0RG.A00;
                    c84273vu.A0F(C84323vz.A00(c84273vu, c84323vz, 0));
                    c84273vu.A0k.A05.A02(c84273vu.A07());
                }
                num2 = c84273vu.A11[0];
                if (num2 != C0RG.A00) {
                }
                int iA07 = c84273vu.A07() + iA08;
                c84273vu.A0k.A03.A02(iA07);
                c4og = c84273vu.A0k.A05;
                i2 = iA07 - iA08;
                c4og.A02(i2);
                z2 = true;
            } else {
                if (z4 && num5 == num3) {
                    c84273vu.A11[1] = C0RG.A00;
                    c84273vu.A0E(C84323vz.A00(c84273vu, c84323vz, 1));
                    c84273vu.A0l.A05.A02(c84273vu.A06());
                }
                num = c84273vu.A11[1];
                if (num != C0RG.A00) {
                }
                int iA06 = c84273vu.A06() + iA09;
                c84273vu.A0l.A03.A02(iA06);
                c4og = c84273vu.A0l.A05;
                i2 = iA06 - iA09;
                c4og.A02(i2);
                z2 = true;
            }
        } else if (i == 0) {
            num2 = c84273vu.A11[0];
            if (num2 != C0RG.A00 || num2 == C0RG.A0N) {
                int iA072 = c84273vu.A07() + iA08;
                c84273vu.A0k.A03.A02(iA072);
                c4og = c84273vu.A0k.A05;
                i2 = iA072 - iA08;
                c4og.A02(i2);
                z2 = true;
            }
            z2 = false;
        } else {
            num = c84273vu.A11[1];
            if (num != C0RG.A00 || num == C0RG.A0N) {
                int iA062 = c84273vu.A06() + iA09;
                c84273vu.A0l.A03.A02(iA062);
                c4og = c84273vu.A0l.A05;
                i2 = iA062 - iA09;
                c4og.A02(i2);
                z2 = true;
            }
            z2 = false;
        }
        C84323vz.A04(c84323vz);
        ArrayList arrayList = c84323vz.A06;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC92694Vo abstractC92694Vo2 = (AbstractC92694Vo) it2.next();
            if (abstractC92694Vo2.A01 == i && (abstractC92694Vo2.A02 != c84273vu || abstractC92694Vo2.A09)) {
                abstractC92694Vo2.A0C();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC92694Vo abstractC92694Vo3 = (AbstractC92694Vo) it3.next();
            if (abstractC92694Vo3.A01 == i && (z2 || abstractC92694Vo3.A02 != c84273vu)) {
                if (!abstractC92694Vo3.A04.A0B || !abstractC92694Vo3.A03.A0B || (!(abstractC92694Vo3 instanceof C4OK) && !abstractC92694Vo3.A05.A0B)) {
                    z3 = false;
                    break;
                }
            }
        }
        Integer[] numArr2 = c84273vu.A11;
        numArr2[0] = num4;
        numArr2[1] = num5;
        return z3;
    }
}
