package p000X;

import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6B4 */
/* loaded from: classes4.dex */
public final class C6B4 implements InterfaceC163217k5 {
    public final C273418w A00 = C273518x.A00(65574);

    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(c6ba, 1);
        C5W0 c5w0 = ((AbstractC187088rA) interfaceC164647mX).A05;
        String str = c5w0.A0A;
        if (str == null) {
            str = c5w0.A07;
            C24750yX.A0C(str);
        }
        return (InterfaceC164647mX) C6E1.A00(AbstractC130916Dv.A00(new C187418rl(interfaceC164647mX, c6ba, this, str, 1), ZonePolicy.A0F), C0RG.A0H);
    }
}
