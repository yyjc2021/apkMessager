package p000X;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8ov */
/* loaded from: classes5.dex */
public final class C8ov {
    public C185908oy A00;
    public final C273418w A01 = C273518x.A00(65777);

    public final synchronized C185908oy A00() {
        C185908oy c185908oy;
        c185908oy = this.A00;
        if (c185908oy == null) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            if (contextA002 == null) {
                C24750yX.A0F(contextA002);
            }
            C24750yX.A0G(contextA002, 1);
            WifiManager wifiManager = (WifiManager) C28231Dh.A01(contextA002, 132496);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319914197335867L);
            if (contextA00 == null) {
                C24750yX.A0F(contextA00);
            }
            c185908oy = new C185908oy(contextA00, wifiManager, new C185898ox((L77) this.A01.A00.get()), new C185888ow(zAc4));
            this.A00 = c185908oy;
        }
        return c185908oy;
    }
}
