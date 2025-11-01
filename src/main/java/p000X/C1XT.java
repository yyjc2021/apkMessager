package p000X;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.advancedcryptotransport.api.impl.service.AdvancedCryptoTransportNotificationService;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.BuildConfig;
import com.meta.common.appcontext.AppContext;
import com.msys.mci.networkMCFBridgejniDispatcher;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.1XT */
/* loaded from: classes2.dex */
public final class C1XT {
    public C32781af A00;
    public final Handler A01;
    public final C32771ae A02;
    public final C4GV A03;
    public final FbUserSession A04;
    public final FbNetworkManager A05;
    public final InterfaceC17960lN A06;
    public final C1XE A07;
    public final C1XL A0A;
    public final C1XN A0B;
    public final C1XI A0C;
    public final C1XQ A0D;
    public final C30771Po A0E;
    public final C4GJ A0G;
    public final AccountSession A0H;
    public final C4BH A0K;
    public final C1XD A0L;
    public final C02S A0M;
    public final C27661Am A0N;
    public final MessagingPerformanceLogger A0P;
    public final C1XP A0R;
    public final C30341Nf A0S;
    public final InterfaceC12750aj A0T;
    public final C1SN A0Q = C1SM.A00();
    public final C0M4 A09 = new C271818c(16822);
    public final C0M4 A0O = new C271818c(32976);
    public final C0M4 A08 = new C271818c(16494);
    public final InterfaceC76223ei A0F = new C62622sW(this, 15);
    public final C4BH A0J = new C62412sB(this, 3);
    public final C4BH A0I = new C62412sB(this, 4);

    public C1XT(C1XD c1xd, FbUserSession fbUserSession, FbNetworkManager fbNetworkManager, InterfaceC17960lN interfaceC17960lN, C02S c02s, C27661Am c27661Am, C1XE c1xe, MessagingPerformanceLogger messagingPerformanceLogger, C1XL c1xl, C1XN c1xn, C1XH c1xh, C1XP c1xp, C1XI c1xi, C1XQ c1xq, C1S1 c1s1, C30341Nf c30341Nf, C30771Po c30771Po, C4GJ c4gj, AccountSession accountSession, InterfaceC12750aj interfaceC12750aj) {
        C1XV c1xv = new C1XV(this);
        this.A03 = c1xv;
        this.A0K = new C62412sB(this, 5);
        this.A0H = accountSession;
        this.A04 = fbUserSession;
        this.A0G = c4gj;
        this.A0L = c1xd;
        this.A0N = c27661Am;
        this.A0M = c02s;
        this.A07 = c1xe;
        this.A0S = c30341Nf;
        this.A0P = messagingPerformanceLogger;
        this.A0A = c1xl;
        this.A0B = c1xn;
        this.A0C = c1xi;
        this.A0T = interfaceC12750aj;
        this.A0E = c30771Po;
        this.A05 = fbNetworkManager;
        this.A01 = new Handler(Looper.getMainLooper());
        this.A06 = interfaceC17960lN;
        this.A0R = c1xp;
        this.A0D = c1xq;
        boolean zA0A = C30341Nf.A0A();
        if (zA0A) {
            C1XW.A00(fbUserSession);
        }
        interfaceC12750aj.get();
        String strA01 = c1s1.A01();
        String strA012 = c1s1.A01();
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        boolean zAcD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36315022229710170L);
        String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36877972183188327L);
        boolean zA01 = C30341Nf.A01();
        boolean zA03 = C30341Nf.A03();
        C30341Nf.A04();
        C32741ab c32741ab = new C32741ab(strA01, strA012, strBGU, zAcD, zA01, zA0A, zA03, c30341Nf.A0E(), C30341Nf.A0B(), ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36313789589495500L), C30341Nf.A06(), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322212006808255L), ((MobileConfigUnsafeContext) c1xh.A00).Ac4(36315726624663664L), ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36322212008446671L, true));
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36879136119063482L);
        C24750yX.A0C(strBGD);
        strBGD = strBGD.isEmpty() ? BuildConfig.VERSION_NAME : strBGD;
        String string = c02s.A00.toString();
        C32761ad c32761ad = ((C32751ac) C1Y5.A00("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_appplatform_AppPlatformOverriderInterfaceSpec", "All", new Object[0])).A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c32761ad.A00;
        c1ye.A05("messaging.tincan.tincanoverwamsys.appplatform.AppPlatformOverriderInterfaceSpec", "getPlatform");
        c1ye.A00();
        C32771ae c32771ae = new C32771ae(strBGD, C0RG.A00, string);
        this.A02 = c32771ae;
        C32781af c32781af = C32781af.$redex_init_class;
        this.A00 = new C32781af(AppContext.A01(), c32771ae, c32741ab, c1xv, c1xd, accountSession, !BackgroundStartupDetector.Companion.A07() ? 1 : 0);
        LockBoxStorageManager.setEntryLogger((C48P) AbstractC272018e.A05(67299), (InterfaceC877846v) AbstractC272018e.A05(67300));
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310632784462835L)) {
            A01(this);
        }
    }

    public static void A00(C1XT c1xt) {
        FbUserSession fbUserSession = c1xt.A04;
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316229116046278L)) {
            C78743lH c78743lH = (C78743lH) c1xt.A0O.get();
            Context contextA01 = AppContext.A01;
            if (contextA01 == null) {
                contextA01 = AppContext.A01();
            }
            C78883la c78883la = c78743lH.A00;
            synchronized (c78883la) {
                if (c78883la.A0B == -1) {
                    C18960nH.A0F("AdvancedCryptoTransportNotificationServiceLauncher", "Ignore service stop. Service not started.");
                } else {
                    long jNow = c78883la.A00 - (c78883la.A07.now() - c78883la.A0B);
                    C18960nH.A0O("AdvancedCryptoTransportNotificationServiceLauncher", "wait %d ms to stop service.", Long.valueOf(jNow));
                    c78883la.A0B = -1L;
                    if (jNow > 0) {
                        c78883la.A05.postDelayed(c78883la.A0A, jNow);
                    } else {
                        C18O.A0M().A0J(contextA01, C18N.A0E(contextA01, AdvancedCryptoTransportNotificationService.class));
                    }
                }
            }
            return;
        }
        Application applicationA00 = AppContext.A00;
        if (applicationA00 == null) {
            applicationA00 = AppContext.A00();
        }
        C57342hY c57342hY = C57322hW.A00(applicationA00, fbUserSession).A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c57342hY.A02;
        c1ye.A05("messaging.tincan.tincanoverwamsys.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerInterfaceSpec", "notifyOfflineQueueCompletedWithWorkManager");
        try {
            if (C57342hY.A00(c57342hY)) {
                try {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.tincan.tincanoverwamsys.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation", "notifyOfflineQueueCompletedWithWorkManager");
                    try {
                        synchronized (C57362hb.class) {
                            HashSet hashSet = C57362hb.A00;
                            hashSet.size();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                ((SettableFuture) it.next()).set(new C111405Ki());
                            }
                            hashSet.clear();
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @NeverInline
    public static void A01(C1XT c1xt) {
        ((C56342fP) C1C7.A04(c1xt.A04, 68256)).A00(c1xt.A0H);
    }

    public C2AC A02(PeerDevice peerDevice) {
        C32781af c32781af = this.A00;
        String str = peerDevice.A07;
        String str2 = peerDevice.A08;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        C62912sz c62912sz = new C62912sz(c32781af, settableFutureA0f, 1);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c62912sz);
        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C58993TgQ(c1xd, mailboxFutureImplA06, str, str2));
        return C2AA.A00(new C64812we(this, 1), settableFutureA0f, C26G.A01);
    }

    public SettableFuture A03() {
        C32781af c32781af = this.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new ECY(c1xd, mailboxFutureImplA04, 1));
        mailboxFutureImplA04.D4A(new C62912sz(c32781af, settableFutureA0f, 4));
        return settableFutureA0f;
    }

    public SettableFuture A04() {
        C32781af c32781af = this.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        C28284DTe c28284DTe = new C28284DTe(settableFutureA0f, c32781af, 7);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c28284DTe);
        if (!interfaceExecutorC879147rA0I.CtE(new C56234Ryi(c1xd, mailboxFutureImplA06, 1))) {
            mailboxFutureImplA06.A08();
        }
        return settableFutureA0f;
    }

    public SettableFuture A05(int i, long j) {
        C32781af c32781af = this.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        C28284DTe c28284DTe = new C28284DTe(settableFutureA0f, c32781af, 8);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28284DTe);
        if (!interfaceExecutorC879147rARm.CtE(new S1L(i, 0, j, c1xd, mailboxFutureImplA06))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }

    @NeverInline
    public SettableFuture A06(long j) {
        C32781af c32781af = this.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        C62912sz c62912sz = new C62912sz(c32781af, settableFutureA0f, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1xd, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c62912sz);
        if (!interfaceExecutorC879147rA0P.CtE(new C56245Ryu(0, j, c1xd, mailboxFutureImplA06))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:196:0x0090 A[Catch: InterruptedException | ExecutionException -> 0x03ba, TryCatch #0 {InterruptedException | ExecutionException -> 0x03ba, blocks: (B:180:0x003a, B:182:0x003e, B:184:0x0047, B:185:0x004a, B:187:0x0050, B:188:0x005b, B:190:0x007a, B:191:0x007c, B:193:0x0085, B:194:0x0088, B:196:0x0090, B:197:0x009a, B:306:0x02ee, B:306:0x02ee, B:308:0x0308, B:308:0x0308, B:310:0x0319, B:310:0x0319, B:311:0x031c, B:311:0x031c, B:313:0x0352, B:313:0x0352, B:319:0x0385, B:319:0x0385, B:314:0x035c, B:314:0x035c, B:316:0x0364, B:316:0x0364, B:317:0x0372, B:317:0x0372, B:318:0x037e, B:318:0x037e, B:199:0x009f, B:201:0x00a3, B:202:0x00a6, B:205:0x00b0, B:208:0x00ba, B:213:0x00d6, B:214:0x00e8, B:216:0x00f0, B:218:0x00f8, B:220:0x0100, B:223:0x010a, B:225:0x010e, B:225:0x010e, B:326:0x03b9, B:326:0x03b9, B:226:0x010f, B:226:0x010f, B:229:0x011c, B:229:0x011c, B:231:0x0137, B:231:0x0137, B:234:0x014f, B:234:0x014f, B:237:0x0155, B:237:0x0155, B:240:0x015b, B:240:0x015b, B:243:0x0161, B:243:0x0161, B:245:0x0167, B:245:0x0167, B:246:0x0169, B:246:0x0169, B:248:0x0173, B:248:0x0173, B:249:0x0175, B:249:0x0175, B:252:0x0181, B:252:0x0181, B:254:0x0191, B:254:0x0191, B:258:0x019b, B:258:0x019b, B:259:0x019d, B:259:0x019d, B:293:0x027a, B:293:0x027a, B:295:0x02cc, B:295:0x02cc, B:296:0x02cf, B:296:0x02cf, B:298:0x02d6, B:298:0x02d6, B:262:0x01c1, B:262:0x01c1, B:265:0x01d9, B:265:0x01d9, B:268:0x01df, B:268:0x01df, B:271:0x01e5, B:271:0x01e5, B:274:0x01eb, B:274:0x01eb, B:276:0x01f1, B:276:0x01f1, B:277:0x01f3, B:277:0x01f3, B:279:0x01fd, B:279:0x01fd, B:280:0x01ff, B:280:0x01ff, B:282:0x0209, B:282:0x0209, B:284:0x0217, B:284:0x0217, B:288:0x0221, B:288:0x0221, B:289:0x0223, B:289:0x0223, B:292:0x0245, B:292:0x0245, B:324:0x03b2, B:324:0x03b2), top: B:333:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x037e A[Catch: InterruptedException | ExecutionException -> 0x03ba, InterruptedException | ExecutionException -> 0x03ba, TryCatch #0 {InterruptedException | ExecutionException -> 0x03ba, blocks: (B:180:0x003a, B:182:0x003e, B:184:0x0047, B:185:0x004a, B:187:0x0050, B:188:0x005b, B:190:0x007a, B:191:0x007c, B:193:0x0085, B:194:0x0088, B:196:0x0090, B:197:0x009a, B:306:0x02ee, B:306:0x02ee, B:308:0x0308, B:308:0x0308, B:310:0x0319, B:310:0x0319, B:311:0x031c, B:311:0x031c, B:313:0x0352, B:313:0x0352, B:319:0x0385, B:319:0x0385, B:314:0x035c, B:314:0x035c, B:316:0x0364, B:316:0x0364, B:317:0x0372, B:317:0x0372, B:318:0x037e, B:318:0x037e, B:199:0x009f, B:201:0x00a3, B:202:0x00a6, B:205:0x00b0, B:208:0x00ba, B:213:0x00d6, B:214:0x00e8, B:216:0x00f0, B:218:0x00f8, B:220:0x0100, B:223:0x010a, B:225:0x010e, B:225:0x010e, B:326:0x03b9, B:326:0x03b9, B:226:0x010f, B:226:0x010f, B:229:0x011c, B:229:0x011c, B:231:0x0137, B:231:0x0137, B:234:0x014f, B:234:0x014f, B:237:0x0155, B:237:0x0155, B:240:0x015b, B:240:0x015b, B:243:0x0161, B:243:0x0161, B:245:0x0167, B:245:0x0167, B:246:0x0169, B:246:0x0169, B:248:0x0173, B:248:0x0173, B:249:0x0175, B:249:0x0175, B:252:0x0181, B:252:0x0181, B:254:0x0191, B:254:0x0191, B:258:0x019b, B:258:0x019b, B:259:0x019d, B:259:0x019d, B:293:0x027a, B:293:0x027a, B:295:0x02cc, B:295:0x02cc, B:296:0x02cf, B:296:0x02cf, B:298:0x02d6, B:298:0x02d6, B:262:0x01c1, B:262:0x01c1, B:265:0x01d9, B:265:0x01d9, B:268:0x01df, B:268:0x01df, B:271:0x01e5, B:271:0x01e5, B:274:0x01eb, B:274:0x01eb, B:276:0x01f1, B:276:0x01f1, B:277:0x01f3, B:277:0x01f3, B:279:0x01fd, B:279:0x01fd, B:280:0x01ff, B:280:0x01ff, B:282:0x0209, B:282:0x0209, B:284:0x0217, B:284:0x0217, B:288:0x0221, B:288:0x0221, B:289:0x0223, B:289:0x0223, B:292:0x0245, B:292:0x0245, B:324:0x03b2, B:324:0x03b2), top: B:333:0x003a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07() throws NumberFormatException {
        String str;
        String strA13;
        boolean z;
        int i;
        MailboxFutureImpl mailboxFutureImplA04;
        Map mapA02;
        JSONObject jSONObject;
        String strOptString;
        C51742Qx c51742Qx;
        C51742Qx c51742Qx2;
        int i2;
        C1XL c1xl = this.A0A;
        C0M4 c0m4 = c1xl.A00.A00;
        c1xl.A02((UserFlowLogger) c0m4.get(), "secure_message_mailbox");
        C1SN c1sn = this.A0Q;
        FbUserSession fbUserSession = this.A04;
        List list = c1sn.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC90274Jd) it.next()).Bu9();
            }
        }
        this.A0P.A0h("wa_msys_connect_begin");
        try {
            C32781af c32781af = this.A00;
            if (c32781af == null) {
                Preconditions.checkNotNull(c32781af);
                throw C0RU.createAndThrow();
            }
            AbstractC33361bp.A00();
            if (C30341Nf.A0A()) {
                C1XW.A00(fbUserSession);
            }
            if (!C30341Nf.A0C(fbUserSession)) {
                this.A0D.A00(this.A0H, C30341Nf.A03());
            }
            C24750yX.A0G(fbUserSession, 0);
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322212007725767L);
            SettableFuture settableFuture = new SettableFuture();
            if (c32781af.A0B) {
                c51742Qx = C51742Qx.A06;
            } else {
                if (!c32781af.A0A) {
                    String strA01 = EndToEnd.A01("e2e_android_messenger_wa_sandbox.ports.regfb", false, false);
                    if (strA01 == null) {
                        strA01 = "22222";
                    }
                    String strA012 = EndToEnd.A01("e2e_android_messenger_wa_sandbox.protocol.regfb", false, false);
                    if (strA012 == null) {
                        strA012 = "http";
                    }
                    String strA013 = EndToEnd.A01("e2e_android_messenger_wa_sandbox.hostname", false, false);
                    String strA014 = EndToEnd.A01("e2e_android_messenger_wa_sandbox.ports.chatd", false, false);
                    if (strA013 == null || strA014 == null) {
                        str = null;
                        strA13 = null;
                        z = false;
                        i = 0;
                    } else {
                        i = Integer.parseInt(strA014);
                        strA13 = AbstractC10760Rg.A13(strA012, "://", strA013, ":", strA01, "/v2/fb_register_v2?");
                        str = "mme-test.whatsapp.net";
                        z = true;
                    }
                    if (EndToEnd.A01("ig.e2e.e2e_igid", false, false) != null && (mapA02 = EndToEnd.A02()) != null && (jSONObject = (JSONObject) mapA02.get("/settings/sandbox/web/sandbox")) != null && (strOptString = jSONObject.optString("value")) != null) {
                        synchronized (C2TS.class) {
                            try {
                                networkMCFBridgejniDispatcher.MCISetSandboxDomainNative(strOptString);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    c32781af.A0A = true;
                    C32781af.A02(c32781af);
                    String str2 = Build.MODEL;
                    String str3 = XplatRemoteAsset.UNKNOWN;
                    if (str2 == null) {
                        str2 = XplatRemoteAsset.UNKNOWN;
                    }
                    C32741ab c32741ab = c32781af.A05;
                    boolean z2 = c32741ab.A0A;
                    C18960nH.A0O("AdvancedCryptoTransport", "[not an error] Calling MailboxAdvancedCryptoTransport.login() shouldUseMEMLogin=%s", Boolean.valueOf(z2));
                    C62912sz c62912sz = new C62912sz(c32781af, settableFuture, 2);
                    if (!zAc4) {
                        C1XD c1xd = c32781af.A06;
                        C32771ae c32771ae = c32781af.A04;
                        List list2 = c32771ae.A02;
                        String str4 = c32771ae.A01;
                        String str5 = Build.MANUFACTURER;
                        if (str5 == null) {
                            str5 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str6 = Build.DISPLAY;
                        if (str6 == null) {
                            str6 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str7 = Build.BOARD;
                        if (str7 == null) {
                            str7 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str8 = Build.VERSION.RELEASE;
                        if (str8 != null) {
                            str3 = str8;
                        }
                        Locale locale = Locale.getDefault();
                        if (locale == null) {
                            locale = AbstractC69243Ex.A00;
                        }
                        String country = locale.getCountry();
                        Locale locale2 = Locale.getDefault();
                        if (locale2 == null) {
                            locale2 = AbstractC69243Ex.A00;
                        }
                        String language = locale2.getLanguage();
                        boolean zA1O = AnonymousClass001.A1O(c32781af.A03);
                        boolean z3 = c32741ab.A03;
                        boolean z4 = c32741ab.A09;
                        Long lA0Z = C18O.A0Z();
                        if (!z) {
                            boolean z5 = c32741ab.A04;
                            if (str == null) {
                                str = c32741ab.A02;
                            }
                            boolean zIsRunningEndToEndTest = EndToEnd.isRunningEndToEndTest();
                            String str9 = c32741ab.A01;
                            String str10 = c32741ab.A00;
                            String strA00 = AbstractC40451pf.A00(c32781af.A00);
                            Integer numValueOf = Integer.valueOf(i);
                            Integer numValueOf2 = Integer.valueOf(C17890lF.A00().A05() ? 0 : 4);
                            boolean z6 = c32741ab.A0B;
                            boolean z7 = c32741ab.A08;
                            boolean z8 = c32741ab.A0D;
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1xd, 2);
                            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Gy5(c1xd, mailboxFutureImplA04, 9, lA0Z, numValueOf, numValueOf2, 30L, 0, str4, str5, str2, str6, str7, str3, country, language, str, str9, str10, strA00, strA013, strA13, list2, zA1O, z3, z4, z, z5, zIsRunningEndToEndTest, z6, z7, z8, z2), false);
                        }
                        c51742Qx2 = (C51742Qx) settableFuture.get();
                        if (c51742Qx2 == null) {
                        }
                        this.A0G.A09(new C62232rt(this, 16));
                        SessionedNotificationCenter sessionedNotificationCenter = this.A0H.getSessionedNotificationCenter();
                        sessionedNotificationCenter.addObserver(this.A0I, "MSMMigratedTincanThreadNotification", 2, null);
                        sessionedNotificationCenter.addObserver(this.A0K, "MEMOfflineHandlingCompletionNotification", 1, null);
                        sessionedNotificationCenter.addObserver(this.A0J, "MEMOnScreenDisplayNotification", 1, null);
                    }
                    C1XD c1xd2 = c32781af.A06;
                    C32771ae c32771ae2 = c32781af.A04;
                    List list3 = c32771ae2.A02;
                    String str11 = c32771ae2.A01;
                    String str12 = Build.MANUFACTURER;
                    if (str12 == null) {
                        str12 = XplatRemoteAsset.UNKNOWN;
                    }
                    String str13 = Build.DISPLAY;
                    if (str13 == null) {
                        str13 = XplatRemoteAsset.UNKNOWN;
                    }
                    String str14 = Build.BOARD;
                    if (str14 == null) {
                        str14 = XplatRemoteAsset.UNKNOWN;
                    }
                    String str15 = Build.VERSION.RELEASE;
                    if (str15 == null) {
                        str15 = XplatRemoteAsset.UNKNOWN;
                    }
                    Locale locale3 = Locale.getDefault();
                    if (locale3 == null) {
                        locale3 = AbstractC69243Ex.A00;
                    }
                    String country2 = locale3.getCountry();
                    Locale locale4 = Locale.getDefault();
                    if (locale4 == null) {
                        locale4 = AbstractC69243Ex.A00;
                    }
                    String language2 = locale4.getLanguage();
                    boolean z9 = c32781af.A03 == 0;
                    boolean z10 = c32741ab.A03;
                    boolean z11 = c32741ab.A09;
                    if (!z) {
                        boolean z12 = c32741ab.A04;
                        if (str == null) {
                            str = c32741ab.A02;
                        }
                        boolean zIsRunningEndToEndTest2 = EndToEnd.isRunningEndToEndTest();
                        String str16 = c32741ab.A01;
                        String str17 = c32741ab.A00;
                        String strA002 = AbstractC40451pf.A00(c32781af.A00);
                        Integer numValueOf3 = Integer.valueOf(i);
                        Integer numValueOf4 = Integer.valueOf(C17890lF.A00().A05() ? 0 : 4);
                        boolean z13 = c32741ab.A0B;
                        boolean z14 = c32741ab.A08;
                        boolean z15 = c32741ab.A0D;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd2.mMailboxApiHandleMetaProvider.ARm(1);
                        mailboxFutureImplA04 = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        if (!interfaceExecutorC879147rARm.CtE(new C40511pl(c1xd2, mailboxFutureImplA04, 9, 0L, numValueOf3, numValueOf4, 30L, 0, str11, str12, str2, str13, str14, str15, country2, language2, str, str16, str17, strA002, strA013, strA13, list3, z9, z10, z11, z, z12, zIsRunningEndToEndTest2, z13, z14, z15, z2))) {
                            mailboxFutureImplA04.cancel(false);
                        }
                    }
                    c51742Qx2 = (C51742Qx) settableFuture.get();
                    if (c51742Qx2 == null) {
                        String string = c51742Qx2.toString();
                        Integer num = c51742Qx2.A00;
                        switch (num.intValue()) {
                            case 0:
                                i2 = -1;
                                break;
                            case 1:
                                i2 = -2;
                                break;
                            case 2:
                                i2 = -3;
                                break;
                            case 3:
                                i2 = -4;
                                break;
                            case 4:
                                i2 = 0;
                                break;
                            case 5:
                                i2 = 1;
                                break;
                            default:
                                i2 = 2;
                                break;
                        }
                        Integer num2 = c51742Qx2.A01;
                        c1sn.A01(string, AbstractC51752Qz.A00(num2), i2);
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310632784462835L) && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153641998091250L)) {
                            A01(this);
                        }
                        UserFlowLogger userFlowLogger = (UserFlowLogger) c0m4.get();
                        String strA003 = AbstractC51732Qw.A00(num);
                        Locale locale5 = Locale.ROOT;
                        String lowerCase = strA003.toLowerCase(locale5);
                        C24750yX.A0C(lowerCase);
                        c1xl.A06(userFlowLogger, "login_type", lowerCase);
                        UserFlowLogger userFlowLogger2 = (UserFlowLogger) c0m4.get();
                        String lowerCase2 = AbstractC51752Qz.A00(num2).toLowerCase(locale5);
                        C24750yX.A0C(lowerCase2);
                        c1xl.A06(userFlowLogger2, "registration_result", lowerCase2);
                        if (c51742Qx2.equals(C51742Qx.A09)) {
                            c1xl.A01((UserFlowLogger) c0m4.get());
                        } else if (c51742Qx2.equals(C51742Qx.A07)) {
                            c1xl.A04((UserFlowLogger) c0m4.get(), AbstractC51752Qz.A00(num2));
                        } else {
                            c1xl.A03((UserFlowLogger) c0m4.get(), CancelReason.SYSTEM_CANCELLED);
                        }
                    } else {
                        c1sn.A01("result is null", "NULL", -1000);
                    }
                    this.A0G.A09(new C62232rt(this, 16));
                    SessionedNotificationCenter sessionedNotificationCenter2 = this.A0H.getSessionedNotificationCenter();
                    sessionedNotificationCenter2.addObserver(this.A0I, "MSMMigratedTincanThreadNotification", 2, null);
                    sessionedNotificationCenter2.addObserver(this.A0K, "MEMOfflineHandlingCompletionNotification", 1, null);
                    sessionedNotificationCenter2.addObserver(this.A0J, "MEMOnScreenDisplayNotification", 1, null);
                    mailboxFutureImplA04.addResultCallback(c62912sz);
                    if (c32741ab.A0C) {
                        mailboxFutureImplA04.A5X(new C62912sz(c32781af, settableFuture, 3), null);
                    }
                    c51742Qx2 = (C51742Qx) settableFuture.get();
                    if (c51742Qx2 == null) {
                    }
                    this.A0G.A09(new C62232rt(this, 16));
                    SessionedNotificationCenter sessionedNotificationCenter22 = this.A0H.getSessionedNotificationCenter();
                    sessionedNotificationCenter22.addObserver(this.A0I, "MSMMigratedTincanThreadNotification", 2, null);
                    sessionedNotificationCenter22.addObserver(this.A0K, "MEMOfflineHandlingCompletionNotification", 1, null);
                    sessionedNotificationCenter22.addObserver(this.A0J, "MEMOnScreenDisplayNotification", 1, null);
                }
                c51742Qx = C51742Qx.A05;
            }
            C32781af.A03(c32781af, c51742Qx, settableFuture);
            if (c32781af.A05.A07) {
                C32781af.A02(c32781af);
            }
            c51742Qx2 = (C51742Qx) settableFuture.get();
            if (c51742Qx2 == null) {
            }
            this.A0G.A09(new C62232rt(this, 16));
            SessionedNotificationCenter sessionedNotificationCenter222 = this.A0H.getSessionedNotificationCenter();
            sessionedNotificationCenter222.addObserver(this.A0I, "MSMMigratedTincanThreadNotification", 2, null);
            sessionedNotificationCenter222.addObserver(this.A0K, "MEMOfflineHandlingCompletionNotification", 1, null);
            sessionedNotificationCenter222.addObserver(this.A0J, "MEMOnScreenDisplayNotification", 1, null);
        } catch (InterruptedException | ExecutionException e) {
            c1sn.A01(AbstractC10760Rg.A1C("exception: ", e), "EXCEPTION", -1000);
            throw C18N.A0r("Error during SecureMessageOverWA initialization: ", e);
        }
    }

    @NeverInline
    public void A08() {
        C1XD c1xd = this.A00.A06;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        if (interfaceExecutorC879147rA0I.CtE(new C56234Ryi(c1xd, mailboxFutureImplA04, 0))) {
            return;
        }
        mailboxFutureImplA04.A08();
    }

    public void A09(MailboxCallback mailboxCallback, HashMap map) {
        C1XD c1xd = this.A00.A06;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, mailboxCallback);
        if (interfaceExecutorC879147rA0I.CtE(new C56235Ryj(0, c1xd, map, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.A08();
    }
}
