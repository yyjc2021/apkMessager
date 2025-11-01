package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* loaded from: classes9.dex */
public final class L8V {
    public final Set A00 = C272118f.A02(71);

    @NeverInline
    public L8V() {
    }

    public synchronized InterfaceC50539OXn A00(EnumC32161Yh enumC32161Yh) {
        for (InterfaceC50539OXn interfaceC50539OXn : this.A00) {
            if (interfaceC50539OXn.BDM() == enumC32161Yh) {
                return interfaceC50539OXn;
            }
        }
        return null;
    }
}
