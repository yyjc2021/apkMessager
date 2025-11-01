package p000X;

/* loaded from: classes10.dex */
public abstract class PKY extends AbstractC111145Jc {
    public final InterfaceC56093Rvi A00;
    public final InterfaceC55923RsT A01;

    public PKY(InterfaceC56093Rvi interfaceC56093Rvi, InterfaceC55923RsT interfaceC55923RsT) {
        this.A01 = interfaceC55923RsT;
        this.A00 = interfaceC56093Rvi;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        if (r4.A0c() != false) goto L8;
     */
    @Override // p000X.AbstractC111145Jc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4UL A01(C4MK c4mk, C4UL c4ul) throws C91924Qw {
        EnumC39391nP enumC39391nP;
        if (!(this instanceof PKX)) {
            Object objBSr = c4ul.A04;
            if (objBSr == null) {
                Object obj = c4ul.A03;
                Class cls = c4ul.A01;
                InterfaceC55923RsT interfaceC55923RsT = this.A01;
                objBSr = cls == null ? interfaceC55923RsT.BSr(obj) : interfaceC55923RsT.BSs(cls, obj);
                c4ul.A04 = objBSr;
            }
            if (objBSr == null) {
                enumC39391nP = c4ul.A00;
                c4ul.A06 = false;
                if (enumC39391nP == EnumC39391nP.A06) {
                    c4mk.A13(c4ul.A03);
                } else if (enumC39391nP == EnumC39391nP.A05) {
                    c4mk.A12(c4ul.A03);
                    return c4ul;
                }
                return c4ul;
            }
            c4mk.A0U(c4ul);
            return c4ul;
        }
        enumC39391nP = c4ul.A00;
        if (!enumC39391nP._isStructStart) {
            return null;
        }
    }

    @Override // p000X.AbstractC111145Jc
    public C4UL A02(C4MK c4mk, C4UL c4ul) {
        if (this instanceof PKX) {
            if (c4ul == null) {
                return null;
            }
        } else if (c4ul == null) {
            throw AnonymousClass001.A0R("valueShape");
        }
        c4mk.A0V(c4ul);
        return c4ul;
    }

    @Override // p000X.AbstractC111145Jc
    public String A05() {
        if (this instanceof PKN) {
            return ((PKN) this).A00;
        }
        if (this instanceof PKW) {
            return ((PKW) this).A00;
        }
        return null;
    }
}
