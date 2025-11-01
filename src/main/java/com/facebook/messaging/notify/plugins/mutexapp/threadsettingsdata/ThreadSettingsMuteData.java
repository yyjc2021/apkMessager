package com.facebook.messaging.notify.plugins.mutexapp.threadsettingsdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22363AkO;
import p000X.C0M4;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C34131G8i;
import p000X.C40321pS;
import p000X.C4EB;

/* loaded from: classes9.dex */
public final class ThreadSettingsMuteData {
    public C4EB A00;
    public ThreadSummary A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final C34131G8i A06;
    public final Context A07;

    public ThreadSettingsMuteData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC22363AkO.A1U(fbUserSession, threadKey, c34131G8i, context);
        this.A02 = fbUserSession;
        this.A05 = threadKey;
        this.A06 = c34131G8i;
        this.A07 = context;
        this.A04 = C273318u.A01(context, 16689);
        this.A03 = C27791Ba.A00(context, 65619);
    }

    public static final void A00(ThreadSettingsMuteData threadSettingsMuteData) {
        NotificationSetting notificationSettingB2U;
        NotificationSetting notificationSettingAdG;
        C34131G8i c34131G8i = threadSettingsMuteData.A06;
        C0M4 c0m4 = threadSettingsMuteData.A04.A00;
        C40321pS c40321pS = (C40321pS) c0m4.get();
        FbUserSession fbUserSession = threadSettingsMuteData.A02;
        ThreadSummary threadSummary = threadSettingsMuteData.A01;
        if (threadSummary == null) {
            notificationSettingB2U = NotificationSetting.A05;
        } else {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey == null) {
                notificationSettingB2U = NotificationSetting.A06;
            } else if (threadKey.A15()) {
                notificationSettingB2U = threadSummary.B2U();
            } else if (threadKey.A1T()) {
                c40321pS.A02.get();
                notificationSettingB2U = threadSummary.B2U();
            } else {
                notificationSettingB2U = c40321pS.A02(threadKey);
            }
        }
        c34131G8i.A00(AbstractC22353AkE.A0q(notificationSettingB2U.A02()), "is_muted");
        C40321pS c40321pS2 = (C40321pS) c0m4.get();
        ThreadSummary threadSummary2 = threadSettingsMuteData.A01;
        if (threadSummary2 == null) {
            notificationSettingAdG = NotificationSetting.A05;
        } else {
            ThreadKey threadKey2 = threadSummary2.A0i;
            if (threadKey2 == null || !c40321pS2.A0A(fbUserSession, threadKey2.A06)) {
                notificationSettingAdG = NotificationSetting.A06;
            } else if (threadKey2.A15()) {
                notificationSettingAdG = threadSummary2.AdG();
            } else if (threadKey2.A1T()) {
                c40321pS2.A02.get();
                notificationSettingAdG = threadSummary2.AdG();
            } else {
                notificationSettingAdG = c40321pS2.A01(fbUserSession, threadKey2);
            }
        }
        c34131G8i.A00(AbstractC22353AkE.A0q(notificationSettingAdG.A02()), "is_call_muted");
    }
}
