package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.distribgw.client.chatd.DGWPluginSessionConfig;
import com.facebook.distribgw.client.chatd.DGWPluginSessionImpl;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1XW, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1XW {
    public static final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        String str = DGWRegionHintManager.CACHE_TIME_PREFIX;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C1Xa.A00.A00.get();
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C1Xa.A01.A00.get();
        C24750yX.A0G(interfaceC17960lN, 0);
        C24750yX.A0G(fbSharedPreferences, 1);
        DGWRegionHintManager.clock = interfaceC17960lN;
        DGWRegionHintManager.fbSharedPreferences = fbSharedPreferences;
        C1VO c1vo = (C1VO) C272118f.A01(65938);
        C1VQ c1vq = (C1VQ) C272118f.A01(65939);
        C1VZ c1vz = (C1VZ) C272118f.A01(66098);
        DGWClient dGWClientA00 = c1vo.A00();
        DGWClientConfig dGWClientConfigA00 = c1vz.A00();
        String str2 = ((FbUserSessionImpl) fbUserSession).A02;
        C272118f.A01(66099);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        DGWPluginSessionConfig dGWPluginSessionConfig = new DGWPluginSessionConfig(mobileConfigUnsafeContext.AxI(36605533817478850L), true, mobileConfigUnsafeContext.Ac4(36324058840913036L), mobileConfigUnsafeContext.Ac4(36324058841306254L), mobileConfigUnsafeContext.AxI(36605533818265283L), mobileConfigUnsafeContext.AxI(36605533818330820L), mobileConfigUnsafeContext.AxI(36605533818396357L), true, mobileConfigUnsafeContext.Ac4(36324058841830545L));
        ScheduledExecutorService scheduledExecutorServiceA00 = dGWClientConfigA00.useTunnelExecutor ? (ScheduledExecutorService) c1vq.A01.getValue() : c1vq.A00();
        C24750yX.A0C(scheduledExecutorServiceA00);
        DGWPluginSessionImpl.registerSessionNative(dGWClientA00, scheduledExecutorServiceA00, str2, dGWPluginSessionConfig);
    }
}
