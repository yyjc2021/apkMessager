package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class IXK extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40771JRq A00;

    public IXK() {
        super("WrapperSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C40771JRq c40771JRq = this.A00;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C37247Hlo c37247Hlo = c40771JRq.A01;
        IXZ ixz = new IXZ();
        ixz.A02 = c40771JRq.A02;
        JU1 ju1 = c40771JRq.A00;
        ixz.A01 = ju1;
        ixz.A00 = c37247Hlo.A0E;
        Preconditions.checkNotNull(ju1);
        ixz.A07 = AbstractC93744aC.A0s(ju1);
        c45131yYA0W.A01(ixz);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C40771JRq c40771JRq = this.A00;
                C40771JRq c40771JRq2 = ((IXK) abstractC874845h).A00;
                if (c40771JRq != null) {
                    if (!c40771JRq.equals(c40771JRq2)) {
                    }
                } else if (c40771JRq2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
