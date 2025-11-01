package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes8.dex */
public final class IXS extends AbstractC874845h {

    @Comparable(type = 13)
    public C52082Sn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    public IXS() {
        super("NTScreenListItemSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0V(C45111yW c45111yW) {
        if (c45111yW != null) {
            this.A00 = (C52082Sn) c45111yW.A01(C52082Sn.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C38739IXc c38739IXc;
        AbstractC874845h abstractC874845h;
        C187058r7 c187058r7;
        List list = this.A02;
        C118825ig c118825ig = this.A01;
        C52082Sn c52082Sn = this.A00;
        KER ker = (KER) C28231Dh.A01(c44101wk.A0C, 115319);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < list.size(); i++) {
            L02 l02A15 = AbstractC36435HSq.A15(list, i);
            if (l02A15.BGX() == 50162 && c52082Sn != null && (c187058r7 = (C187058r7) AbstractC42032JuC.A07(l02A15, c118825ig)) != null) {
                c187058r7.A00 = c52082Sn;
            }
            AbstractC42032JuC.A01(c118825ig);
            C24750yX.A0G(c118825ig, 2);
            int iBGX = l02A15.BGX();
            if (iBGX == 50213) {
                C38739IXc c38739IXc2 = new C38739IXc();
                c38739IXc2.A01 = l02A15;
                c38739IXc2.A02 = AbstractC40439JEi.A00(c118825ig, "typeaheadResultsSection");
                c38739IXc = c38739IXc2;
            } else if (iBGX != 50254) {
                arrayListA0t.add(l02A15);
                if (i == AnonymousClass001.A05(list)) {
                    IXJ ixjA00 = C38744IXh.A00(c44101wk);
                    C38744IXh c38744IXh = ixjA00.A01;
                    c38744IXh.A03 = arrayListA0t;
                    BitSet bitSet = ixjA00.A02;
                    bitSet.set(1);
                    c38744IXh.A02 = c118825ig;
                    bitSet.set(0);
                    c38744IXh.A00 = ker;
                    C4DK.A00(bitSet, ixjA00.A03, 2);
                    abstractC874845h = ixjA00.A01;
                    c45131yYA0W.A01(abstractC874845h);
                }
            } else {
                IXS ixs = new IXS();
                ixs.A02 = L02.A09(l02A15);
                ixs.A01 = c118825ig;
                c38739IXc = ixs;
            }
            IXJ ixjA002 = C38744IXh.A00(c44101wk);
            C38744IXh c38744IXh2 = ixjA002.A01;
            c38744IXh2.A03 = arrayListA0t;
            BitSet bitSet2 = ixjA002.A02;
            bitSet2.set(1);
            c38744IXh2.A02 = c118825ig;
            bitSet2.set(0);
            c38744IXh2.A00 = ker;
            C4DK.A00(bitSet2, ixjA002.A03, 2);
            c45131yYA0W.A01(ixjA002.A01);
            arrayListA0t = AnonymousClass001.A0t();
            abstractC874845h = c38739IXc;
            c45131yYA0W.A01(abstractC874845h);
        }
        return c45131yYA0W.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L42;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXS ixs = (IXS) abstractC874845h;
                C118825ig c118825ig = this.A01;
                C118825ig c118825ig2 = ixs.A01;
                if (c118825ig == null) {
                    if (c118825ig2 != null) {
                        return false;
                    }
                }
                List list = this.A02;
                List list2 = ixs.A02;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                C52082Sn c52082Sn = this.A00;
                C52082Sn c52082Sn2 = ixs.A00;
                if (c52082Sn != null) {
                    if (!c52082Sn.equals(c52082Sn2)) {
                        return false;
                    }
                } else if (c52082Sn2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
