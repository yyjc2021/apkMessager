package p000X;

import android.content.Context;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6BG */
/* loaded from: classes4.dex */
public final class C6BG extends AbstractC159737eI {
    public final C273418w A00;
    public final C273418w A01 = C273518x.A00(66287);
    public final C273418w A02 = C273518x.A00(65574);
    public final InterfaceC22067Af3 A03;

    public C6BG(Context context, InterfaceC22067Af3 interfaceC22067Af3) {
        this.A03 = interfaceC22067Af3;
        this.A00 = C273318u.A01(context, 69088);
    }

    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(c6ba, 1);
        if (!(interfaceC164647mX instanceof C5W2)) {
            return interfaceC164647mX;
        }
        return (InterfaceC164647mX) C6E1.A00(AbstractC130916Dv.A00(new C187578s3(2, this, c6ba, interfaceC164647mX), ZonePolicy.A0F), C0RG.A0H);
    }
}
