package com.facebook.messaging.wearable.plugins.hera.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge;
import com.facebook.wearable.common.comms.hera.shared.connectivity.RemoteRtcEndpointsMux;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl;
import com.facebook.wearable.common.comms.hera.shared.host.config.AudioIntegrationType;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfig;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfigBuilder;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.facebook.wearable.common.comms.hera.shared.p135native.JavaTransportAdapter;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeDataChannelHost;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeFeatures;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeLinkMultiplexer;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeFlavor;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.intf.transport.ITransport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC069208n;
import p000X.AbstractC07350Aj;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC16950jO;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36435HSq;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC95784e6;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BTR;
import p000X.C07410As;
import p000X.C09H;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C207459sy;
import p000X.C22371AkX;
import p000X.C22443Alj;
import p000X.C22446Alm;
import p000X.C22471AmB;
import p000X.C22556Anb;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28995Dkl;
import p000X.C29007Dkx;
import p000X.C30379EKm;
import p000X.C42911uX;
import p000X.C43081up;
import p000X.C43464Kft;
import p000X.C48M;
import p000X.C4D0;
import p000X.C4e7;
import p000X.C51200OmV;
import p000X.C51202Omb;
import p000X.C51211Omm;
import p000X.C51212Oms;
import p000X.C51213Omu;
import p000X.C51214Omw;
import p000X.C51222OnU;
import p000X.C51262Oot;
import p000X.C51312OqD;
import p000X.C51859P6s;
import p000X.C8RY;
import p000X.ED7;
import p000X.EnumC51229Onp;
import p000X.IF0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC44401Kw4;
import p000X.InterfaceC44501Kxj;
import p000X.InterfaceC44618Kzc;
import p000X.InterfaceC880948m;
import p000X.LB1;
import p000X.QWF;
import p000X.RGy;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class HeraMessengerPluginImplementation {
    public RsysBridge A00;
    public C207459sy A01;
    public VideoRenderSurface A02;
    public AppLinksTransportProvider A03;
    public LinkedDeviceManager A04;
    public IHeraHost A05;
    public RemoteRtcEndpointsMux A06;
    public NativeDataChannelHost A07;
    public NativeLinkMultiplexer A08;
    public Transport A09;
    public String A0A;
    public String A0B;
    public List A0C;
    public InterfaceC880948m A0D;
    public Context A0E;
    public List A0F;
    public final Context A0G;
    public final FbUserSession A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C51222OnU A0M;
    public final C51211Omm A0N;
    public final IHeraHostEventLogger A0O;
    public final InterfaceC44401Kw4 A0P;
    public final InterfaceC44618Kzc A0Q;
    public final List A0R;
    public final Map A0S;
    public final AtomicBoolean A0T;
    public final AtomicReference A0U;
    public final C0K4 A0V;
    public final C0K4 A0W;
    public final C0K4 A0X;
    public final C0K4 A0Y;
    public final C0K4 A0Z;
    public final C0K4 A0a;
    public final C0K4 A0b;
    public final C4D0 A0c;
    public final InterfaceC12090Wz A0d;
    public final C48M A0e;

    public HeraMessengerPluginImplementation(FbUserSession fbUserSession, Context context) {
        int iA04 = AbstractC93754aD.A04(context, fbUserSession, 1);
        this.A0G = context;
        this.A0H = fbUserSession;
        WarpLog.elevateLogs = C18N.A1X(C4e7.A00(), 36320949288387581L);
        Integer num = C0RG.A00;
        C43081up c43081upA01 = AbstractC43061un.A01(AbstractC43031uk.A02(num));
        this.A0c = c43081upA01;
        this.A0T = AbstractC36435HSq.A1K(false);
        this.A0e = new C42911uX();
        this.A0L = AbstractC165607oQ.A0O();
        C51200OmV c51200OmV = new C51200OmV();
        this.A0O = c51200OmV;
        C51262Oot c51262Oot = C51262Oot.A00;
        C24750yX.A0G(c51262Oot, iA04);
        C51202Omb c51202Omb = new C51202Omb();
        c51202Omb.A00 = c51200OmV;
        c51202Omb.A03 = c51262Oot;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0Q = c51202Omb;
        this.A0S = AnonymousClass001.A0w();
        this.A0R = LinkedDeviceManager.DEFAULT_SUPPORTED_DEVICE_TYPES;
        Integer num2 = C0RG.A0C;
        this.A0Y = AnonymousClass016.A00(num2, new C30379EKm(this, 10));
        this.A0J = C273518x.A00(148441);
        this.A0I = C273518x.A00(148440);
        this.A0d = AbstractC07350Aj.A01(c43081upA01, C0G6.A00(new C22556Anb(this, null, 39)), new C07410As(3000L), 0);
        this.A0N = new C51211Omm(fbUserSession, context);
        this.A0U = AbstractC50863Ofy.A19(null);
        this.A0K = C273318u.A00(83278);
        this.A0b = AnonymousClass016.A00(num2, new C30379EKm(this, 16));
        this.A0M = new C51222OnU();
        this.A0P = new RGy(this);
        this.A0a = AnonymousClass016.A00(num, new C30379EKm(this, 15));
        this.A0V = AnonymousClass016.A00(num2, new C22443Alj(this, 44));
        this.A0W = AnonymousClass016.A00(num2, new C22443Alj(this, 45));
        this.A0Z = AnonymousClass016.A00(num2, new C30379EKm(this, 13));
        this.A0X = AnonymousClass016.A00(num2, new C22443Alj(this, 46));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, RsysBridge rsysBridge, HeraMessengerPluginImplementation heraMessengerPluginImplementation, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        AudioIntegrationType audioIntegrationType;
        String strA00;
        HeraHostSharedImpl heraHostSharedImpl;
        IHeraCallManager callManager;
        if (C28995Dkl.A00(19, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(heraMessengerPluginImplementation, interfaceC09350Kg, 19);
            }
        }
        Object obj = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            AbstractC50863Ofy.A1N(obj);
            HeraRsysVideoBridge heraRsysVideoBridge = new HeraRsysVideoBridge(heraMessengerPluginImplementation.A0N.A01);
            HeraHostConfigBuilder heraHostConfigBuilder = new HeraHostConfigBuilder();
            heraHostConfigBuilder.setCoroutineScopeFactory(new C22443Alj(heraMessengerPluginImplementation, 49));
            heraHostConfigBuilder.setAudioEndpointFactory(new C30379EKm(heraMessengerPluginImplementation, 0));
            heraHostConfigBuilder.setVideoEndpointFactory(new C30379EKm(heraMessengerPluginImplementation, 1));
            heraHostConfigBuilder.setFeatureAudioProxyFactory(new C30379EKm(rsysBridge, 2));
            heraHostConfigBuilder.setFeatureCodecAvatarProxyFactory(new C30379EKm(rsysBridge, 3));
            heraHostConfigBuilder.setRemoteManagementEndpointFactory(new C30379EKm(heraMessengerPluginImplementation, 4));
            heraHostConfigBuilder.setVideoBridgeFactory(new C30379EKm(heraRsysVideoBridge, 5));
            heraHostConfigBuilder.setLifecycleObserverFactory(LB1.A00);
            if (C18N.A1X(C4e7.A00(), 36320949285503974L)) {
                if (C18N.A1X(C4e7.A00(), 36320949285372900L)) {
                    audioIntegrationType = AudioIntegrationType.MOCK;
                } else if (C18N.A1X(C4e7.A00(), 36320949285438437L)) {
                    audioIntegrationType = AudioIntegrationType.LOOPBACK;
                } else if (C18N.A1X(C4e7.A00(), 36320949285307363L)) {
                    audioIntegrationType = AudioIntegrationType.RSYS;
                }
                heraHostConfigBuilder.audioIntegrationType = audioIntegrationType;
                heraHostConfigBuilder.vadForIncomingAudioEnabled = C18N.A1X(C4e7.A00(), 36320949287207919L);
                heraHostConfigBuilder.setEventLogger(new C30379EKm(heraMessengerPluginImplementation, 6));
                C51859P6s c51859P6s = new C51859P6s();
                C24750yX.A0G(rsysBridge, 0);
                HeraContext heraContext = c51859P6s.heraContext;
                strA00 = AbstractC069208n.A00(AbstractC93734aB.A1G(RsysBridge.class).A00);
                if (strA00 != null) {
                }
            } else {
                audioIntegrationType = AudioIntegrationType.DISABLED;
                heraHostConfigBuilder.audioIntegrationType = audioIntegrationType;
                heraHostConfigBuilder.vadForIncomingAudioEnabled = C18N.A1X(C4e7.A00(), 36320949287207919L);
                heraHostConfigBuilder.setEventLogger(new C30379EKm(heraMessengerPluginImplementation, 6));
                C51859P6s c51859P6s2 = new C51859P6s();
                C24750yX.A0G(rsysBridge, 0);
                HeraContext heraContext2 = c51859P6s2.heraContext;
                strA00 = AbstractC069208n.A00(AbstractC93734aB.A1G(RsysBridge.class).A00);
                if (strA00 != null) {
                    throw AnonymousClass001.A0O();
                }
                heraContext2.provide(strA00, rsysBridge);
                c51859P6s2.setTag("M4A_HERA");
                c51859P6s2.setDeviceType(EnumC51229Onp.DEVICE_TYPE_PHONE);
                c51859P6s2.setRemoteRtcEndpointFactory(new C30379EKm(heraMessengerPluginImplementation, 7));
                c51859P6s2.setRemoteManagementEndpointFactory(new C30379EKm(heraMessengerPluginImplementation, 8));
                c51859P6s2.enableRecorder = !C18P.A1Z(heraMessengerPluginImplementation.A0Y);
                c51859P6s2.setEventLoggerFactory(new C30379EKm(heraMessengerPluginImplementation, 9));
                if (C18N.A1X(C4e7.A00(), 2342163958501884922L)) {
                    c51859P6s2.setAlwaysOnRelayFactory(new C22443Alj(heraMessengerPluginImplementation, 47));
                }
                heraHostConfigBuilder.setCallEngineConfigBuilderFactory(new C22443Alj(c51859P6s2, 48));
                heraHostConfigBuilder.setCallEngineFactory(new ED7(33, fbUserSession, heraMessengerPluginImplementation));
                HeraHostConfig heraHostConfigBuild = heraHostConfigBuilder.build();
                C24750yX.A0G(heraHostConfigBuild, 0);
                HeraHostSharedImpl heraHostSharedImpl2 = new HeraHostSharedImpl(heraHostConfigBuild);
                heraMessengerPluginImplementation.A05 = heraHostSharedImpl2;
                c28995Dkl.A01 = heraMessengerPluginImplementation;
                c28995Dkl.A00 = 1;
                if (heraHostSharedImpl2.init(c28995Dkl) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c28995Dkl.A01;
            AbstractC50863Ofy.A1N(obj);
        }
        IHeraHost iHeraHost = heraMessengerPluginImplementation.A05;
        if (iHeraHost != null && (callManager = iHeraHost.getCallManager()) != null) {
            callManager.addCallStateEventListener((IHeraCallEngineStateListener.ICallStateListener) heraMessengerPluginImplementation.A0V.getValue());
            callManager.addCameraStateEventListener((IHeraCallEngineStateListener.ICameraStateListener) heraMessengerPluginImplementation.A0W.getValue());
            callManager.addPeerVideoStreamEventListener((IHeraCallEngineStateListener.IPeerVideoStreamListener) heraMessengerPluginImplementation.A0Z.getValue());
            callManager.addDeviceStateEventListener((IHeraCallEngineStateListener.IDeviceStateListener) heraMessengerPluginImplementation.A0X.getValue());
            callManager.addCallStateEventListener((C51312OqD) C273418w.A0D(heraMessengerPluginImplementation.A0I));
        }
        IHeraHost iHeraHost2 = heraMessengerPluginImplementation.A05;
        if (!(iHeraHost2 instanceof HeraHostSharedImpl) || (heraHostSharedImpl = (HeraHostSharedImpl) iHeraHost2) == null) {
            WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "Can not attach UI context as call engine is not initialized.", (Throwable) null);
        } else {
            IHeraHostCallEngine engine = heraHostSharedImpl.engine;
            if (engine == null) {
                engine = heraHostSharedImpl.getEngine();
            }
            engine.setActivityContext(heraMessengerPluginImplementation.A0E);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(HeraMessengerPluginImplementation heraMessengerPluginImplementation, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object obj;
        if (C29007Dkx.A03(45, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(heraMessengerPluginImplementation, interfaceC09350Kg, 45);
            }
        }
        Object objA08 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA08);
            WarpLog.Companion.m478d("Hera.MsgrPluginImpl", "Init ACDC");
            List list = IF0.A08;
            Context context = heraMessengerPluginImplementation.A0G;
            C4D0 c4d0 = heraMessengerPluginImplementation.A0c;
            int i3 = QWF.A01.A00.nodeId;
            InterfaceC44618Kzc interfaceC44618Kzc = heraMessengerPluginImplementation.A0Q;
            InterfaceC44501Kxj interfaceC44501Kxj = (InterfaceC44501Kxj) heraMessengerPluginImplementation.A0b.getValue();
            List list2 = heraMessengerPluginImplementation.A0R;
            C43464Kft c43464Kft = C43464Kft.A00;
            C24750yX.A0G(c4d0, 2);
            AbstractC93744aC.A1L(list2, 9, c43464Kft);
            IF0 if0 = new IF0();
            if0.A01 = context;
            if0.A06 = c4d0;
            if0.A00 = i3;
            if0.A02 = interfaceC44618Kzc;
            if0.A03 = interfaceC44501Kxj;
            if0.A07 = true;
            if0.A04 = list2;
            if0.A05 = c43464Kft;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Transport transport = new Transport(if0);
            c29007Dkx.A01 = heraMessengerPluginImplementation;
            c29007Dkx.A02 = transport;
            c29007Dkx.A00 = 1;
            objA08 = transport.A08(c29007Dkx);
            obj = transport;
            if (objA08 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA08);
                return C0Es.A00;
            }
            Object obj2 = c29007Dkx.A02;
            heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c29007Dkx.A01;
            C0AX.A01(objA08);
            obj = obj2;
        }
        if (AnonymousClass001.A1U(objA08)) {
            WarpLog.Companion.m483i("Hera.MsgrPluginImpl", "ACDC App registration completed.");
            C09H c09hA1O = AbstractC16950jO.A1O();
            c09hA1O.add(new JavaTransportAdapter(new C22371AkX(38, obj, heraMessengerPluginImplementation)));
            heraMessengerPluginImplementation.A0C = AbstractC16950jO.A1P(c09hA1O);
        } else {
            WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "ACDC App registration failed. Falling back to AppLinks", (Throwable) null);
            c29007Dkx.A01 = null;
            c29007Dkx.A02 = null;
            c29007Dkx.A00 = 2;
            heraMessengerPluginImplementation.A03();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(HeraMessengerPluginImplementation heraMessengerPluginImplementation, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        Object objA03;
        String str;
        if (C28995Dkl.A00(20, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(heraMessengerPluginImplementation, interfaceC09350Kg, 20);
            }
        }
        Object obj = c28995Dkl.A02;
        Object obj2 = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            WarpLog.Companion.m478d("Hera.MsgrPluginImpl", "initLink()");
            ((MobileConfigUnsafeContext) C4e7.A00()).AxI(36602411376449759L);
            C24750yX.A0C(((MobileConfigUnsafeContext) C4e7.A00()).BGD(36883886353024476L));
            ((MobileConfigUnsafeContext) C4e7.A00()).AxI(36602411376384222L);
            C09H c09hA1O = AbstractC16950jO.A1O();
            ((MobileConfigUnsafeContext) C4e7.A00()).Ac4(36320949285045217L);
            heraMessengerPluginImplementation.A0F = AbstractC16950jO.A1P(c09hA1O);
            boolean zA1X = C18N.A1X(C4e7.A00(), 36320949287666675L);
            c28995Dkl.A01 = heraMessengerPluginImplementation;
            if (zA1X) {
                c28995Dkl.A00 = 1;
                objA03 = A01(heraMessengerPluginImplementation, c28995Dkl);
            } else {
                c28995Dkl.A00 = 2;
                objA03 = heraMessengerPluginImplementation.A03();
            }
            if (objA03 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c28995Dkl.A01;
            C0AX.A01(obj);
        }
        List list = heraMessengerPluginImplementation.A0F;
        if (list == null) {
            str = "alwaysOnTransports";
        } else {
            List list2 = heraMessengerPluginImplementation.A0C;
            if (list2 == null) {
                str = "onDemandTransports";
            } else {
                heraMessengerPluginImplementation.A08 = new NativeLinkMultiplexer(AbstractC12100Xa.A0e(list2, list));
                C09H c09hA1O2 = AbstractC16950jO.A1O();
                NativeLinkMultiplexer nativeLinkMultiplexer = heraMessengerPluginImplementation.A08;
                str = "linkMux";
                if (nativeLinkMultiplexer != null) {
                    c09hA1O2.add(nativeLinkMultiplexer);
                    if (!C18N.A1X(C4e7.A00(), 2342163958501884922L)) {
                        c09hA1O2.add(C273418w.A0D(heraMessengerPluginImplementation.A0J));
                    }
                    heraMessengerPluginImplementation.A06 = new RemoteRtcEndpointsMux(AbstractC16950jO.A1P(c09hA1O2));
                    NativeLinkMultiplexer nativeLinkMultiplexer2 = heraMessengerPluginImplementation.A08;
                    if (nativeLinkMultiplexer2 != null) {
                        nativeLinkMultiplexer2.onRemoteAvailability = new C51212Oms(heraMessengerPluginImplementation);
                        nativeLinkMultiplexer2.onLoggingCallback = new C51214Omw(heraMessengerPluginImplementation);
                        nativeLinkMultiplexer2.setOnCoordinationCallback(new C51213Omu(heraMessengerPluginImplementation, nativeLinkMultiplexer2.onCoordinationCallback));
                        return C0Es.A00;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final C0Es A03() {
        WarpLog.Companion.m478d("Hera.MsgrPluginImpl", "Init AppLinks");
        List list = LinkedDeviceManager.DEFAULT_SUPPORTED_DEVICE_TYPES;
        LinkedDeviceManager linkedDeviceManager = new LinkedDeviceManager(this.A0G, C18P.A1Z(this.A0Y), this.A0R, this.A0Q, C18N.A1X(C4e7.A00(), 36320949288387581L));
        linkedDeviceManager.applinkErrorCallback = new C22446Alm(this, 32);
        this.A04 = linkedDeviceManager;
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.add(new JavaTransportAdapter(new C22371AkX(39, linkedDeviceManager, this)));
        this.A0C = AbstractC16950jO.A1P(c09hA1O);
        AbstractC42681u7.A02(null, null, new C22471AmB(linkedDeviceManager, (InterfaceC09350Kg) null, this, 15), this.A0c, 3);
        return C0Es.A00;
    }

    public static final void A04(Context context, HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        HeraHostSharedImpl heraHostSharedImpl;
        heraMessengerPluginImplementation.A0E = context;
        IHeraHost iHeraHost = heraMessengerPluginImplementation.A05;
        if (!(iHeraHost instanceof HeraHostSharedImpl) || (heraHostSharedImpl = (HeraHostSharedImpl) iHeraHost) == null) {
            WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "Can not attach UI context as call engine is not initialized.", (Throwable) null);
            return;
        }
        IHeraHostCallEngine engine = heraHostSharedImpl.engine;
        if (engine == null) {
            engine = heraHostSharedImpl.getEngine();
        }
        engine.setActivityContext(heraMessengerPluginImplementation.A0G);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00fb A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:111:0x00f4, B:112:0x00f7, B:114:0x00fb, B:115:0x0104, B:116:0x0105, B:117:0x0109, B:119:0x010f, B:120:0x0119, B:122:0x0128, B:124:0x012c, B:125:0x0135, B:126:0x0136, B:127:0x0140, B:128:0x014c), top: B:139:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0105 A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:111:0x00f4, B:112:0x00f7, B:114:0x00fb, B:115:0x0104, B:116:0x0105, B:117:0x0109, B:119:0x010f, B:120:0x0119, B:122:0x0128, B:124:0x012c, B:125:0x0135, B:126:0x0136, B:127:0x0140, B:128:0x014c), top: B:139:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C48M c48m;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation;
        RsysBridge rsysBridge;
        List list;
        if (C22712AqD.A02(27, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 27);
            }
        }
        Object obj = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                AbstractC50863Ofy.A1N(obj);
                c48m = this.A0e;
                c22712AqD.A01 = this;
                c22712AqD.A02 = fbUserSession;
                c22712AqD.A03 = c48m;
                c22712AqD.A00 = 1;
                if (c48m.Bej(c22712AqD) == c0ay) {
                    return c0ay;
                }
                heraMessengerPluginImplementation = this;
            } else if (i2 == 1) {
                c48m = (C48M) c22712AqD.A03;
                fbUserSession = (FbUserSession) c22712AqD.A02;
                heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c22712AqD.A01;
                AbstractC50863Ofy.A1N(obj);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c22712AqD.A02;
                    heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c22712AqD.A01;
                    try {
                        AbstractC50863Ofy.A1N(obj);
                        list = heraMessengerPluginImplementation.A0F;
                        if (list == null) {
                            C24750yX.A0O("alwaysOnTransports");
                            throw C0RU.createAndThrow();
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((ITransport) it.next()).start();
                        }
                        if (!C18N.A1X(C4e7.A00(), 2342163958501884922L)) {
                            RemoteRtcEndpointsMux remoteRtcEndpointsMux = heraMessengerPluginImplementation.A06;
                            if (remoteRtcEndpointsMux == null) {
                                C24750yX.A0O("rtcMux");
                                throw C0RU.createAndThrow();
                            }
                            remoteRtcEndpointsMux.setEndpointAvailability(1, 50, true, new BTR());
                        }
                        heraMessengerPluginImplementation.A0T.set(true);
                        WarpLog.Companion.m483i("Hera.MsgrPluginImpl", "Initialized!");
                        C0Es c0Es = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c22712AqD.A03;
                fbUserSession = (FbUserSession) c22712AqD.A02;
                heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c22712AqD.A01;
                try {
                    AbstractC50863Ofy.A1N(obj);
                    rsysBridge = (RsysBridge) AbstractC29061Hl.A06(fbUserSession, 100630);
                    heraMessengerPluginImplementation.A00 = rsysBridge;
                    c22712AqD.A01 = heraMessengerPluginImplementation;
                    c22712AqD.A02 = c48m;
                    c22712AqD.A03 = null;
                    c22712AqD.A00 = 3;
                    if (A00(fbUserSession, rsysBridge, heraMessengerPluginImplementation, c22712AqD) == c0ay) {
                        return c0ay;
                    }
                    list = heraMessengerPluginImplementation.A0F;
                    if (list == null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c48m.DGa(null);
                    throw th;
                }
            }
            if (heraMessengerPluginImplementation.A0T.get()) {
                WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "Hera plugin is already initialized.", (Throwable) null);
            } else if (AbstractC95784e6.A00(heraMessengerPluginImplementation.A0G)) {
                HeraNativeFlavor heraNativeFlavor = ((C8RY) C273418w.A0D(C8RY.A01)).A01() ? HeraNativeFlavor.STAGING : HeraNativeFlavor.LATEST;
                WarpLog.Companion companion = WarpLog.Companion;
                companion.m483i("Hera.MsgrPluginImpl", AnonymousClass001.A0Z(heraNativeFlavor, "Initializing Hera plugin with native flavor: ", AnonymousClass001.A0k()));
                HeraNativeLoader.INSTANCE.setFlavor(heraNativeFlavor);
                companion.m483i("Hera.MsgrPluginImpl", AbstractC10760Rg.A0Z("Hera Native Features: ", NativeFeatures.getDebugStats()));
                c22712AqD.A01 = heraMessengerPluginImplementation;
                c22712AqD.A02 = fbUserSession;
                c22712AqD.A03 = c48m;
                c22712AqD.A00 = 2;
                if (A02(heraMessengerPluginImplementation, c22712AqD) == c0ay) {
                    return c0ay;
                }
                rsysBridge = (RsysBridge) AbstractC29061Hl.A06(fbUserSession, 100630);
                heraMessengerPluginImplementation.A00 = rsysBridge;
                c22712AqD.A01 = heraMessengerPluginImplementation;
                c22712AqD.A02 = c48m;
                c22712AqD.A03 = null;
                c22712AqD.A00 = 3;
                if (A00(fbUserSession, rsysBridge, heraMessengerPluginImplementation, c22712AqD) == c0ay) {
                }
                list = heraMessengerPluginImplementation.A0F;
                if (list == null) {
                }
            } else {
                WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "Cannot initialize Hera plugin as it is not enabled.", (Throwable) null);
            }
            C0Es c0Es2 = C0Es.A00;
            c48m.DGa(null);
            return c0Es2;
        } catch (Throwable th3) {
            th = th3;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00dc A[Catch: all -> 0x0109, TryCatch #0 {all -> 0x0109, blocks: (B:118:0x00cf, B:119:0x00d2, B:121:0x00dc, B:122:0x00df, B:124:0x00e5, B:125:0x00e8, B:127:0x00f0, B:128:0x00f3, B:129:0x0103), top: B:138:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e5 A[Catch: all -> 0x0109, TryCatch #0 {all -> 0x0109, blocks: (B:118:0x00cf, B:119:0x00d2, B:121:0x00dc, B:122:0x00df, B:124:0x00e5, B:125:0x00e8, B:127:0x00f0, B:128:0x00f3, B:129:0x0103), top: B:138:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00f0 A[Catch: all -> 0x0109, TryCatch #0 {all -> 0x0109, blocks: (B:118:0x00cf, B:119:0x00d2, B:121:0x00dc, B:122:0x00df, B:124:0x00e5, B:125:0x00e8, B:127:0x00f0, B:128:0x00f3, B:129:0x0103), top: B:138:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        C48M c48m;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation;
        InterfaceC880948m interfaceC880948m;
        LinkedDeviceManager linkedDeviceManager;
        RsysBridge rsysBridge;
        if (C29007Dkx.A03(46, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 46);
            }
        }
        Object obj = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        try {
            if (i2 == 0) {
                AbstractC50863Ofy.A1N(obj);
                c48m = this.A0e;
                c29007Dkx.A01 = this;
                c29007Dkx.A02 = c48m;
                c29007Dkx.A00 = 1;
                if (c48m.Bej(c29007Dkx) == c0ay) {
                    return c0ay;
                }
                heraMessengerPluginImplementation = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c29007Dkx.A02;
                    heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c29007Dkx.A01;
                    try {
                        C0AX.A01(obj);
                        heraMessengerPluginImplementation.A05 = null;
                        C17700kr c17700kr = C17700kr.A00;
                        heraMessengerPluginImplementation.A0C = c17700kr;
                        interfaceC880948m = heraMessengerPluginImplementation.A0D;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                        heraMessengerPluginImplementation.A0D = null;
                        linkedDeviceManager = heraMessengerPluginImplementation.A04;
                        if (linkedDeviceManager != null) {
                            linkedDeviceManager.stop();
                        }
                        heraMessengerPluginImplementation.A04 = null;
                        heraMessengerPluginImplementation.A0F = c17700kr;
                        rsysBridge = heraMessengerPluginImplementation.A00;
                        if (rsysBridge != null) {
                            rsysBridge.A04();
                        }
                        heraMessengerPluginImplementation.A00 = null;
                        heraMessengerPluginImplementation.A0T.set(false);
                        WarpLog.Companion.m483i("Hera.MsgrPluginImpl", "Released!");
                        C0Es c0Es = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c29007Dkx.A02;
                heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) c29007Dkx.A01;
                C0AX.A01(obj);
            }
            if (heraMessengerPluginImplementation.A0T.get()) {
                C207459sy c207459sy = heraMessengerPluginImplementation.A01;
                if (c207459sy != null) {
                    InterfaceC880948m interfaceC880948m2 = c207459sy.A02;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    c207459sy.A02 = null;
                    c207459sy.A00 = null;
                    c207459sy.A01 = null;
                }
                A04(null, heraMessengerPluginImplementation);
                if (!C18N.A1X(C4e7.A00(), 2342163958501884922L)) {
                    RemoteRtcEndpointsMux remoteRtcEndpointsMux = heraMessengerPluginImplementation.A06;
                    if (remoteRtcEndpointsMux == null) {
                        C24750yX.A0O("rtcMux");
                        throw C0RU.createAndThrow();
                    }
                    remoteRtcEndpointsMux.setEndpointAvailability(1, 50, false, new BTR());
                }
                List list = heraMessengerPluginImplementation.A0F;
                if (list == null) {
                    C24750yX.A0O("alwaysOnTransports");
                    throw C0RU.createAndThrow();
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((ITransport) it.next()).stop();
                }
                IHeraHost iHeraHost = heraMessengerPluginImplementation.A05;
                if (iHeraHost != null) {
                    c29007Dkx.A01 = heraMessengerPluginImplementation;
                    c29007Dkx.A02 = c48m;
                    c29007Dkx.A00 = 2;
                    if (iHeraHost.release(c29007Dkx) == c0ay) {
                        return c0ay;
                    }
                }
                heraMessengerPluginImplementation.A05 = null;
                C17700kr c17700kr2 = C17700kr.A00;
                heraMessengerPluginImplementation.A0C = c17700kr2;
                interfaceC880948m = heraMessengerPluginImplementation.A0D;
                if (interfaceC880948m != null) {
                }
                heraMessengerPluginImplementation.A0D = null;
                linkedDeviceManager = heraMessengerPluginImplementation.A04;
                if (linkedDeviceManager != null) {
                }
                heraMessengerPluginImplementation.A04 = null;
                heraMessengerPluginImplementation.A0F = c17700kr2;
                rsysBridge = heraMessengerPluginImplementation.A00;
                if (rsysBridge != null) {
                }
                heraMessengerPluginImplementation.A00 = null;
                heraMessengerPluginImplementation.A0T.set(false);
                WarpLog.Companion.m483i("Hera.MsgrPluginImpl", "Released!");
            }
            C0Es c0Es2 = C0Es.A00;
            c48m.DGa(null);
            return c0Es2;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }
}
