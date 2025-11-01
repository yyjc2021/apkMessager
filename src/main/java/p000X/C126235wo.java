package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.messaging.service.multicache.annotations.LowPriorityThreadsQueue;
import com.facebook.messaging.service.multicache.annotations.MultiCacheThreadsQueue;
import com.facebook.messaging.service.multicache.annotations.PushQueue;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.push.constants.PushProperty;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.5wo */
/* loaded from: classes4.dex */
public final class C126235wo {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02 = C273518x.A00(66011);
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C82823sl A08;
    public final C100884nR A09;
    public final C1ZI A0A;
    public final C126245wp A0B;
    public final C273618z A0C;
    public final C273418w A0D;

    public C126235wo() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0D = C273318u.A01(contextA00, 66317);
        this.A00 = C273318u.A00(65947);
        this.A0C = (C273618z) C272118f.A01(67309);
        this.A09 = (C100884nR) C272118f.A01(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
        this.A08 = (C82823sl) C272118f.A01(82986);
        this.A01 = C273518x.A00(69084);
        this.A0B = (C126245wp) AbstractC272018e.A05(98888);
        this.A07 = C273518x.A00(131141);
        this.A03 = C273518x.A00(100476);
        this.A06 = C273518x.A00(81927);
        this.A0A = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
        this.A04 = C273318u.A00(100469);
        this.A05 = C273318u.A00(66038);
    }

    public static final C45E A00(C126235wo c126235wo) {
        return (C45E) C273418w.A0D(c126235wo.A0D);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(FbUserSession fbUserSession, NewMessageNotification newMessageNotification) {
        String str;
        String str2;
        C1ZI c1zi;
        StringBuilder sbA0k;
        String str3;
        boolean zA0U = C24750yX.A0U(fbUserSession, newMessageNotification);
        C5RE c5re = (C5RE) C273418w.A0D(this.A03);
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        String str4 = null;
        c5re.A01(pushProperty, "MPH-notifyNewMessage", null);
        C126345wz c126345wzA00 = C126335wy.A00(this.A04, newMessageNotification);
        c126345wzA00.A00("notify_new_message");
        this.A0C.A02();
        C82823sl c82823sl = this.A08;
        Message message = newMessageNotification.A0I;
        C24750yX.A0B(message);
        HashMap mapA00 = C82863sq.A00(Property.SYMBOL_Z_ORDER_SOURCE, pushProperty != null ? pushProperty.A04.toString() : null, "message_id", message.A1f);
        ThreadKey threadKey = message.A0V;
        C82823sl.A06(threadKey, mapA00);
        String str5 = message.A1q;
        if (str5 != null) {
            mapA00.put("offline_threading_id", str5);
        }
        c82823sl.A01.A0C("messaging_received", mapA00);
        if (AbstractC93734aB.A13(message) == null) {
            c82823sl.A0C(fbUserSession, AnonymousClass641.A03, newMessageNotification, "d1_null_msg", zA0U);
            ((C110905Ic) C273418w.A0D(this.A06)).A09(pushProperty, "d1_null_msg");
            c126345wzA00.A02("d1_null_msg", null);
            if (pushProperty != null) {
                str = pushProperty.A0A;
                str4 = pushProperty.A0C;
            } else {
                str = null;
            }
            AbstractC93744aC.A1J(this.A0A, "Notification dropped (Push source is sms read only mode), messageId:", str, ", notificationId:", str4);
            return;
        }
        String str6 = null;
        if (pushProperty != null) {
            str2 = pushProperty.A0A;
            str6 = pushProperty.A0C;
        } else {
            str2 = null;
        }
        if (!C18P.A1O()) {
            String str7 = ((FbUserSessionImpl) C273418w.A05(this.A02)).A00;
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo == null || !C24750yX.areEqual(C18N.A0a(str7), participantInfo.A0G)) {
                if (C2A7.A0p(message)) {
                    C272118f.A01(68784);
                    C208089uI c208089uIA00 = C4HS.A00(message);
                    if (c208089uIA00 == null || !c208089uIA00.A06 || c208089uIA00.A05) {
                        c82823sl.A0B(fbUserSession, null, newMessageNotification, C0RG.A1C, "d1_skip_rtc_call", null);
                        ((C110905Ic) C273418w.A0D(this.A06)).A09(pushProperty, "d1_skip_rtc_call");
                        c126345wzA00.A02("d1_skip_rtc_call", null);
                        c1zi = this.A0A;
                        sbA0k = AnonymousClass001.A0k();
                        str3 = "Notification dropped (Skip rtc call), messageId:";
                    }
                }
                A00(this).BmW(newMessageNotification);
            } else {
                c82823sl.A0B(fbUserSession, null, newMessageNotification, C0RG.A1B, "d1_skip_self_send", null);
                ((C110905Ic) C273418w.A0D(this.A06)).A09(pushProperty, "d1_skip_self_send");
                c126345wzA00.A02("d1_skip_self_send", null);
                c1zi = this.A0A;
                sbA0k = AnonymousClass001.A0k();
                str3 = "Notification dropped (Skip self send), messageId:";
            }
            AnonymousClass001.A1F(str3, str2, ", notificationId:", sbA0k);
            c1zi.Bet("notif_processing", AnonymousClass001.A0e(str6, sbA0k));
        }
        String str8 = ((FbUserSessionImpl) C273418w.A05(this.A02)).A00;
        ParticipantInfo participantInfo2 = message.A0L;
        if (participantInfo2 == null || !C24750yX.areEqual(C18N.A0a(str8), participantInfo2.A0G)) {
            this.A09.A06(C7V0.A00(C0RG.A01), null);
            if (threadKey == null || threadKey.A06 != C2M9.A0M) {
                return;
            }
            long j = threadKey.A02;
            if (Long.valueOf(j) != null) {
                this.A0B.A00(j);
            }
        }
    }

    public final void A02(FbUserSession fbUserSession, NewMessageNotification newMessageNotification, OneTraceInfo oneTraceInfo) {
        String str;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, newMessageNotification);
        C5RE c5re = (C5RE) C273418w.A0D(this.A03);
        PushProperty pushProperty = ((MessagingNotification) newMessageNotification).A03;
        String str2 = null;
        c5re.A01(pushProperty, "notifyAndPersistNewMessage", null);
        if (pushProperty != null) {
            str = pushProperty.A0A;
            str2 = pushProperty.A0C;
        } else {
            str = null;
        }
        AbstractC93744aC.A1J(this.A0A, "Notify and persist new message, messageId:", str, ", notificationId:", str2);
        C126335wy.A00(this.A04, newMessageNotification).A00("notify_and_persist_new_message");
        Message message = newMessageNotification.A0I;
        String str3 = message.A1q;
        String strA00 = AbstractC33242FmI.A00(oneTraceInfo);
        if (strA00 != null && strA00.length() != 0 && str3 != null && str3.length() != 0) {
            C0M4 c0m4 = this.A05.A00;
            ((C105094wT) c0m4.get()).A05(3, str3, strA00);
            c0m4.get();
            TraceLogger.log(null, 3, null, 83, strA00, str3, 0, null);
        }
        this.A0C.A02();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0M4 c0m42 = this.A01.A00;
        long jA01 = ((C3LG) c0m42.get()).A01(MultiCacheThreadsQueue.class);
        long jA012 = ((C3LG) c0m42.get()).A01(PushQueue.class);
        long jA013 = ((C3LG) c0m42.get()).A01(LowPriorityThreadsQueue.class);
        C18N.A1R(arrayListA0t, jA01);
        C18N.A1R(arrayListA0t, jA012);
        C18N.A1R(arrayListA0t, jA013);
        if (!AbstractC126385xA.A00() && C02P.A0D != C273418w.A0D(this.A07) && !C18P.A1O() && newMessageNotification.A07 == null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("message", message);
            bundleA0G.putParcelable("pushProperty", pushProperty);
            bundleA0G.putParcelable(C18M.A00(522), oneTraceInfo);
            C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, CallerContext.A0B("MessagesPushHandler"), (BlueServiceOperationFactory) C273418w.A0D(this.A00), C18M.A00(2028), 733298991);
            c1erA00.A0A = zA0Q;
            C1ER.A00(c1erA00, zA0Q);
        }
        if (strA00 != null && strA00.length() != 0) {
            ((C105094wT) C273418w.A0D(this.A05)).A06(strA00, arrayListA0t, 3, 550);
        }
        A01(fbUserSession, newMessageNotification);
    }
}
