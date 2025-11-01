package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;

/* loaded from: classes8.dex */
public final class IXZ extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JU1 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public IXZ() {
        super("NTScreenListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45111yW A0P(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C52082Sn.class, this.A00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C38728IWr c38728IWr = (C38728IWr) abstractC64162vT;
        C38728IWr c38728IWr2 = (C38728IWr) abstractC64162vT2;
        c38728IWr2.A01 = c38728IWr.A01;
        c38728IWr2.A00 = c38728IWr.A00;
        c38728IWr2.A02 = c38728IWr.A02;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C38728IWr c38728IWr = (C38728IWr) this.A03;
        C118825ig c118825ig = null;
        List listA09 = null;
        KEW kew = null;
        C118825ig c118825ig2 = this.A02;
        JU1 ju1 = this.A01;
        try {
            listA09 = L02.A09(ju1.A02);
            C118825ig c118825igA00 = AbstractC40439JEi.A00(c118825ig2, "listScreenViewItems");
            c118825ig = c118825igA00;
            KEW kew2 = new KEW();
            kew2.A00 = c44101wk;
            kew = kew2;
            AbstractC42003Jtb.A05(ju1, c118825igA00);
        } catch (Exception e) {
            if (c118825ig != null) {
                c118825ig2 = c118825ig;
            }
            AbstractC41934Js0.A00(c118825ig2, e);
        }
        c38728IWr.A01 = c118825ig;
        c38728IWr.A02 = listA09;
        c38728IWr.A00 = kew;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C45131yY c45131yYA0W;
        C38728IWr c38728IWr = (C38728IWr) this.A03;
        List list = c38728IWr.A02;
        C118825ig c118825ig = c38728IWr.A01;
        KEW kew = c38728IWr.A00;
        if (kew == null) {
            c45131yYA0W = AbstractC22352AkD.A0W();
        } else {
            kew.A00 = c44101wk;
            AbstractC42032JuC.A02(c118825ig).A02 = kew;
            c45131yYA0W = AbstractC22352AkD.A0W();
            IXS ixs = new IXS();
            ixs.A02 = list;
            ixs.A01 = c118825ig;
            c45131yYA0W.A01(ixs);
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C38728IWr();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C38728IWr();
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
                IXZ ixz = (IXZ) abstractC874845h;
                C118825ig c118825ig = this.A02;
                C118825ig c118825ig2 = ixz.A02;
                if (c118825ig == null) {
                    if (c118825ig2 != null) {
                        return false;
                    }
                }
                JU1 ju1 = this.A01;
                JU1 ju12 = ixz.A01;
                if (ju1 != null) {
                    if (!ju1.equals(ju12)) {
                        return false;
                    }
                } else if (ju12 != null) {
                    return false;
                }
                C52082Sn c52082Sn = this.A00;
                C52082Sn c52082Sn2 = ixz.A00;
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
