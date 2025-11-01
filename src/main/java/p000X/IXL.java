package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes8.dex */
public final class IXL extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44641L0b A01;

    public IXL() {
        super("FBNTBloksGroupSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C45131yY c45131yYA0W;
        C58462jc c58462jcA0K;
        FbUserSession fbUserSession = this.A00;
        C38014I4h c38014I4hAbv = this.A01.Abv();
        if (c38014I4hAbv == null || (c58462jcA0K = C18N.A0K(c38014I4hAbv, 554395104, 485676659)) == null) {
            c45131yYA0W = AbstractC22352AkD.A0W();
        } else {
            C36800HdU c36800HdU = (C36800HdU) c58462jcA0K.A0K(642956335, C36800HdU.class, -1286178737);
            Map mapA03 = AbstractC36921HfV.A03(c38014I4hAbv);
            if (mapA03 == null) {
                mapA03 = Collections.EMPTY_MAP;
            }
            IG7 ig7A05 = IUV.A05(c44101wk);
            IUV iuv = ig7A05.A00;
            iuv.A01 = fbUserSession;
            BitSet bitSet = ig7A05.A02;
            bitSet.set(0);
            iuv.A02 = c36800HdU;
            iuv.A05 = mapA03;
            iuv.A04 = "FBNTBloksGroupSection";
            bitSet.set(1);
            AbstractC88894Cm.A00(bitSet, ig7A05.A03);
            ig7A05.A0D();
            IUV iuv2 = ig7A05.A00;
            c45131yYA0W = AbstractC22352AkD.A0W();
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            c51502PvA00.A05(iuv2);
            c45131yYA0W.A01(c51502PvA00.A01());
        }
        return c45131yYA0W.A00;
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
                IXL ixl = (IXL) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ixl.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                InterfaceC44641L0b interfaceC44641L0b = this.A01;
                InterfaceC44641L0b interfaceC44641L0b2 = ixl.A01;
                if (interfaceC44641L0b != null) {
                    if (!interfaceC44641L0b.equals(interfaceC44641L0b2)) {
                        return false;
                    }
                } else if (interfaceC44641L0b2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
