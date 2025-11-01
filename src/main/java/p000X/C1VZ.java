package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.ConnectivityManagerOptions;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1VZ */
/* loaded from: classes2.dex */
public final class C1VZ {
    public final C31201Rs A00;
    public final C273418w A02;
    public final C0K4 A05;
    public final C273418w A04 = C273518x.A00(131091);
    public final C273418w A06 = C273518x.A00(16635);
    public final C273418w A03 = C273518x.A00(131140);
    public final C0M4 A01 = C273518x.A00(114698);
    public final C273418w A07 = C273518x.A00(16636);
    public final C273418w A08 = C273518x.A00(49257);

    public C1VZ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = (C31201Rs) AbstractC272018e.A08(contextA00, null, 16617);
        this.A02 = C273518x.A00(65570);
        this.A05 = AnonymousClass016.A00(C0RG.A00, new C61812rB(this, 46));
    }

    public DGWClientConfig A00() {
        String str;
        DGWClientConfig dGWClientConfig = (DGWClientConfig) this.A05.getValue();
        C24750yX.A0C(((C1XB) this.A06.A00.get()).A04);
        ConnectivityManagerOptions connectivityManagerOptions = dGWClientConfig.connectivityManagerOptions;
        if (connectivityManagerOptions != null) {
            connectivityManagerOptions.initAppStateAsBackground = !r0.mAppForegroundStateGetter.isAppForegrounded();
        }
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!dGWClientConfig.zeroUrlRewritingV2Enabled.AWF().booleanValue()) {
            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A04.A00.get())).Ac4(2342165637832264895L)) {
                C0M4 c0m4 = this.A07.A00;
                ((C1XU) c0m4.get()).A02();
                str = ((C1XU) c0m4.get()).A00;
            }
            return dGWClientConfig;
        }
        C0M4 c0m42 = this.A08.A00;
        ((C1079855d) c0m42.get()).A02(dGWClientConfig);
        str = ((C1079855d) c0m42.get()).A06;
        dGWClientConfig.gatewayDomain = str;
        return dGWClientConfig;
    }
}
