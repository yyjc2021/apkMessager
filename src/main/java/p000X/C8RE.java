package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebook.rsys.callintent.gen.CallIntentFactory;
import com.facebook.rsys.callintent.gen.SignalingUserContext;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import com.facebook.webrtc.config.WebrtcConfigInterface;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import org.webrtc.ContextUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.8RE */
/* loaded from: classes5.dex */
public final class C8RE {
    /* JADX WARN: Multi-variable type inference failed */
    public C8RR A00(Context context, FbUserSession fbUserSession, SignalingTransportProxy signalingTransportProxy, C8BY c8by, C5v7 c5v7, WebrtcConfigInterface webrtcConfigInterface, boolean z) {
        C8SP c8sp;
        TaskExecutor c9ub;
        C24750yX.A0G(signalingTransportProxy, 2);
        C8RF c8rf = (C8RF) AbstractC272018e.A07(context, 68211);
        C0NH c0nhA0O = C18P.A0O();
        C56952gp c56952gp = (C56952gp) C272118f.A01(131193);
        Object objA01 = C272118f.A01(66667);
        C24750yX.A0K(objA01, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.engine.rsys.api.delegate.RsysApiDelegateImpl");
        C8RG c8rg = (C8RG) objA01;
        C40561pr c40561pr = (C40561pr) C1C7.A05(fbUserSession, 68177);
        C174218Bn c174218Bn = (C174218Bn) C1C7.A05(fbUserSession, 66400);
        List listA1H = AbstractC16250gj.A1H((InterfaceC22105Afn) AbstractC272018e.A05(66410), (InterfaceC22105Afn) AbstractC272018e.A05(66412), (InterfaceC22105Afn) AbstractC272018e.A05(66413), (InterfaceC22105Afn) AbstractC272018e.A05(66408), (InterfaceC22105Afn) AbstractC272018e.A05(66414), (InterfaceC22105Afn) AbstractC272018e.A05(66411), (InterfaceC22105Afn) AbstractC272018e.A05(66409), (InterfaceC22105Afn) AbstractC272018e.A05(66516));
        C24750yX.A0G(c8rf, 1);
        AbstractC93754aD.A1M(c0nhA0O, c56952gp);
        C24750yX.A0G(c8rg, 7);
        C18O.A1Q(c40561pr, 8, c174218Bn);
        C8RR c8rr = new C8RR();
        c8rr.A0L = c8by;
        c8rr.A0Q = listA1H;
        c8rr.A03 = c0nhA0O;
        c8rr.A02 = c56952gp;
        c8rr.A0G = c8rg;
        c8rr.A0I = c40561pr;
        c8rr.A0M = c174218Bn;
        c8rr.A0N = c5v7;
        c8rr.A00 = context;
        c8rr.A01 = fbUserSession;
        C273418w c273418wA01 = C273318u.A01(context, 67034);
        c8rr.A0A = c273418wA01;
        ListenableFuture listenableFutureA09 = C1E6.A09(C273418w.A0D(c273418wA01));
        C24750yX.A0C(listenableFutureA09);
        c8rr.A0O = listenableFutureA09;
        c8rr.A09 = C273318u.A00(68175);
        c8rr.A05 = AbstractC29061Hl.A02(fbUserSession, 66841);
        c8rr.A08 = AbstractC29061Hl.A02(fbUserSession, 67478);
        Handler handler = ((C8RS) C273418w.A0D(c8rr.A09)).A00;
        if (C18N.A1X(C1CO.A0B(handler, 1), 36323509084901645L)) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36323509085229330L);
            boolean zAc42 = mobileConfigUnsafeContext.Ac4(36323509085491477L);
            long jAxI = mobileConfigUnsafeContext.AxI(36604984062320061L);
            Integer num = jAxI == 1 ? C0RG.A01 : jAxI == 2 ? C0RG.A0C : C0RG.A00;
            boolean zAc43 = mobileConfigUnsafeContext.Ac4(36323509085819160L);
            boolean zAc44 = mobileConfigUnsafeContext.Ac4(36323509085688086L);
            C273418w.A0G(c8rf.A01);
            Context contextA00 = FbInjector.A00();
            C24750yX.A0G(contextA00, 1);
            C24750yX.A0G(num, 8);
            OrcaRsysSdk orcaRsysSdk = new OrcaRsysSdk();
            orcaRsysSdk.A00 = contextA00;
            orcaRsysSdk.A0H = webrtcConfigInterface;
            orcaRsysSdk.A01 = handler;
            orcaRsysSdk.A0G = signalingTransportProxy;
            orcaRsysSdk.A02 = fbUserSession;
            orcaRsysSdk.A0R = zAc4;
            orcaRsysSdk.A0S = zAc42;
            orcaRsysSdk.A0I = num;
            orcaRsysSdk.A0T = zAc43;
            orcaRsysSdk.A0Q = zAc44;
            orcaRsysSdk.A08 = C273318u.A00(67483);
            orcaRsysSdk.A05 = AbstractC29061Hl.A02(fbUserSession, 67478);
            orcaRsysSdk.A0P = C187098rB.A01(orcaRsysSdk, 36);
            orcaRsysSdk.A0N = C187098rB.A01(orcaRsysSdk, 30);
            orcaRsysSdk.A0D = (C177208Rm) C272118f.A01(68213);
            Map mapSynchronizedMap = Collections.synchronizedMap(C18N.A10());
            C24750yX.A0C(mapSynchronizedMap);
            orcaRsysSdk.A0M = mapSynchronizedMap;
            Map mapSynchronizedMap2 = Collections.synchronizedMap(C18N.A10());
            C24750yX.A0C(mapSynchronizedMap2);
            orcaRsysSdk.A0L = mapSynchronizedMap2;
            orcaRsysSdk.A0A = C273518x.A00(66853);
            orcaRsysSdk.A09 = AbstractC93754aD.A0Q(67035);
            orcaRsysSdk.A07 = C273318u.A00(164113);
            orcaRsysSdk.A04 = C273318u.A01(contextA00, 67481);
            orcaRsysSdk.A03 = C273318u.A00(68208);
            orcaRsysSdk.A06 = C273518x.A00(16940);
            orcaRsysSdk.A0O = C187098rB.A01(orcaRsysSdk, 35);
            orcaRsysSdk.A0B = C273518x.A00(68241);
            C02M.A05("OrcaRsysSdk.init", -60406370);
            if (!z) {
                ContextUtils.initialize(C18N.A0D().getApplicationContext());
                if (!OrcaRsysSdk.A0U) {
                    C8RT.A00.A00();
                    OrcaRsysSdk.A0U = true;
                }
            }
            C02M.A05("OrcaRsysSdk.initMsysInfra", 1362015058);
            C31891Xb.A01((C1SS) ((C177218Ro) C273418w.A0D(orcaRsysSdk.A08)).A02.getValue());
            C02M.A00(1956157886);
            C02M.A05("OrcaRsysSdk.createUser", 730426689);
            C273418w.A0G(orcaRsysSdk.A08);
            C03R c03rA01 = C177218Ro.A01(fbUserSession, String.valueOf(webrtcConfigInterface.getUserId()));
            String str = (String) c03rA01.first;
            orcaRsysSdk.A0K = str;
            orcaRsysSdk.A0J = (String) c03rA01.second;
            ViewerContext viewerContextA00 = C1CL.A00(fbUserSession);
            C28691Fu c28691Fu = (C28691Fu) C272118f.A01(68522);
            C177098Ra c177098Ra = (C177098Ra) AbstractC93754aD.A0l(69055);
            WebrtcConfigInterface webrtcConfigInterface2 = orcaRsysSdk.A0H;
            C1915990y c1915990y = new C1915990y(new AppInfo(String.valueOf(webrtcConfigInterface2.getAppId()), webrtcConfigInterface2.getDeviceId()), (AbstractC189838wu) AbstractC272018e.A05(68445), (OverlayConfigLayerInterface) AbstractC272018e.A05(67486), c28691Fu.A03, str, new C187098rB(orcaRsysSdk, 33), new C90W(41, viewerContextA00, orcaRsysSdk), C1915390o.A00, new C90W(42, fbUserSession, orcaRsysSdk), new C187098rB(fbUserSession, 34), c177098Ra.A02(fbUserSession));
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            CompletableFuture<Object> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new AW2(orcaRsysSdk, str, 1), C273418w.A0E(orcaRsysSdk.A06));
            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (!mobileConfigUnsafeContext2.Ac4(36321121086162229L)) {
                completableFutureSupplyAsync = CompletableFuture.anyOf(CompletableFuture.supplyAsync(new AW2(orcaRsysSdk, str, 0), C273418w.A0E(orcaRsysSdk.A06)), completableFutureSupplyAsync);
            }
            C24750yX.A0K(completableFutureSupplyAsync, "null cannot be cast to non-null type java.util.concurrent.CompletableFuture<com.facebook.rsys.crypto.gen.CryptoContextHolder>");
            c1915990y.A00 = mobileConfigUnsafeContext2.Ac4(36323509085884697L) ? new C187098rB(completableFutureSupplyAsync.get(), 31) : new C187098rB(completableFutureSupplyAsync, 32);
            C36550HYd c36550HYd = new C36550HYd(c1915990y.A01, new C90z(c1915990y), c1915990y.A05);
            C02M.A00(-98144492);
            C02M.A05("OrcaRsysSdk.createCallManager", -886805360);
            C90z c90z = (C90z) c36550HYd.A01;
            C0K4 c0k4 = c90z.A04;
            Object value = c0k4.getValue();
            EnvironmentVariablesProxy environmentVariablesProxyCreateWithOverrides = EnvironmentVariablesProxy.CProxy.createWithOverrides((EnvironmentVariablesProxy) AbstractC272018e.A05(68210));
            C24750yX.A0C(environmentVariablesProxyCreateWithOverrides);
            if (orcaRsysSdk.A0T) {
                c9ub = new C9UB();
            } else {
                final Handler handler2 = orcaRsysSdk.A01;
                c9ub = new TaskExecutor(handler2) { // from class: X.90j
                    public final Handler A00;

                    {
                        C24750yX.A0G(handler2, 1);
                        this.A00 = handler2;
                    }

                    @Override // com.facebook.rsys.execution.gen.TaskExecutor
                    public void execute(final Task task, long j) {
                        C24750yX.A0G(task, 0);
                        this.A00.postDelayed(new Runnable() { // from class: X.90i
                            public static final String __redex_internal_original_name = "HandlerTaskExecutor$execute$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                task.run();
                            }
                        }, j);
                    }

                    @Override // com.facebook.rsys.execution.gen.TaskExecutor
                    public boolean isCurrent() {
                        return C24750yX.areEqual(this.A00.getLooper(), Looper.myLooper());
                    }
                };
            }
            final AnonymousClass911 anonymousClass911 = new AnonymousClass911(c9ub);
            anonymousClass911.A01 = environmentVariablesProxyCreateWithOverrides;
            anonymousClass911.A04 = orcaRsysSdk.A0R;
            AnonymousClass916 anonymousClass916 = AnonymousClass916.A00;
            C24750yX.A0G(anonymousClass916, 0);
            anonymousClass911.A00 = anonymousClass916;
            if (orcaRsysSdk.A0S) {
                anonymousClass911.A02 = new C191458zp(orcaRsysSdk, 1);
            }
            anonymousClass911.A03 = new C22687Apn(5, environmentVariablesProxyCreateWithOverrides, orcaRsysSdk, C273318u.A00(67485), value);
            Context contextA0D = C18N.A0D();
            final EnvironmentVariablesProxy environmentVariablesProxy = anonymousClass911.A01;
            if (environmentVariablesProxy == null || !anonymousClass911.A06.isEmpty()) {
                environmentVariablesProxy = new EnvironmentVariablesProxy() { // from class: X.9U8
                    @Override // com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy
                    public String copyValue(int i) {
                        String str2 = (String) AbstractC93744aC.A0h(anonymousClass911.A06, i);
                        if (str2 != null) {
                            return str2;
                        }
                        EnvironmentVariablesProxy environmentVariablesProxy2 = environmentVariablesProxy;
                        if (environmentVariablesProxy2 != null) {
                            return environmentVariablesProxy2.copyValue(i);
                        }
                        return null;
                    }
                };
            }
            AnonymousClass912 anonymousClass912 = new AnonymousClass912(anonymousClass911.A00, environmentVariablesProxy, anonymousClass911.A05, anonymousClass911.A02, anonymousClass911.A03, anonymousClass911.A04);
            C90Y c90y = new C90Y(anonymousClass912);
            TaskExecutor taskExecutor = anonymousClass912.A03;
            TaskExecutor taskExecutor2 = anonymousClass912.A02;
            if (taskExecutor2 == null) {
                taskExecutor2 = taskExecutor;
            }
            RsysSdkImpl rsysSdkImpl = new RsysSdkImpl(contextA0D, anonymousClass912.A00, c90y, taskExecutor, taskExecutor2, new C187868si(anonymousClass912, 5), AnonymousClass917.A00, AnonymousClass917.A01, anonymousClass912.A05);
            orcaRsysSdk.A0F = rsysSdkImpl;
            C02M.A00(1342951510);
            C8S7.A01 = new C190528y9(orcaRsysSdk, 33);
            C02M.A05("OrcaRsysSdk.registerUser", 1591745210);
            AbstractC12320Yq.A01("RsysSdkImpl::registerUser");
            try {
                Map map = rsysSdkImpl.A08;
                C24750yX.A0B(map);
                synchronized (map) {
                    String str2 = c36550HYd.A03;
                    AppInfo appInfo = (AppInfo) c36550HYd.A00;
                    C03R c03rA17 = C18N.A17(str2, appInfo.appId);
                    if (!map.containsKey(c03rA17)) {
                        CallIntentFactory callIntentFactory = (CallIntentFactory) rsysSdkImpl.A0A.getValue();
                        InterfaceC881448s interfaceC881448s = SignalingUserContext.CONVERTER;
                        callIntentFactory.registerUser(new SignalingUserContext(str2, appInfo.appId, appInfo.deviceId, (SignalingTransportProxy) c90z.A05.getValue(), (OverlayConfigManagerHolder) c0k4.getValue(), rsysSdkImpl.A04));
                        map.put(c03rA17, new C1915890x(c36550HYd));
                    }
                }
                AbstractC12330Yr.A00();
                C02M.A00(53934135);
                rsysSdkImpl.A09.add(new C1915790w(orcaRsysSdk));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c8sp = orcaRsysSdk;
            } catch (Throwable th) {
                AbstractC12330Yr.A00();
                throw th;
            }
        } else {
            C273418w.A0G(c8rf.A00);
            c8sp = new C8SP(FbInjector.A00(), handler, fbUserSession, signalingTransportProxy, webrtcConfigInterface);
        }
        C8SP c8sp2 = c8sp;
        c8rr.A0J = c8sp2;
        c8rr.A0F = new C8SF(context, fbUserSession, c0nhA0O, c8rr, c40561pr, c8by);
        c8rr.A0H = new C8SG();
        c8rr.A0S = AnonymousClass016.A01(new C22603AoM(c8rr, 47));
        c8rr.A06 = C273318u.A01(context, 68437);
        c8rr.A0C = C273318u.A00(67577);
        c8rr.A0E = C273518x.A00(66853);
        c8rr.A0R = AnonymousClass016.A00(C0RG.A0C, new C22603AoM(c8rr, 46));
        c8rr.A04 = AbstractC29061Hl.A02(fbUserSession, 68173);
        c8rr.A07 = AbstractC165607oQ.A0P();
        c8rr.A0D = C273518x.A00(67574);
        c8rr.A0B = C273518x.A00(68950);
        c8sp2.Cwn(new C8SH(c8rr));
        if (C18P.A1Z(c8rr.A0R)) {
            C8SI.A00 = new C186618qK(c8rr, 13);
            C8SI.A01 = new C186618qK(c8rr, 14);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c8rr;
    }
}
