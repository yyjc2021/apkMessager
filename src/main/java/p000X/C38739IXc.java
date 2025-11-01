package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IXc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38739IXc extends AbstractC874845h {
    public JO6 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38739IXc() {
        super("NTTypeaheadResultsSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0S(AbstractC874845h abstractC874845h) {
        return ((C38739IXc) abstractC874845h).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        IX0 ix0 = (IX0) abstractC64162vT;
        IX0 ix02 = (IX0) abstractC64162vT2;
        ix02.A02 = ix0.A02;
        ix02.A03 = ix0.A03;
        ix02.A00 = ix0.A00;
        ix02.A01 = ix0.A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Y(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        ((C38739IXc) abstractC874845h2).A00 = ((C38739IXc) abstractC874845h).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0Z(C44101wk c44101wk) {
        String strA03;
        IX0 ix0 = (IX0) this.A03;
        JO6 jo6 = this.A00;
        L02 l02 = this.A01;
        KET ket = ix0.A00;
        L02 l02B0l = l02.B0l(57);
        if (l02B0l == null || (strA03 = L02.A03(l02B0l)) == null) {
            return;
        }
        jo6.A00.put(strA03, ket);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        IX0 ix0 = (IX0) this.A03;
        C118825ig c118825ig = this.A02;
        List listEmptyList = Collections.emptyList();
        C40444JEn c40444JEn = (C40444JEn) AbstractC42032JuC.A01(c118825ig).A02.A02.get();
        KET ket = new KET();
        ket.A02 = true;
        ket.A03 = false;
        ket.A00 = c44101wk;
        ket.A01 = c40444JEn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ix0.A02 = true;
        ix0.A03 = false;
        ix0.A01 = listEmptyList;
        ix0.A00 = ket;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0b(C44101wk c44101wk) {
        this.A00 = (JO6) C28231Dh.A01(c44101wk.A0C, 115250);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        List list;
        int i;
        int size;
        C1GB c1gbA01;
        IXJ ixj;
        C45131yY c45131yY;
        IX0 ix0 = (IX0) this.A03;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        boolean z = ix0.A02;
        boolean z2 = ix0.A03;
        List list2 = ix0.A01;
        KET ket = ix0.A00;
        KER ker = (KER) C28231Dh.A01(c44101wk.A0C, 115319);
        ket.A00 = c44101wk;
        L02 l02B0l = l02.B0l(57);
        if (l02B0l == null) {
            C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            c51502PvA00.A04(C38644ITk.A05(c44101wk));
            c45131yY = c45131yYA0W;
            ixj = c51502PvA00;
        } else if (z) {
            L02 l02B0l2 = l02B0l.B0l(43);
            if (l02B0l2 == null || (c1gbA01 = C36597Ha8.A01(c44101wk, l02B0l2, c118825ig)) == null) {
                IG4 ig4A05 = C38644ITk.A05(c44101wk);
                ig4A05.A0D();
                c1gbA01 = ig4A05.A01;
            }
            C45131yY c45131yYA0W2 = AbstractC22352AkD.A0W();
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            c51502PvA002.A05(c1gbA01);
            c45131yY = c45131yYA0W2;
            ixj = c51502PvA002;
        } else {
            List listAeZ = l02B0l.AeZ(41);
            List listAeZ2 = l02B0l.AeZ(42);
            if (z2) {
                if (listAeZ != null) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
                    arrayListA0v.addAll(listAeZ);
                    list = arrayListA0v;
                } else {
                    list = list2;
                }
                i = l02.getInt(54, 10);
                size = list.size();
                List listSubList = list;
                if (size > i) {
                    listSubList = list.subList(0, i);
                }
                C45131yY c45131yYA0W3 = AbstractC22352AkD.A0W();
                IXJ ixjA00 = C38744IXh.A00(c44101wk);
                C38744IXh c38744IXh = ixjA00.A01;
                c38744IXh.A03 = listSubList;
                BitSet bitSet = ixjA00.A02;
                bitSet.set(1);
                c38744IXh.A02 = c118825ig;
                bitSet.set(0);
                c38744IXh.A00 = ker;
                ((C4DK) ixjA00).A00.A07 = Integer.toString(listSubList.hashCode());
                c45131yY = c45131yYA0W3;
                ixj = ixjA00;
            } else {
                list = listAeZ2;
                if (!list2.isEmpty()) {
                }
                i = l02.getInt(54, 10);
                size = list.size();
                List listSubList2 = list;
                if (size > i) {
                }
                C45131yY c45131yYA0W32 = AbstractC22352AkD.A0W();
                IXJ ixjA002 = C38744IXh.A00(c44101wk);
                C38744IXh c38744IXh2 = ixjA002.A01;
                c38744IXh2.A03 = listSubList2;
                BitSet bitSet2 = ixjA002.A02;
                bitSet2.set(1);
                c38744IXh2.A02 = c118825ig;
                bitSet2.set(0);
                c38744IXh2.A00 = ker;
                ((C4DK) ixjA002).A00.A07 = Integer.toString(listSubList2.hashCode());
                c45131yY = c45131yYA0W32;
                ixj = ixjA002;
            }
        }
        c45131yY.A00(ixj);
        return c45131yY.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new IX0();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new IX0();
        }
        return abstractC874845hA0k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38739IXc c38739IXc = (C38739IXc) abstractC874845h;
                C118825ig c118825ig = this.A02;
                C118825ig c118825ig2 = c38739IXc.A02;
                if (c118825ig == null) {
                    if (c118825ig2 != null) {
                        return false;
                    }
                }
                L02 l02 = this.A01;
                L02 l022 = c38739IXc.A01;
                if (l02 != null) {
                    if (!l02.equals(l022)) {
                        return false;
                    }
                } else if (l022 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
