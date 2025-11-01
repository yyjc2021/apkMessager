package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class IXM extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A01;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "item")
    public List A02;

    public IXM() {
        super("FB4ACustomPivotLinkSectionImpl");
        this.A02 = Collections.emptyList();
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C40334JAd c40334JAd = this.A01;
        List list = this.A02;
        boolean zA0V = C24750yX.A0V(c44101wk, c40334JAd);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC88894Cm abstractC88894CmACd = ((AbstractC37931I1b) it.next()).ACd(c40334JAd);
                if (abstractC88894CmACd != null) {
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                    c51502PvA00.A04(abstractC88894CmACd);
                    c51502PvA00.A01.A02 = Boolean.valueOf(zA0V);
                    ((C4DK) c51502PvA00).A00.A0B = zA0V;
                    c45131yYA0W.A01(c51502PvA00.A01());
                }
            }
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L38;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXM ixm = (IXM) abstractC874845h;
                C40334JAd c40334JAd = this.A01;
                C40334JAd c40334JAd2 = ixm.A01;
                if (c40334JAd == null) {
                    if (c40334JAd2 != null) {
                        return false;
                    }
                }
                List list = this.A02;
                List list2 = ixm.A02;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                if (this.A00 != ixm.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
