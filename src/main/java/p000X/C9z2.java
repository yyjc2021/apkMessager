package p000X;

import com.facebook.litho.annotations.Prop;

/* renamed from: X.9z2, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C9z2 {
    public static final void A00(C187058r7 c187058r7, C187058r7 c187058r72, C9cU c9cU, C199559bu c199559bu) {
        C9cU c9cU2 = (C9cU) c187058r72.A00;
        if (c9cU2 != null) {
            c9cU2.A00.CyB(null);
        }
        c187058r72.A00 = c9cU;
        if (c9cU == null) {
            c187058r7.A00 = null;
            return;
        }
        c187058r7.A00 = c9cU.A00.As8();
        InterfaceC22099Afh interfaceC22099Afh = c9cU.A01;
        if (interfaceC22099Afh != null) {
            InterfaceC22234AiC interfaceC22234AiC = c9cU.A00;
            interfaceC22099Afh.Bpu(interfaceC22234AiC, interfaceC22234AiC.AdL());
        }
        c9cU.A00.CyB(c199559bu);
    }

    public static final void A01(C9cU c9cU, @Prop InterfaceC21944Ad3 interfaceC21944Ad3) {
        C24750yX.A0G(interfaceC21944Ad3, 1);
        if (c9cU != null) {
            InterfaceC22099Afh interfaceC22099Afh = c9cU.A01;
            if (interfaceC22099Afh != null) {
                InterfaceC22234AiC interfaceC22234AiC = c9cU.A00;
                interfaceC22099Afh.Bpt(interfaceC22234AiC, interfaceC22234AiC.AdL());
            }
            interfaceC21944Ad3.Bps(c9cU.A00);
        }
    }
}
