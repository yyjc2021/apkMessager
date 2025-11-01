package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.activity.ComponentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.publicchats.plugins.threadlist.clickhandler.unjoined.UnjoinedPublicChannelClickHandlerImplementation;
import com.facebook.messaging.tincan.tincanoverwamsys.notificationworkmanager.SecureMessageOverWANotificationListenableWorker;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.meta.common.appcontext.AppContext;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class L9D extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2662$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L9D(Object obj, Object obj2, Object obj3, String str, int i) {
        super(0);
        this.f2662$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = str;
        this.A01 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C8GS c8gs;
        Context context;
        String str;
        C207029ru c207029ru;
        boolean z;
        int i;
        switch (this.f2662$t) {
            case 0:
                return new R2W((Context) this.A00, (InterfaceC55856Rr9) ((P2R) this.A02).A01.getValue(), (K4F) this.A01, this.A03);
            case 1:
                C40889JWs c40889JWs = (C40889JWs) this.A01;
                C0RN c0rn = ((ComponentActivity) this.A00).activityResultRegistry;
                String str2 = this.A03;
                c40889JWs.A01 = c0rn.A02(new C27938DFl(c40889JWs, this.A02, 0), new C0S3(), str2);
                return new C2JO(new C36442HSy(c40889JWs, 11));
            case 2:
                AbstractC22352AkD.A1R(this.A01);
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) this.A02;
                GTB gtb = encryptedBackupsBaseFragment.A00;
                if (gtb == null) {
                    C24750yX.A0O("mMessengerBrowserLauncher");
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Context context2 = encryptedBackupsBaseFragment.getContext();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(this.A03);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                gtb.A0B(context2, uriA04, fbUserSession);
                return C0Es.A00;
            case 3:
                C3Iq c3Iq = (C3Iq) this.A01;
                C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(c3Iq.A06);
                String str3 = this.A03;
                c45401z8A0Q.A0G(str3, true);
                ((C53898QiE) c3Iq.A0C.getValue()).A02(true);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6 != null) {
                    ((C27574Cxs) C273418w.A0D(c3Iq.A09)).A01(false, str3);
                    View view = c3Iq.A00;
                    if (view != null) {
                        Context context3 = c41681s6.A0C;
                        C24750yX.A0C(context3);
                        ((C93834aM) AbstractC272018e.A07(context3, 67082)).A01(new ViewOnClickListenerC48798NbB(str3, c3Iq, 1), view, AbstractC165627oS.A0o(c3Iq.A07), null, c41681s6.A0P(2132021765), c41681s6.A0P(2132021764), -1);
                    }
                }
                return C0Es.A00;
            case 4:
                UnjoinedPublicChannelClickHandlerImplementation unjoinedPublicChannelClickHandlerImplementation = (UnjoinedPublicChannelClickHandlerImplementation) this.A02;
                C4M7 c4m7 = (C4M7) C273418w.A0D(unjoinedPublicChannelClickHandlerImplementation.A07);
                CallerContext callerContext = (CallerContext) this.A00;
                String str4 = this.A03;
                return c4m7.A02(unjoinedPublicChannelClickHandlerImplementation.A00, unjoinedPublicChannelClickHandlerImplementation.A01, (C0X0) this.A01, unjoinedPublicChannelClickHandlerImplementation.A02, callerContext, str4);
            case 5:
                c8gs = (C8GS) this.A02;
                context = (Context) this.A00;
                str = this.A03;
                c207029ru = (C207029ru) this.A01;
                z = true;
                break;
            case 6:
                c8gs = (C8GS) this.A02;
                context = (Context) this.A00;
                str = this.A03;
                c207029ru = (C207029ru) this.A01;
                z = false;
                break;
            case 7:
                Future future = (Future) this.A01;
                if (!future.isCancelled() && !future.isDone()) {
                    future.cancel(true);
                    GKT gkt = (GKT) this.A02;
                    String str5 = this.A03;
                    G65 g65 = (G65) this.A00;
                    G8Y g8y = g65.A01;
                    if (g8y == null || !g8y.A00(str5)) {
                        C18960nH.A0E("LocalMsysSearchFetcherWrapper", "fetch filed with timeout");
                        InterfaceC36299HNa interfaceC36299HNa = gkt.A00;
                        if (interfaceC36299HNa != null) {
                            interfaceC36299HNa.CD9(g65, C18N.A0c(), str5);
                        }
                    }
                }
                return C0Es.A00;
            case 8:
                final LG8 lg8 = (LG8) this.A02;
                C1CI c1ciA07 = C273418w.A07(lg8.A01);
                final C33901cz c33901cz = (C33901cz) this.A00;
                final Object obj = this.A01;
                final String str6 = this.A03;
                c1ciA07.A06(new Runnable() { // from class: X.3Zg
                    public static final String __redex_internal_original_name = "SecondaryLiveData$maybeUpdate$updateData$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        LG8 lg82 = lg8;
                        C478428q c478428q = new C478428q(c33901cz.A00);
                        Object obj2 = obj;
                        c478428q.A02(obj2.getClass(), obj2, str6);
                        lg82.setValue(c478428q.A00());
                    }
                });
                return C0Es.A00;
            case 9:
                C1XT c1xt = (C1XT) AbstractC165617oR.A0o(this.A01);
                HashMap map = (HashMap) this.A00;
                SecureMessageOverWAPushNotificationHandlerImplementation secureMessageOverWAPushNotificationHandlerImplementation = (SecureMessageOverWAPushNotificationHandlerImplementation) this.A02;
                c1xt.A09(new C35633Gwi(this.A03, secureMessageOverWAPushNotificationHandlerImplementation, 2), map);
                C1T1 c1t1 = (C1T1) secureMessageOverWAPushNotificationHandlerImplementation.A02.get();
                C1T1.A04(c1t1, new C22480AmK(c1t1, AbstractC10760Rg.A0Z("SecureMessageOverWAPushNotification_", "WithConfigs"), 1, 0), 1);
                return C0Es.A00;
            case 10:
                SecureMessageOverWAPushNotificationHandlerImplementation secureMessageOverWAPushNotificationHandlerImplementation2 = (SecureMessageOverWAPushNotificationHandlerImplementation) this.A02;
                FbUserSession fbUserSession2 = secureMessageOverWAPushNotificationHandlerImplementation2.A01;
                AbstractMap abstractMap = (AbstractMap) this.A00;
                String str7 = this.A03;
                Object obj2 = this.A01;
                C1ZI c1zi = secureMessageOverWAPushNotificationHandlerImplementation2.A03;
                if (abstractMap != null) {
                    abstractMap.toString();
                }
                C101864pK c101864pK = new C101864pK();
                String strA01 = AbstractC09850Mz.A01(C1CL.A02(fbUserSession2));
                Map map2 = c101864pK.A00;
                map2.put("viewer_context", strA01);
                C18N.A1O("ignore_vc", C18N.A1X(C1CO.A03(), 72342423384761098L), map2);
                map2.put(C18M.A00(550), str7);
                if (obj2 != null) {
                    AbstractC93734aB.A1S(obj2, AbstractC76793hO.A00(41), map2);
                }
                if (abstractMap != null) {
                    try {
                        map2.put("payload", C37991kY.A00().A0T(abstractMap));
                    } catch (AbstractC79203mA e) {
                        C18960nH.A0Q("SecureMessageOverWANotificationWorkManager", e, "unable to convert payload");
                    }
                }
                C1T1 c1t12 = (C1T1) C272118f.A01(67802);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                if (abstractMap != null) {
                    AbstractC93764aE.A17(AbstractC76793hO.A00(107), AbstractC93734aB.A17("thread_id", abstractMap), sbA0k);
                    AbstractC93764aE.A17(", waPushId:", AbstractC93734aB.A17("wa_push_id", abstractMap), sbA0k);
                    AbstractC93764aE.A17(", notifId:", AbstractC93734aB.A17("push_notif_id", abstractMap), sbA0k);
                }
                String string = sbA0k.toString();
                try {
                    c1zi.Bet("notif_processing", AbstractC10760Rg.A0Z("Try scheduling workmanager job", string));
                    C101894pN c101894pN = new C101894pN(SecureMessageOverWANotificationListenableWorker.class);
                    c101894pN.A02.add("SecureMessageOverWANotificationWorkManager");
                    c101894pN.A00.A0C = c101864pK.A00();
                    Integer num = C0RG.A00;
                    C24750yX.A0G(num, 0);
                    C101824pG c101824pG = c101894pN.A00;
                    i = 1;
                    c101824pG.A0K = true;
                    c101824pG.A0G = num;
                    if (C18N.A1X(C1CO.A08(), 36316229117422544L)) {
                        C101784pC c101784pC = new C101784pC();
                        c101784pC.A02(C0RG.A01);
                        c101894pN.A00.A0B = c101784pC.A00();
                    }
                    C44L.A00(AppContext.A00()).A03(c101894pN.A00());
                    C1T1.A04(c1t12, new C22480AmK(c1t12, "securePushWorkManagerJobQueued", 1, 0), 1);
                } catch (IllegalStateException e2) {
                    C18960nH.A0Q("SecureMessageOverWANotificationWorkManager", e2, "Handle push notification failed");
                    i = 1;
                    C1T1.A04(c1t12, new C22480AmK(c1t12, "securePushWorkManagerJobFailed", 1, 0), 1);
                    c1zi.Bet("notif_processing", AbstractC10760Rg.A0Z("Fail to schedule workmanager job", string));
                }
                C1T1 c1t13 = (C1T1) secureMessageOverWAPushNotificationHandlerImplementation2.A02.get();
                C1T1.A04(c1t13, new C22480AmK(c1t13, AbstractC10760Rg.A0Z("SecureMessageOverWAPushNotification_", "WithWorkManager"), i, 0), i);
                return C0Es.A00;
            case 11:
                AbstractC22352AkD.A1R(this.A00);
                Context context4 = (Context) this.A01;
                String str8 = this.A03;
                C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                JU8 ju8 = new JU8();
                ju8.A04 = AbstractC22351AkC.A00(749);
                ju8.A07 = str8;
                C2N6.A07(str8, "surface");
                ju8.A03 = "editor";
                c41961JsW.A03(context4, new JYF(ju8));
                return C0Es.A00;
            case 12:
                C273418w.A0G(((C33999Fzf) this.A02).A00);
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                Context context5 = (Context) this.A00;
                String str9 = this.A03;
                AbstractC93764aE.A13(fbUserSession3, context5, str9);
                C273418w c273418wA00 = C273318u.A00(66261);
                try {
                    Uri uriA042 = C0C4.A04(str9);
                    if (uriA042 != null) {
                        ((C187228rQ) C273418w.A0D(c273418wA00)).A04(context5, uriA042, fbUserSession3, EnumC93794aH.A0x);
                    }
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                return C0Es.A00;
            case 13:
                C38521IOo c38521IOo = (C38521IOo) this.A02;
                C38521IOo.A05((InterfaceC881248q) this.A01, c38521IOo, (C41968Jsf) this.A00, this.A03, null);
                return C0Es.A00;
            default:
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = ((RGt) this.A02).A00;
                C142236l4 c142236l4 = (C142236l4) this.A00;
                lightweightQuickPerformanceLogger.markerAnnotate(c142236l4.A08.A00, c142236l4.A06, this.A03, (String[]) this.A01);
                return C0Es.A00;
        }
        C8GS.A01(context, c207029ru, c8gs, str, z);
        return C0Es.A00;
    }
}
