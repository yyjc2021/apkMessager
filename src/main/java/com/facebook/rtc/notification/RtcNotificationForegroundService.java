package com.facebook.rtc.notification;

import android.app.ActivityManager;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC185878ou;
import p000X.AbstractC186988qx;
import p000X.AbstractC22810u3;
import p000X.AbstractC33121bL;
import p000X.AbstractC44809L6o;
import p000X.AbstractC76793hO;
import p000X.AbstractC78323kT;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.AnonymousClass988;
import p000X.BinderC185818oc;
import p000X.C05A;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C185538nx;
import p000X.C186958qt;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C191158zE;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C55322dd;
import p000X.C78333kU;
import p000X.C8M4;
import p000X.C8R2;
import p000X.EnumC78313kS;
import p000X.InterfaceC186928qq;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class RtcNotificationForegroundService extends Service {
    public Integer A00;
    public Integer A01;
    public String A02;
    public Function0 A03;

    private final void A00(int i) {
        Integer num = this.A01;
        if (num == null || num.intValue() == i || num.equals(this.A00)) {
            return;
        }
        C78333kU.A00.A04("RtcNotificationForegroundService", AbstractC10760Rg.A0V("Attempting to cancel non-foreground notification with ID: ", i), null);
        C55322dd c55322dd = new C55322dd(this);
        c55322dd.A00.cancel(null, num.intValue());
    }

    public static final boolean A01(Context context) {
        Object systemService = context.getSystemService("notification");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
        return (currentInterruptionFilter == 0 || currentInterruptionFilter == 1 || (currentInterruptionFilter != 2 && currentInterruptionFilter != 3 && currentInterruptionFilter != 4)) ? false : true;
    }

    public static final boolean A02(String str, int i) {
        int i2;
        int i3;
        if (str.equals("android.permission.CAMERA")) {
            i2 = 64;
            i3 = i & 64;
        } else {
            if (!str.equals("android.permission.RECORD_AUDIO")) {
                return false;
            }
            i2 = 128;
            i3 = i & 128;
        }
        return i3 == i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(Context context, AbstractC186988qx abstractC186988qx, AnonymousClass988 anonymousClass988, C185538nx c185538nx, AnonymousClass473 anonymousClass473, Integer num, String str, int i, boolean z, boolean z2) {
        CallApi callApiAZD;
        Object next;
        boolean z3;
        int[] iArrA0S;
        int i2;
        int i3;
        Integer num2;
        C24750yX.A0G(c185538nx, 8);
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcNotificationForegroundService", "doUpdateOngoing", null);
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qx.A06(interfaceC881448s);
        boolean z4 = C8R2.A0K(callModel) || (z && callModel.inviteRequestedVideo);
        if (z && !c185538nx.A07 && !z2 && C24750yX.areEqual(this.A02, str) && (num2 = this.A00) != null && num2.intValue() == i) {
            c78333kU.A04("RtcNotificationForegroundService", "Incoming notification already posted for this call. Skipping update.", null);
            return;
        }
        if (!C24750yX.areEqual(this.A02, str)) {
            C24750yX.A0F(callModel);
            boolean zA01 = A01(this);
            String strA07 = anonymousClass988.A07();
            boolean zA012 = AbstractC185878ou.A01(this, strA07);
            boolean zA00 = AbstractC185878ou.A00(this, strA07);
            Object systemService = getSystemService("activity");
            if (systemService == null) {
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                throw C0RU.createAndThrow();
            }
            boolean zIsBackgroundRestricted = ((ActivityManager) systemService).isBackgroundRestricted();
            Object systemService2 = getSystemService("keyguard");
            C24750yX.A0K(systemService2, AbstractC44809L6o.A00(139));
            KeyguardManager keyguardManager = (KeyguardManager) systemService2;
            Object systemService3 = getSystemService("power");
            C24750yX.A0K(systemService3, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService3;
            if (A01(this) || (!keyguardManager.isKeyguardLocked() && powerManager.isInteractive())) {
                z3 = false;
                iArrA0S = AbstractC33121bL.A0S();
                i2 = 0;
                do {
                    i3 = iArrA0S[i2];
                    if (i3 != 0) {
                        C24750yX.A0G(callModel, 3);
                        c78333kU.A04("CallNotificationLogger", AbstractC10760Rg.A0k("Call ID ", str, " | Call notification shown"), null);
                        EnumC78313kS enumC78313kS = zA01 ? z ? EnumC78313kS.A0u : EnumC78313kS.A1W : zA00 ? z ? EnumC78313kS.A0v : EnumC78313kS.A1X : zIsBackgroundRestricted ? z ? EnumC78313kS.A0t : EnumC78313kS.A1V : z ? EnumC78313kS.A0w : EnumC78313kS.A1Y;
                        LinkedHashMap linkedHashMapA0w = AbstractC165637oT.A0w("is_notification_blocked_by_dnd", String.valueOf(zA012), C18N.A17("will_post_as_foreground", String.valueOf(true)));
                        if (z) {
                            linkedHashMapA0w.put("is_fullscreen_ring_expected", String.valueOf(z3));
                        }
                        AbstractC78323kT.A00(enumC78313kS, null, str, callModel.sharedCallId, linkedHashMapA0w);
                    } else {
                        if (i3 != 1) {
                            throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i3));
                        }
                        C191158zE c191158zE = (C191158zE) C1C7.A02(null, anonymousClass473, 67478);
                        c191158zE.A04(str, 20);
                        c191158zE.A06(str, 16, !z);
                        c191158zE.A05(str, 29, String.valueOf(zA012));
                        boolean z5 = !zA00;
                        c191158zE.A05(str, 30, String.valueOf(z5));
                        if (z) {
                            CallModel callModelA0i = AbstractC165637oT.A0i(AbstractC79973nY.A02(str));
                            String str2 = callModelA0i != null ? callModelA0i.sharedCallId : null;
                            C186958qt c186958qt = (C186958qt) C1C7.A02(null, anonymousClass473, 66841);
                            int iHashCode = str.hashCode();
                            if (C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
                                C273418w.A0C(c186958qt.A07).markerPoint(16252930, iHashCode, AbstractC76793hO.A00(592));
                                C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "is_dnd", zA012);
                                C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "is_ring_notif_enabled", z5);
                                C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "should_expect_incoming_fullscreen", z3);
                                C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, C18M.A00(463), zIsBackgroundRestricted);
                                C186958qt.A07(c186958qt, str, str2, iHashCode);
                                C186958qt.A04(c186958qt, iHashCode);
                            }
                        }
                    }
                    i2++;
                } while (i2 < 2);
            } else {
                z3 = true;
                if (!new C55322dd(this).A03()) {
                }
                iArrA0S = AbstractC33121bL.A0S();
                i2 = 0;
                do {
                    i3 = iArrA0S[i2];
                    if (i3 != 0) {
                    }
                    i2++;
                } while (i2 < 2);
            }
        }
        this.A02 = str;
        Notification notificationA05 = anonymousClass988.A05(context, abstractC186988qx, str, z4, true);
        if (notificationA05 != null) {
            A00(i);
            c78333kU.A04("RtcNotificationForegroundService", AbstractC10760Rg.A0V("Going foreground for notification id ", i), null);
            try {
                C55322dd c55322dd = new C55322dd(this);
                Function1 function1 = c185538nx.A06;
                if (((Boolean) function1.invoke(false)).booleanValue()) {
                    NotificationManager notificationManager = c55322dd.A00;
                    StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                    List listA0t = activeNotifications == null ? AnonymousClass001.A0t() : Arrays.asList(activeNotifications);
                    C24750yX.A0C(listA0t);
                    c78333kU.A04("RtcNotificationForegroundService", AbstractC10760Rg.A0V("number of active notifications ", listA0t.size()), null);
                    AbstractC165617oR.A1Z(function1, true);
                    if (listA0t.size() >= AnonymousClass001.A07(c185538nx.A02.invoke())) {
                        Iterator it = listA0t.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                long postTime = ((StatusBarNotification) next).getPostTime();
                                do {
                                    Object next2 = it.next();
                                    long postTime2 = ((StatusBarNotification) next2).getPostTime();
                                    if (postTime > postTime2) {
                                        next = next2;
                                        postTime = postTime2;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        StatusBarNotification statusBarNotification = (StatusBarNotification) next;
                        if (statusBarNotification != null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("cancel oldest notification {");
                            sbA0k.append(statusBarNotification.getNotification());
                            c78333kU.A04("RtcNotificationForegroundService", AnonymousClass001.A0f(sbA0k), null);
                            AbstractC78323kT.A00(EnumC78313kS.A0B, null, null, null, C18O.A0x("pageID", ""));
                            notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
                        }
                    }
                }
            } catch (Exception e) {
                c78333kU.A05("RtcNotificationForegroundService", "DeadSystemException when getting active notifications", e);
            }
            try {
                if (num != null) {
                    try {
                        int iIntValue = num.intValue();
                        String strValueOf = A02("android.permission.CAMERA", iIntValue) ? Integer.valueOf(C8M4.A00(this, "android.permission.CAMERA")) : "not_present";
                        Object objValueOf = A02("android.permission.RECORD_AUDIO", iIntValue) ? Integer.valueOf(C8M4.A00(this, "android.permission.RECORD_AUDIO")) : "not_present";
                        StringBuilder sb = new StringBuilder();
                        sb.append("PermissionChecker result for current FGS types: Camera: ");
                        sb.append(strValueOf);
                        sb.append(", Mic: ");
                        sb.append(objValueOf);
                        sb.append(" supportedForegroundServiceType ");
                        sb.append(num);
                        c78333kU.A04("RtcNotificationForegroundService", sb.toString(), null);
                        try {
                            startForeground(i, notificationA05, iIntValue);
                        } catch (SecurityException e2) {
                            AbstractC78323kT.A00(EnumC78313kS.A0n, null, str, null, C05A.A0D(C18N.A17("reason", "fgs_type_crash"), C18N.A17("trace", AbstractC22810u3.A00(e2)), AbstractC165617oR.A0z(num, "fgs_type"), C18N.A17("is_incoming", String.valueOf(z)), AbstractC165617oR.A0z(strValueOf, "camera_permission_result"), AbstractC165617oR.A0z(objValueOf, "mic_permission_result")));
                            if (!c185538nx.A08) {
                                throw e2;
                            }
                            c78333kU.A04("RtcNotificationForegroundService", AnonymousClass001.A0Z(e2, "start foreground with exception ", AnonymousClass001.A0k()), null);
                            startForeground(i, notificationA05, 4);
                        }
                    } catch (IllegalStateException e3) {
                        e = e3;
                        C78333kU.A02("RtcNotificationForegroundService", AnonymousClass001.A0Z(e, "Fail to go foreground exception ", AnonymousClass001.A0k()));
                        if (Build.VERSION.SDK_INT < 31) {
                            throw e;
                        }
                        throw e;
                    }
                } else {
                    c78333kU.A04("RtcNotificationForegroundService", "start foreground", null);
                    startForeground(i, notificationA05);
                    AbstractC058102y.A01(this);
                }
                this.A00 = Integer.valueOf(i);
            } catch (IllegalStateException e4) {
                e = e4;
                C78333kU.A02("RtcNotificationForegroundService", AnonymousClass001.A0Z(e, "Fail to go foreground exception ", AnonymousClass001.A0k()));
                if (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) {
                    throw e;
                }
                Function0 function0 = c185538nx.A04;
                if (AbstractC165627oS.A1a(function0) || (z && c185538nx.A0A)) {
                    Notification notificationA052 = anonymousClass988.A05(context, abstractC186988qx, str, z4, false);
                    if (notificationA052 != null) {
                        AbstractC78323kT.A00(EnumC78313kS.A0o, null, str, null, C18O.A0x("skipForegroundEligibilityStatus", String.valueOf(function0)));
                        A00(i);
                        new C55322dd(this).A01(null, i, notificationA052);
                        this.A01 = Integer.valueOf(i);
                    } else {
                        AbstractC78323kT.A00(EnumC78313kS.A0n, null, str, null, C18O.A0x("reason", "null_fallback_notification"));
                        if (c185538nx.A09) {
                            throw e;
                        }
                        InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str);
                        if (interfaceC186928qqA0U != null) {
                            callApiAZD = interfaceC186928qqA0U.AZD();
                            if (callApiAZD == null) {
                            }
                            AbstractC78323kT.A00(EnumC78313kS.A0n, null, str, null, null);
                            if (callApiAZD != null) {
                                callApiAZD.end(10, "foreground_service_start_error", !z);
                                callApiAZD.removeWhenEnded();
                            }
                        } else {
                            callApiAZD = null;
                        }
                        c78333kU.A04("RtcNotificationForegroundService", "Unable to end call because of null call API", null);
                        AbstractC78323kT.A00(EnumC78313kS.A0n, null, str, null, null);
                        if (callApiAZD != null) {
                        }
                    }
                } else if (c185538nx.A09) {
                }
                this.A01 = Integer.valueOf(i);
            }
            this.A01 = Integer.valueOf(i);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        BinderC185818oc binderC185818oc = new BinderC185818oc();
        binderC185818oc.A00 = this;
        return binderC185818oc;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1158380320);
        int iA04 = C0DX.A04(1995320425);
        super.onCreate();
        C0DX.A0A(8164195, iA04);
        AbstractC07770Ce.A02(179050083, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(1081384214);
        C78333kU.A00.A04("RtcNotificationForegroundService", "onDestroy", null);
        super.onDestroy();
        Integer num = this.A01;
        if (num != null) {
            new C55322dd(this).A00.cancel(null, num.intValue());
        }
        C0DX.A0A(-302414855, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        C78333kU.A00.A03("RtcNotificationForegroundService", "onUnbind");
        return super.onUnbind(intent);
    }
}
