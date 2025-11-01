package p000X;

import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6BK */
/* loaded from: classes4.dex */
public final class C6BK implements InterfaceC163217k5 {
    public final C273418w A00;
    public final InterfaceC163867lB A01;

    public C6BK(InterfaceC163867lB interfaceC163867lB) {
        this.A01 = interfaceC163867lB;
        this.A00 = C273518x.A00(98362);
    }

    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        boolean z;
        String str;
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(capabilities, 2);
        if (!capabilities.A00(45) && !C6E4.A02(interfaceC164647mX) && (((z = interfaceC164647mX instanceof C113955Wf)) || (interfaceC164647mX instanceof C5W2))) {
            if (interfaceC164647mX instanceof C5W2) {
                str = ((C5W2) interfaceC164647mX).A03;
            } else if (z) {
                str = ((C113955Wf) interfaceC164647mX).A0C;
            }
            return (InterfaceC164647mX) C6E1.A00(AbstractC130916Dv.A00(new C187418rl(interfaceC164647mX, c6ba, this, str, 0), ZonePolicy.A0F), C0RG.A0H);
        }
        return interfaceC164647mX;
    }

    public C6BK(int i) {
    }

    public C6BK() {
        this((InterfaceC163867lB) null);
    }
}
