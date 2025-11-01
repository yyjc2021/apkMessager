package p000X;

import android.content.Context;
import android.util.LruCache;
import android.util.Pair;
import com.facebook.proxygen.ConnectionParams;
import com.facebook.proxygen.EventBase;
import com.facebook.proxygen.FizzSettings;
import com.facebook.proxygen.HTTPThread;
import com.facebook.proxygen.MQTTClient;
import com.facebook.proxygen.MQTTClientFactory;
import com.facebook.proxygen.MQTTClientSettings;
import com.facebook.proxygen.PersistentSSLCacheSettings;
import com.facebook.proxygen.ProxygenRadioMeter;
import com.facebook.proxygen.RootCACallbacks;
import com.facebook.proxygen.SPDYTransportSettings;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SLO extends C14G {
    public static EventBase A0D;
    public static Thread A0E;
    public static final AtomicInteger A0F = new AtomicInteger();
    public Context A00;
    public C0M4 A01;
    public MQTTClientFactory A02;
    public ExecutorService A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public EventBase A0A;
    public MQTTClientSettings.Builder A0B;
    public ProxygenRadioMeter A0C;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[Catch: all -> 0x02fe, TryCatch #6 {all -> 0x02fe, blocks: (B:13:0x004d, B:15:0x0053, B:17:0x0057, B:19:0x005f, B:20:0x006d, B:23:0x0073, B:32:0x00c1, B:33:0x00c2, B:73:0x023d, B:34:0x00c4, B:36:0x00cf, B:37:0x00e6, B:39:0x00fa, B:40:0x0104, B:43:0x011a, B:51:0x013a, B:55:0x0144, B:57:0x0149, B:59:0x014e, B:46:0x0121, B:47:0x0127, B:60:0x0150, B:62:0x01ba, B:63:0x01dd, B:65:0x01f7, B:66:0x021f, B:67:0x022b, B:74:0x023e, B:75:0x023f, B:77:0x0245, B:69:0x022d, B:78:0x0257, B:80:0x027f, B:82:0x0293, B:84:0x02b4, B:88:0x02c0, B:91:0x02c8, B:93:0x02db, B:95:0x02df, B:96:0x02ea, B:90:0x02c6, B:89:0x02c3, B:83:0x02af), top: B:113:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0293 A[Catch: all -> 0x02fe, TryCatch #6 {all -> 0x02fe, blocks: (B:13:0x004d, B:15:0x0053, B:17:0x0057, B:19:0x005f, B:20:0x006d, B:23:0x0073, B:32:0x00c1, B:33:0x00c2, B:73:0x023d, B:34:0x00c4, B:36:0x00cf, B:37:0x00e6, B:39:0x00fa, B:40:0x0104, B:43:0x011a, B:51:0x013a, B:55:0x0144, B:57:0x0149, B:59:0x014e, B:46:0x0121, B:47:0x0127, B:60:0x0150, B:62:0x01ba, B:63:0x01dd, B:65:0x01f7, B:66:0x021f, B:67:0x022b, B:74:0x023e, B:75:0x023f, B:77:0x0245, B:69:0x022d, B:78:0x0257, B:80:0x027f, B:82:0x0293, B:84:0x02b4, B:88:0x02c0, B:91:0x02c8, B:93:0x02db, B:95:0x02df, B:96:0x02ea, B:90:0x02c6, B:89:0x02c3, B:83:0x02af), top: B:113:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02af A[Catch: all -> 0x02fe, TryCatch #6 {all -> 0x02fe, blocks: (B:13:0x004d, B:15:0x0053, B:17:0x0057, B:19:0x005f, B:20:0x006d, B:23:0x0073, B:32:0x00c1, B:33:0x00c2, B:73:0x023d, B:34:0x00c4, B:36:0x00cf, B:37:0x00e6, B:39:0x00fa, B:40:0x0104, B:43:0x011a, B:51:0x013a, B:55:0x0144, B:57:0x0149, B:59:0x014e, B:46:0x0121, B:47:0x0127, B:60:0x0150, B:62:0x01ba, B:63:0x01dd, B:65:0x01f7, B:66:0x021f, B:67:0x022b, B:74:0x023e, B:75:0x023f, B:77:0x0245, B:69:0x022d, B:78:0x0257, B:80:0x027f, B:82:0x0293, B:84:0x02b4, B:88:0x02c0, B:91:0x02c8, B:93:0x02db, B:95:0x02df, B:96:0x02ea, B:90:0x02c6, B:89:0x02c3, B:83:0x02af), top: B:113:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c3 A[Catch: all -> 0x02fe, TryCatch #6 {all -> 0x02fe, blocks: (B:13:0x004d, B:15:0x0053, B:17:0x0057, B:19:0x005f, B:20:0x006d, B:23:0x0073, B:32:0x00c1, B:33:0x00c2, B:73:0x023d, B:34:0x00c4, B:36:0x00cf, B:37:0x00e6, B:39:0x00fa, B:40:0x0104, B:43:0x011a, B:51:0x013a, B:55:0x0144, B:57:0x0149, B:59:0x014e, B:46:0x0121, B:47:0x0127, B:60:0x0150, B:62:0x01ba, B:63:0x01dd, B:65:0x01f7, B:66:0x021f, B:67:0x022b, B:74:0x023e, B:75:0x023f, B:77:0x0245, B:69:0x022d, B:78:0x0257, B:80:0x027f, B:82:0x0293, B:84:0x02b4, B:88:0x02c0, B:91:0x02c8, B:93:0x02db, B:95:0x02df, B:96:0x02ea, B:90:0x02c6, B:89:0x02c3, B:83:0x02af), top: B:113:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02db A[Catch: all -> 0x02fe, TryCatch #6 {all -> 0x02fe, blocks: (B:13:0x004d, B:15:0x0053, B:17:0x0057, B:19:0x005f, B:20:0x006d, B:23:0x0073, B:32:0x00c1, B:33:0x00c2, B:73:0x023d, B:34:0x00c4, B:36:0x00cf, B:37:0x00e6, B:39:0x00fa, B:40:0x0104, B:43:0x011a, B:51:0x013a, B:55:0x0144, B:57:0x0149, B:59:0x014e, B:46:0x0121, B:47:0x0127, B:60:0x0150, B:62:0x01ba, B:63:0x01dd, B:65:0x01f7, B:66:0x021f, B:67:0x022b, B:74:0x023e, B:75:0x023f, B:77:0x0245, B:69:0x022d, B:78:0x0257, B:80:0x027f, B:82:0x0293, B:84:0x02b4, B:88:0x02c0, B:91:0x02c8, B:93:0x02db, B:95:0x02df, B:96:0x02ea, B:90:0x02c6, B:89:0x02c3, B:83:0x02af), top: B:113:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02df A[Catch: all -> 0x02fe, TryCatch #6 {all -> 0x02fe, blocks: (B:13:0x004d, B:15:0x0053, B:17:0x0057, B:19:0x005f, B:20:0x006d, B:23:0x0073, B:32:0x00c1, B:33:0x00c2, B:73:0x023d, B:34:0x00c4, B:36:0x00cf, B:37:0x00e6, B:39:0x00fa, B:40:0x0104, B:43:0x011a, B:51:0x013a, B:55:0x0144, B:57:0x0149, B:59:0x014e, B:46:0x0121, B:47:0x0127, B:60:0x0150, B:62:0x01ba, B:63:0x01dd, B:65:0x01f7, B:66:0x021f, B:67:0x022b, B:74:0x023e, B:75:0x023f, B:77:0x0245, B:69:0x022d, B:78:0x0257, B:80:0x027f, B:82:0x0293, B:84:0x02b4, B:88:0x02c0, B:91:0x02c8, B:93:0x02db, B:95:0x02df, B:96:0x02ea, B:90:0x02c6, B:89:0x02c3, B:83:0x02af), top: B:113:0x004d }] */
    @Override // p000X.C14G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC261413y A00(C14L c14l) {
        String str;
        boolean z;
        boolean z2;
        ProxygenRadioMeter proxygenRadioMeter;
        C256111x c256111x;
        FizzSettings.Builder builder;
        int i;
        int i2;
        EventBase eventBase;
        if (this.A07) {
            Context context = this.A00;
            AbstractC93744aC.A17(context);
            if (this.A04) {
                if (this.A02 == null) {
                }
                super.A05 = "W";
                int i3 = c14l.A06;
                int i4 = c14l.A0M.get();
                MQTTClientFactory mQTTClientFactory = this.A02;
                C07900Ct c07900Ct = super.A01;
                z = this.A05;
                z2 = this.A06;
                proxygenRadioMeter = this.A0C;
                C255211o c255211o = super.A02;
                C256712d c256712d = super.A03;
                C59136Tix c59136Tix = new C59136Tix();
                c59136Tix.A01 = c255211o;
                c59136Tix.A03 = c14l;
                c59136Tix.A02 = c256712d;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ExecutorService executorService = this.A03;
                C59154TjI c59154TjI = new C59154TjI();
                C59138Tiz c59138Tiz = new C59138Tiz(c59154TjI);
                c59154TjI.A03 = c59138Tiz;
                c59154TjI.A04 = c07900Ct;
                c59154TjI.A01 = c59136Tix;
                if (z2) {
                }
                c59154TjI.A05 = c256111x;
                ConnectionParams connectionParams = new ConnectionParams();
                connectionParams.publishFormat = i3 == 1 ? i3 != 2 ? ConnectionParams.PublishFormat.RAW : ConnectionParams.PublishFormat.ZLIB_OPTIONAL : ConnectionParams.PublishFormat.ZLIB;
                connectionParams.keepaliveSecs = i4;
                connectionParams.clientId = "";
                connectionParams.enableTopicEncoding = true;
                MQTTClient mQTTClient = new MQTTClient(mQTTClientFactory, c59138Tiz, connectionParams);
                if (proxygenRadioMeter != null) {
                }
                if (z) {
                }
                mQTTClient.init();
                C57140Sgs c57140Sgs = new C57140Sgs();
                c57140Sgs.A02 = false;
                c57140Sgs.A00 = mQTTClient;
                c57140Sgs.A01 = executorService;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59154TjI.A00 = c57140Sgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59154TjI;
            }
            try {
                C20050pB.loadLibrary("fb");
                C20050pB.loadLibrary("liger");
                C20050pB.loadLibrary("whistle");
                this.A04 = true;
                try {
                    if (this.A02 == null) {
                        if (this.A08) {
                            C0M4 c0m4 = this.A01;
                            if (c0m4.get() != null) {
                                this.A0A = ((C59012lW) ((InterfaceC75703dU) c0m4.get())).A08.mEventBase;
                            }
                        }
                        if (this.A0A == null) {
                            synchronized (SLO.class) {
                                try {
                                    if (A0D == null) {
                                        HTTPThread hTTPThread = new HTTPThread();
                                        Thread thread = new Thread(hTTPThread, AbstractC10760Rg.A0V("Whistle-EVB-", A0F.incrementAndGet()));
                                        thread.setPriority(c14l.A08);
                                        thread.start();
                                        hTTPThread.waitForInitialization();
                                        Pair pairCreate = Pair.create(hTTPThread.getEventBase(), thread);
                                        A0D = (EventBase) pairCreate.first;
                                        A0E = (Thread) pairCreate.second;
                                    } else {
                                        Preconditions.checkNotNull(A0E);
                                        A0E.setPriority(c14l.A08);
                                    }
                                    eventBase = A0D;
                                } finally {
                                }
                            }
                            this.A0A = eventBase;
                        }
                        MQTTClientSettings.Builder builder2 = new MQTTClientSettings.Builder();
                        this.A0B = builder2;
                        if (this.A09) {
                            int i5 = 0;
                            String property = System.getProperty(C18M.A00(455));
                            String property2 = System.getProperty(C18M.A00(197));
                            try {
                                String property3 = System.getProperty(C18M.A00(198));
                                Preconditions.checkNotNull(property3);
                                i = Integer.parseInt(property3);
                            } catch (NumberFormatException unused) {
                                property2 = "";
                                i = 0;
                            }
                            String property4 = System.getProperty(C18M.A00(199));
                            try {
                                String property5 = System.getProperty(C18M.A00(200));
                                Preconditions.checkNotNull(property5);
                                i2 = Integer.parseInt(property5);
                            } catch (NumberFormatException unused2) {
                                property4 = "";
                                i2 = 0;
                            }
                            if (property2 == null || property2.equals("")) {
                                property2 = System.getProperty("proxyHost");
                                try {
                                    String property6 = System.getProperty("proxyPort");
                                    Preconditions.checkNotNull(property6);
                                    i5 = Integer.parseInt(property6);
                                } catch (NumberFormatException unused3) {
                                    property2 = "";
                                }
                            } else {
                                i5 = i;
                            }
                            if (property4 == null || property4.equals("")) {
                                i2 = i5;
                                property4 = property2;
                            }
                            if (property2 != null) {
                                builder2.setProxySettings(property2, i5);
                            }
                            if (property4 != null) {
                                builder2.setSecureProxySettings(property4, i2);
                            }
                            if (property != null) {
                                builder2.bypassProxyDomains = property;
                            }
                        }
                        MQTTClientSettings.Builder builder3 = this.A0B;
                        builder3.zlibCompression = true;
                        builder3.verifyCertificates = true;
                        builder3.connectTimeout = c14l.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        builder3.pingRespTimeout = 0;
                        MQTTClientSettings mQTTClientSettingsBuild = builder3.build();
                        String str2 = c14l.A0H;
                        boolean z3 = c14l.A0N;
                        int i6 = c14l.A02;
                        SPDYTransportSettings sPDYTransportSettings = new SPDYTransportSettings();
                        sPDYTransportSettings.mergeHostCname = str2;
                        sPDYTransportSettings.enableConnectionMerge = false;
                        sPDYTransportSettings.enableCustomTransactionTimeout = z3;
                        sPDYTransportSettings.customTransactionTimeoutInSeconds = i6;
                        MQTTClientFactory mQTTClientFactory2 = new MQTTClientFactory(this.A0A, this.A03, mQTTClientSettingsBuild, new RootCACallbacks() { // from class: X.3TB
                            @Override // com.facebook.proxygen.RootCACallbacks
                            public byte[][] getSystemRootCAs() {
                                return new C59092lf().A01();
                            }
                        });
                        mQTTClientFactory2.mPersistentSSLCacheSettings = new PersistentSSLCacheSettings(new File(context.getCacheDir(), "WhistleTls.store").toString(), 10, MapboxConstants.ANIMATION_DURATION_SHORT, false);
                        mQTTClientFactory2.mPersistentDNSCacheSettings = new PersistentSSLCacheSettings(new File(context.getCacheDir(), "WhistleDns.store").toString(), 20, MapboxConstants.ANIMATION_DURATION_SHORT, false);
                        if (c14l.A0O) {
                            PersistentSSLCacheSettings persistentSSLCacheSettings = new PersistentSSLCacheSettings(new File(context.getCacheDir(), "WhistleFizz.store").toString(), 30, MapboxConstants.ANIMATION_DURATION_SHORT, false);
                            builder = new FizzSettings.Builder();
                            builder.enabled = true;
                            builder.persistentCacheEnabled = true;
                            builder.cacheSettings = persistentSSLCacheSettings;
                            builder.sendEarlyData = true;
                        } else {
                            builder = new FizzSettings.Builder();
                            builder.enabled = false;
                        }
                        mQTTClientFactory2.mFizzSettings = builder.build();
                        mQTTClientFactory2.mSPDYTransportSettings = sPDYTransportSettings;
                        mQTTClientFactory2.mTopicExtensionSupported = c14l.A0T;
                        mQTTClientFactory2.mEnableLargePayload = c14l.A0P;
                        this.A02 = mQTTClientFactory2;
                        C0M4 c0m42 = this.A01;
                        if (c0m42.get() != null) {
                            this.A02.mPersistentCachesExecutor = (Executor) ((C59012lW) ((InterfaceC75703dU) c0m42.get())).A06.get();
                            this.A02.mDnsResolverExecutor = (Executor) ((C59012lW) ((InterfaceC75703dU) c0m42.get())).A03.get();
                        }
                        this.A02.init();
                        C256712d c256712d2 = super.A03;
                        C59150TjE c59150TjE = new C59150TjE(this);
                        synchronized (c256712d2) {
                            try {
                                c256712d2.A07.add(c59150TjE);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (c0m42.get() != null) {
                            this.A0C = (ProxygenRadioMeter) ((C59012lW) ((InterfaceC75703dU) c0m42.get())).A07.get();
                        }
                    }
                    super.A05 = "W";
                    int i32 = c14l.A06;
                    int i42 = c14l.A0M.get();
                    MQTTClientFactory mQTTClientFactory3 = this.A02;
                    C07900Ct c07900Ct2 = super.A01;
                    z = this.A05;
                    z2 = this.A06;
                    proxygenRadioMeter = this.A0C;
                    C255211o c255211o2 = super.A02;
                    C256712d c256712d3 = super.A03;
                    C59136Tix c59136Tix2 = new C59136Tix();
                    c59136Tix2.A01 = c255211o2;
                    c59136Tix2.A03 = c14l;
                    c59136Tix2.A02 = c256712d3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ExecutorService executorService2 = this.A03;
                    C59154TjI c59154TjI2 = new C59154TjI();
                    C59138Tiz c59138Tiz2 = new C59138Tiz(c59154TjI2);
                    c59154TjI2.A03 = c59138Tiz2;
                    c59154TjI2.A04 = c07900Ct2;
                    c59154TjI2.A01 = c59136Tix2;
                    if (z2) {
                        c256111x = new C256111x();
                    } else {
                        C255211o c255211o3 = c59136Tix2.A01;
                        C255511r c255511r = new C255511r();
                        c255511r.A00 = 0L;
                        c255511r.A01 = new LruCache(100);
                        c255511r.A03 = c255211o3;
                        c255511r.A02 = c07900Ct2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c256111x = c255511r;
                    }
                    c59154TjI2.A05 = c256111x;
                    ConnectionParams connectionParams2 = new ConnectionParams();
                    connectionParams2.publishFormat = i32 == 1 ? i32 != 2 ? ConnectionParams.PublishFormat.RAW : ConnectionParams.PublishFormat.ZLIB_OPTIONAL : ConnectionParams.PublishFormat.ZLIB;
                    connectionParams2.keepaliveSecs = i42;
                    connectionParams2.clientId = "";
                    connectionParams2.enableTopicEncoding = true;
                    MQTTClient mQTTClient2 = new MQTTClient(mQTTClientFactory3, c59138Tiz2, connectionParams2);
                    if (proxygenRadioMeter != null) {
                        mQTTClient2.mRadioMeter = proxygenRadioMeter;
                    }
                    if (z) {
                        mQTTClient2.mLogger = c59136Tix2;
                        C59137Tiy c59137Tiy = new C59137Tiy();
                        c59154TjI2.A02 = c59137Tiy;
                        mQTTClient2.mByteEventLogger = c59137Tiy;
                    }
                    mQTTClient2.init();
                    C57140Sgs c57140Sgs2 = new C57140Sgs();
                    c57140Sgs2.A02 = false;
                    c57140Sgs2.A00 = mQTTClient2;
                    c57140Sgs2.A01 = executorService2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59154TjI2.A00 = c57140Sgs2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c59154TjI2;
                } catch (Throwable th2) {
                    C18960nH.A0J("WhistleCoreBuilder", "Whistle: Failed to create whistle factory", th2);
                    C255211o c255211o4 = super.A02;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("reason", "Whistle: Failed to create whistle factory");
                    mapA0w.put("throwable", th2.toString());
                    c255211o4.A0H("whistle_failure", mapA0w);
                    str = "FC";
                }
            } catch (Throwable th3) {
                C18960nH.A0J("WhistleCoreBuilder", "Whistle: JNI load failed", th3);
                C255211o c255211o5 = super.A02;
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.put("reason", "Whistle: JNI load failed");
                mapA0w2.put("throwable", th3.toString());
                c255211o5.A0H("whistle_failure", mapA0w2);
                str = "LF";
            }
        } else {
            str = "D";
        }
        super.A05 = str;
        return null;
    }
}
