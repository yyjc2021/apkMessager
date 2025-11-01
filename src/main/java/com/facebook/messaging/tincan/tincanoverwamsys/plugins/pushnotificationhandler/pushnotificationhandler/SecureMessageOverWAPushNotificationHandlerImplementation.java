package com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.generic.GenericNotificationWorker;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.common.appcontext.AppContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29061Hl;
import p000X.AbstractC872243y;
import p000X.AnonymousClass469;
import p000X.C03R;
import p000X.C05A;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C101864pK;
import p000X.C101894pN;
import p000X.C118465hl;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1X1;
import p000X.C1XT;
import p000X.C1ZH;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30761Pn;
import p000X.C44L;
import p000X.C4BH;
import p000X.C4LW;
import p000X.CallableC62292rz;
import p000X.HR8;

/* loaded from: classes2.dex */
public final class SecureMessageOverWAPushNotificationHandlerImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C1ZI A03;

    public SecureMessageOverWAPushNotificationHandlerImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(67802);
        this.A03 = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
    }

    @NeverInline
    public static final C1XT A00(SecureMessageOverWAPushNotificationHandlerImplementation secureMessageOverWAPushNotificationHandlerImplementation) {
        FbUserSession fbUserSession = secureMessageOverWAPushNotificationHandlerImplementation.A01;
        ((C1X1) AbstractC29061Hl.A06(fbUserSession, 66711)).A00();
        return (C1XT) C273418w.A0D(AbstractC29061Hl.A02(fbUserSession, 65548));
    }

    public static final void A01(final SecureMessageOverWAPushNotificationHandlerImplementation secureMessageOverWAPushNotificationHandlerImplementation, HashMap map) {
        HR8 hr8A00;
        String str;
        String str2;
        String str3;
        String str4;
        final Map mapA0E;
        CharSequence charSequence;
        String str5;
        Object value;
        FbUserSession fbUserSession = secureMessageOverWAPushNotificationHandlerImplementation.A01;
        String str6 = "";
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342423384105731L)) {
            if (map != null) {
                str3 = (String) map.get("envelope_type");
                str4 = (String) map.get("silent_push");
            } else {
                str3 = null;
                str4 = null;
            }
            if (str4 != null && str4.equals("true")) {
                return;
            }
            if ((str3 == null || !str3.equals("text")) && (str3 == null || !str3.equals("media"))) {
                return;
            }
            if (map != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (key != null && (value = entry.getValue()) != null) {
                        arrayList.add(new C03R(key, value));
                    }
                }
                mapA0E = C05A.A08(arrayList);
            } else {
                mapA0E = C05A.A0E();
            }
            long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623898360874486L);
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342423385547536L) || ((charSequence = (CharSequence) mapA0E.get("fallback_message")) != null && charSequence.length() != 0)) {
                String str7 = (String) mapA0E.get("wa_push_id");
                if (str7 == null) {
                    str7 = "";
                }
                AbstractC872243y.A00().C7k(str7);
                ((C1ZH) C272118f.A01(16645)).A00("notification_instance").Bet("notif_processing", AbstractC10760Rg.A0t("Generic notification scheduled, wa_push_id:", str7, ", delaySec:", jAxI));
                C101864pK c101864pK = new C101864pK();
                c101864pK.A01(mapA0E);
                C101894pN c101894pN = new C101894pN(GenericNotificationWorker.class);
                c101894pN.A01(jAxI, TimeUnit.SECONDS);
                c101894pN.A00.A0C = c101864pK.A00();
                C44L.A00(AppContext.A00()).A02((C118465hl) c101894pN.A00(), C0RG.A00, AbstractC10760Rg.A0Z("GenericNotificationScheduler", str7));
                ((C30761Pn) C1C7.A01(null, null, fbUserSession, 65851)).A02().A00.A02.getSessionedNotificationCenter().addObserver(new C4BH() { // from class: X.3Sx
                    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
                    public void onNewNotification(String str8, InterfaceC89124Do interfaceC89124Do, Map map2) {
                        FbUserSession fbUserSession2 = this.A00.A01;
                        Map map3 = mapA0E;
                        C34347GJe c34347GJe = C34347GJe.A00;
                        String strA0c = AnonymousClass001.A0c("wa_push_id", map3);
                        if (strA0c == null) {
                            strA0c = "";
                        }
                        c34347GJe.A00(fbUserSession2, strA0c, "offline_sync_completed");
                        ((C30761Pn) C1C7.A01(null, null, fbUserSession2, 65851)).A02().A00.A02.getSessionedNotificationCenter().removeObserver(this, "MEMOfflineHandlingCompletionNotification", null);
                    }
                }, "MEMOfflineHandlingCompletionNotification", 1, null);
                return;
            }
            hr8A00 = AbstractC872243y.A00();
            if (map != null && (str5 = (String) map.get("wa_push_id")) != null) {
                str6 = str5;
            }
            str = "empty_fallback_message";
        } else {
            hr8A00 = AbstractC872243y.A00();
            if (map != null && (str2 = (String) map.get("wa_push_id")) != null) {
                str6 = str2;
            }
            str = "generic_notifications_disabled";
        }
        hr8A00.C7l(str6, str);
    }

    public static final void A02(Function0 function0) {
        C1E6.A0D(new C4LW() { // from class: X.4EJ
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
            }
        }, ((AnonymousClass469) C272118f.A01(16397)).submit(new CallableC62292rz(function0, 4)));
    }
}
