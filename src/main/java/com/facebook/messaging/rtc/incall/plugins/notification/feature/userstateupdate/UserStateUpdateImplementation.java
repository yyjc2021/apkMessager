package com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC165607oQ;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C187098rB;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1920493h;
import p000X.C194939Hi;
import p000X.C199519bq;
import p000X.C1YE;
import p000X.C207849tf;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C8KB;
import p000X.C9Z8;
import p000X.EnumC45771zl;

/* loaded from: classes5.dex */
public final class UserStateUpdateImplementation extends AbstractC199529br {
    public Future A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C1920493h A0C;
    public final C0K4 A0D;

    public UserStateUpdateImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A08 = AbstractC165607oQ.A0S(fbUserSession);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A0D = C187098rB.A00(C0RG.A0C, this, 13);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A0A = C273518x.A00(16426);
        this.A04 = C273318u.A01(context, 66258);
        this.A05 = C273318u.A01(context, 66826);
        this.A06 = AbstractC165607oQ.A0T(fbUserSession);
        this.A09 = C273318u.A00(69335);
        this.A0C = new C1920493h(this, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.9xJ] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.9xJ] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.1dQ] */
    public static final void A00(C199519bq c199519bq, UserStateUpdateImplementation userStateUpdateImplementation, String str, String str2) {
        C1YE c1ye;
        Uri uri;
        String string;
        if (str2 == null || str2.length() == 0) {
            C207849tf c207849tf = c199519bq.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            c1ye = c207849tf.A03;
            c1ye.A05("messaging.rtc.incall.notification.content.NotificationContentPluginInterfaceSpec", "getParticipantJoinedGeneralNotificationString");
            uri = null;
            try {
                if (C207849tf.A00(c207849tf)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin", "getParticipantJoinedGeneralNotificationString");
                    try {
                        try {
                            Context context = c207849tf.A00;
                            C24750yX.A0G(context, 0);
                            string = AbstractC93744aC.A0k(context.getResources(), 2132031432);
                        } finally {
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else {
                    c1ye.A00();
                    string = userStateUpdateImplementation.A01.getString(2132032465);
                }
            } finally {
            }
        } else {
            C207849tf c207849tf2 = c199519bq.A00.A00;
            AtomicInteger atomicIntegerA152 = C18N.A15();
            c1ye = c207849tf2.A03;
            c1ye.A05("messaging.rtc.incall.notification.content.NotificationContentPluginInterfaceSpec", "getParticipantJoinedUserNotificationString");
            uri = null;
            try {
                if (C207849tf.A00(c207849tf2)) {
                    atomicIntegerA152.getAndIncrement();
                    c1ye.A04("messaging.rtc.incall.notification.content.videocalls.VideocallsNotificationContentPlugin", "getParticipantJoinedUserNotificationString");
                    try {
                        try {
                            Context context2 = c207849tf2.A00;
                            C24750yX.A0G(context2, 0);
                            string = context2.getResources().getString(2132031431, str2);
                            C24750yX.A0C(string);
                            C18P.A18(c1ye);
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } finally {
                    }
                } else {
                    c1ye.A00();
                    string = C18O.A0f(userStateUpdateImplementation.A01, str2, 2132032464);
                }
            } finally {
            }
        }
        C8KB c8kb = ((AbstractC199529br) userStateUpdateImplementation).A00;
        if (c8kb != null) {
            ?? r8 = uri;
            ?? r9 = uri;
            c8kb.A03(new C194939Hi(uri, r8, r9, EnumC45771zl.SIZE_32, uri, uri, C9Z8.A19, string, uri, C24750yX.A07(str), 0, 0, 3000L, false));
        }
    }
}
