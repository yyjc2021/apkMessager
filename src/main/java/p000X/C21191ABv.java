package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.ABv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21191ABv implements C4Bx {
    public final /* synthetic */ C199519bq A00;
    public final /* synthetic */ UserStateUpdateImplementation A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C21191ABv(C199519bq c199519bq, UserStateUpdateImplementation userStateUpdateImplementation, String str, String str2) {
        this.A01 = userStateUpdateImplementation;
        this.A00 = c199519bq;
        this.A03 = str;
        this.A02 = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.1dQ] */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.CharSequence] */
    @Override // p000X.C4Bx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CY1(User user) {
        boolean z;
        AtomicInteger atomicIntegerA15;
        C1YE c1ye;
        String str;
        Uri uri;
        String string;
        long j;
        C1YE c1ye2;
        String string2;
        String string3;
        boolean zA0F;
        C24750yX.A0G(user, 0);
        UserStateUpdateImplementation userStateUpdateImplementation = this.A01;
        C200299dz c200299dz = (C200299dz) C273418w.A0D(userStateUpdateImplementation.A04);
        C1915490r c1915490r = (C1915490r) C273418w.A0D(c200299dz.A01);
        if (AbstractC12100Xa.A0x(C18O.A0w(AbstractC93754aD.A0q(C273418w.A0B(c1915490r.A00), C1915490r.A00(c1915490r)), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)).contains(user.A17) || user.A1h || !user.A0r.A00(71)) {
            z = false;
        } else {
            C273418w.A0G(c200299dz.A02);
            C1BN.A0A();
            z = true;
            if (!C18N.A1X(C1CO.A08(), 36318488268126100L)) {
            }
        }
        C199519bq c199519bq = this.A00;
        String str2 = this.A03;
        String str3 = this.A02;
        if (!z) {
            UserStateUpdateImplementation.A00(c199519bq, userStateUpdateImplementation, str2, str3);
            return;
        }
        if (str3 == null || str3.length() == 0) {
            C207849tf c207849tf = c199519bq.A00.A00;
            atomicIntegerA15 = C18N.A15();
            c1ye = c207849tf.A03;
            str = "messaging.rtc.incall.notification.content.NotificationContentPluginInterfaceSpec";
            c1ye.A05("messaging.rtc.incall.notification.content.NotificationContentPluginInterfaceSpec", "getUnknownParticipantJoinedGeneralNotificationString");
            uri = null;
            try {
                if (C207849tf.A00(c207849tf)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin", "getUnknownParticipantJoinedGeneralNotificationString");
                    try {
                        try {
                            Context context = c207849tf.A00;
                            C24750yX.A0G(context, 0);
                            string = AbstractC93744aC.A0k(context.getResources(), 2132032209);
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else {
                    c1ye.A00();
                    string = userStateUpdateImplementation.A01.getString(2132032451);
                }
            } catch (Throwable th2) {
                c1ye2.A00();
                throw th2;
            }
        } else {
            C207849tf c207849tf2 = c199519bq.A00.A00;
            atomicIntegerA15 = C18N.A15();
            c1ye = c207849tf2.A03;
            str = "messaging.rtc.incall.notification.content.NotificationContentPluginInterfaceSpec";
            c1ye.A05("messaging.rtc.incall.notification.content.NotificationContentPluginInterfaceSpec", "getUnknownParticipantJoinedNotificationString");
            uri = null;
            try {
                if (C207849tf.A00(c207849tf2)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin", "getUnknownParticipantJoinedNotificationString");
                    try {
                        try {
                            Context context2 = c207849tf2.A00;
                            C24750yX.A0G(context2, 0);
                            string = context2.getResources().getString(2132032206, str3);
                            C24750yX.A0C(string);
                            C18P.A18(c1ye);
                        } finally {
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } else {
                    c1ye.A00();
                    string = C18O.A0f(userStateUpdateImplementation.A01, str3, 2132032448);
                }
            } finally {
                c1ye.A00();
            }
        }
        C207849tf c207849tf3 = c199519bq.A00.A00;
        atomicIntegerA15.getAndIncrement();
        c1ye = c207849tf3.A03;
        c1ye.A05(str, "getUnknownParticipantJoinedNotificationDeclineActionString");
        if (C207849tf.A00(c207849tf3)) {
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin", "getUnknownParticipantJoinedNotificationDeclineActionString");
            try {
                try {
                    Context context3 = c207849tf3.A00;
                    C24750yX.A0G(context3, 0);
                    string2 = AbstractC93744aC.A0k(context3.getResources(), 2132032208);
                } finally {
                }
            } catch (Exception e3) {
                throw e3;
            }
        } else {
            c1ye.A00();
            string2 = userStateUpdateImplementation.A01.getString(2132032450);
        }
        C207849tf c207849tf4 = c199519bq.A00.A00;
        atomicIntegerA15.getAndIncrement();
        c1ye = c207849tf4.A03;
        c1ye.A05(str, "getUnknownParticipantJoinedNotificationConfirmActionString");
        if (C207849tf.A00(c207849tf4)) {
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin", "getUnknownParticipantJoinedNotificationConfirmActionString");
            try {
                try {
                    Context context4 = c207849tf4.A00;
                    C24750yX.A0G(context4, 0);
                    string3 = AbstractC93744aC.A0k(context4.getResources(), 2132032207);
                } catch (Exception e4) {
                    throw e4;
                }
            } finally {
                th = th;
                if (!zA0F) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
        } else {
            c1ye.A00();
            string3 = userStateUpdateImplementation.A01.getString(2132032449);
        }
        C8KB c8kb = ((AbstractC199529br) userStateUpdateImplementation).A00;
        if (c8kb != null) {
            C9Z8 c9z8 = C9Z8.A19;
            List listA07 = C24750yX.A07(str2);
            ?? r12 = uri;
            ?? r13 = uri;
            c8kb.A03(new C194939Hi(uri, r12, r13, EnumC45771zl.SIZE_32, new C209299xJ(A86.A00, string2), new C209299xJ(new A7m(str2, userStateUpdateImplementation, 1), string3), c9z8, string, uri, listA07, 0, 0, -1L, false));
        }
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        UserStateUpdateImplementation.A00(this.A00, this.A01, this.A03, this.A02);
    }
}
