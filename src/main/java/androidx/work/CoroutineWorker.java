package androidx.work;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.service.notification.StatusBarNotification;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC102974rb;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44838L7w;
import p000X.AbstractC63382tr;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AQ;
import p000X.C0CN;
import p000X.C0RG;
import p000X.C110855Hv;
import p000X.C111405Ki;
import p000X.C18M;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2tq;
import p000X.C44832L7p;
import p000X.C45051LMe;
import p000X.C46079Lpg;
import p000X.C49380Nn4;
import p000X.C49421Nno;
import p000X.C4DV;
import p000X.C4JT;
import p000X.C5Hu;
import p000X.C5KT;
import p000X.C75233ch;
import p000X.C99014ju;
import p000X.C99024jv;
import p000X.InterfaceC09530Lf;
import p000X.LEQ;
import p000X.MNT;
import p000X.MWH;
import p000X.N5X;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class CoroutineWorker extends AbstractC44838L7w {
    public final AbstractC63382tr A00;
    public final WorkerParameters A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A01 = workerParameters;
        this.A00 = C75233ch.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MWH A00() {
        C46079Lpg c46079Lpg;
        C110855Hv c110855HvA00;
        NotificationManager.Policy notificationPolicy;
        String string;
        StatusBarNotification[] activeNotifications;
        Boolean bool;
        String str;
        try {
            c46079Lpg = MNT.A00;
        } catch (Exception unused) {
            return new C45051LMe();
        }
        if (c46079Lpg == null) {
            return new C45051LMe();
        }
        C4JT c4jt = c46079Lpg.A00;
        String str2 = c46079Lpg.A04;
        Context context = this.mAppContext;
        C24750yX.A0C(context);
        C4DV c4dv = c46079Lpg.A02;
        Boolean bool2 = c46079Lpg.A03;
        C99014ju c99014ju = c46079Lpg.A01;
        AbstractC22360AkL.A1N(c4jt, c4dv);
        C99024jv c99024jv = new C99024jv();
        c99024jv.A01 = c4jt;
        c99024jv.A05 = str2;
        c99024jv.A00 = context;
        c99024jv.A03 = c4dv;
        c99024jv.A04 = bool2;
        c99024jv.A02 = c99014ju;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str3 = c46079Lpg.A05;
        String str4 = c46079Lpg.A06;
        C24750yX.A0G(str3, 0);
        C24750yX.A0G(str4, 1);
        int iA06 = (int) AnonymousClass001.A06();
        SharedPreferences sharedPreferences = c99024jv.A00.getSharedPreferences("token_ack_prefs", 0);
        boolean zEquals = str3.equals("FBNS");
        if (iA06 - sharedPreferences.getInt(zEquals ? "push_check_fbns_time" : "push_check_time", 0) >= c99024jv.A03.B8E()) {
            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            C0CN c0cn = new C0CN();
            if (!zEquals) {
                c0cn.element = 875301323;
                Context context2 = c99024jv.A00;
                C24750yX.A0G(context2, 1);
                try {
                    c110855HvA00 = C5Hu.A00(context2);
                } catch (Exception e) {
                    if (qPLInstance != null) {
                        qPLInstance.markerAnnotate(875301323, "notification_settings_manager_error", e.getMessage());
                    }
                }
                if (qPLInstance != null) {
                    NotificationManager notificationManager = c110855HvA00.A00;
                    qPLInstance.markerAnnotate(875301323, "notifications_on", notificationManager != null ? notificationManager.areNotificationsEnabled() : true);
                    qPLInstance.markerAnnotate(875301323, "notifications_paused", c110855HvA00.A00());
                    NotificationManager notificationManager2 = c110855HvA00.A00;
                    qPLInstance.markerAnnotate(875301323, "notifications_importance", notificationManager2 != null ? notificationManager2.getImportance() : -1);
                    int length = -1;
                    NotificationManager notificationManager3 = c110855HvA00.A00;
                    if (notificationManager3 != null && (activeNotifications = notificationManager3.getActiveNotifications()) != null) {
                        length = activeNotifications.length;
                    }
                    qPLInstance.markerAnnotate(875301323, "active_notifications_count", length);
                    String str5 = "No Policy";
                    NotificationManager notificationManager4 = c110855HvA00.A00;
                    if (notificationManager4 != null && (notificationPolicy = notificationManager4.getNotificationPolicy()) != null && (string = notificationPolicy.toString()) != null) {
                        str5 = string;
                    }
                    qPLInstance.markerAnnotate(875301323, "notifications_policy", str5);
                    qPLInstance.markerAnnotate(875301323, "google_play_available", AnonymousClass001.A1O(AbstractC93744aC.A00(context2)));
                    qPLInstance.markerStart(c0cn.element);
                    qPLInstance.markerAnnotate(c0cn.element, "provider", str3);
                    qPLInstance.markerAnnotate(c0cn.element, "path", str4);
                    bool = c99024jv.A04;
                    if (bool != null) {
                        qPLInstance.markerAnnotate(875301323, C18M.A00(205), bool.booleanValue());
                    }
                    str = c99024jv.A05;
                    if (str != null) {
                    }
                } else {
                    bool = c99024jv.A04;
                    if (bool != null) {
                    }
                    str = c99024jv.A05;
                    if (str != null) {
                    }
                }
                return new C45051LMe();
            }
            c0cn.element = 875313348;
            if (qPLInstance != null) {
                qPLInstance.markerStart(c0cn.element);
                qPLInstance.markerAnnotate(c0cn.element, "provider", str3);
                qPLInstance.markerAnnotate(c0cn.element, "path", str4);
            }
            bool = c99024jv.A04;
            if (bool != null && qPLInstance != null) {
                qPLInstance.markerAnnotate(875301323, C18M.A00(205), bool.booleanValue());
            }
            str = c99024jv.A05;
            if (str != null) {
                try {
                    Object objA0n = AbstractC93754aD.A0n(N5X.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.pushlite.pushability_healthcheck.InitiatePushabilityHealthcheckMutation.BuilderForAppId");
                    C49421Nno c49421Nno = (C49421Nno) objA0n;
                    GraphQlQueryParamSet graphQlQueryParamSet = c49421Nno.A01;
                    graphQlQueryParamSet.A06("app_id", ConstantsKt.CAMERA_ID_FRONT);
                    graphQlQueryParamSet.A06("device_id", str);
                    graphQlQueryParamSet.A06("provider", str3);
                    graphQlQueryParamSet.A06("send_path", str4);
                    c99024jv.A01.ASb(new LEQ(3, c99024jv, c0cn, qPLInstance), new C49380Nn4(c99024jv, c0cn, qPLInstance, str3, 2), C49421Nno.A00(c49421Nno));
                    SharedPreferences.Editor editorEdit = c99024jv.A00.getSharedPreferences("token_ack_prefs", 0).edit();
                    editorEdit.putInt(zEquals ? "push_check_fbns_time" : "push_check_time", iA06);
                    editorEdit.apply();
                } catch (Exception e2) {
                    if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e2);
                    }
                    throw e2;
                }
            }
        }
        return new C111405Ki();
    }

    @Override // p000X.AbstractC44838L7w
    public final ListenableFuture getForegroundInfoAsync() {
        InterfaceC09530Lf interfaceC09530LfA02 = C0AQ.A02(this.A00, new C2tq(null));
        C44832L7p c44832L7p = new C44832L7p(this, null, 28);
        Integer num = C0RG.A00;
        C24750yX.A0I(interfaceC09530LfA02, num);
        return AbstractC102974rb.A00(new C5KT(num, interfaceC09530LfA02, c44832L7p));
    }

    @Override // p000X.AbstractC44838L7w
    public final ListenableFuture startWork() {
        InterfaceC09530Lf interfaceC09530Lf = this.A00;
        if (C24750yX.areEqual(interfaceC09530Lf, C75233ch.A00)) {
            interfaceC09530Lf = this.A01.A0B;
        }
        C24750yX.A0E(interfaceC09530Lf);
        InterfaceC09530Lf interfaceC09530LfPlus = interfaceC09530Lf.plus(new C2tq(null));
        C44832L7p c44832L7p = new C44832L7p(this, null, 29);
        Integer num = C0RG.A00;
        C24750yX.A0I(interfaceC09530LfPlus, num);
        return AbstractC102974rb.A00(new C5KT(num, interfaceC09530LfPlus, c44832L7p));
    }
}
