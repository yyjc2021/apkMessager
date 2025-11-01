package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NKd {
    public static final Set A01 = C18N.A13("*");
    public final C47901MqB A00;

    public NKd(int i) {
    }

    public NKd() {
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        C48125MuD c48125MuD = C48125MuD.A05;
        String str = (c48125MuD == null || (str = c48125MuD.A02) == null) ? "" : str;
        C24750yX.A0G(interfaceC12540aGA0K, 1);
        C47901MqB c47901MqB = new C47901MqB();
        c47901MqB.A00 = interfaceC12540aGA0K;
        c47901MqB.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c47901MqB;
    }
}
