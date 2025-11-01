package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IXT extends AbstractC874845h {

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    public IXT() {
        super("AppointmentDetailSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C1GB c1gb = this.A02;
        C1GB c1gb2 = this.A00;
        C1GB c1gb3 = this.A01;
        C24750yX.A0I(c44101wk, c1gb);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A05(c1gb);
        ((C4DK) c51502PvA00).A00.A07 = "header";
        c45131yYA0W.A00(c51502PvA00);
        if (c1gb2 != null) {
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            c51502PvA002.A05(c1gb2);
            ((C4DK) c51502PvA002).A00.A07 = "body";
            c45131yYA0W.A00(c51502PvA002);
        }
        if (c1gb3 != null) {
            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
            c51502PvA003.A05(c1gb3);
            ((C4DK) c51502PvA003).A00.A07 = "footer";
            c45131yYA0W.A00(c51502PvA003);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        IXT ixt = (IXT) super.A0k(z);
        ixt.A00 = AbstractC22356AkH.A0L(ixt.A00);
        ixt.A01 = AbstractC22356AkH.A0L(ixt.A01);
        C1GB c1gb = ixt.A02;
        ixt.A02 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return ixt;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x001c, code lost:
    
        if (p000X.C82753sd.A05(r1, r0, r6) == false) goto L42;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXT ixt = (IXT) abstractC874845h;
                C1GB c1gb = this.A00;
                C1GB c1gb2 = ixt.A00;
                if (c1gb == null) {
                    if (c1gb2 != null) {
                        return false;
                    }
                }
                C1GB c1gb3 = this.A01;
                C1GB c1gb4 = ixt.A01;
                if (c1gb3 != null) {
                    if (!C82753sd.A05(c1gb3, c1gb4, z)) {
                        return false;
                    }
                } else if (c1gb4 != null) {
                    return false;
                }
                C1GB c1gb5 = this.A02;
                C1GB c1gb6 = ixt.A02;
                if (c1gb5 != null) {
                    if (!C82753sd.A05(c1gb5, c1gb6, z)) {
                        return false;
                    }
                } else if (c1gb6 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
