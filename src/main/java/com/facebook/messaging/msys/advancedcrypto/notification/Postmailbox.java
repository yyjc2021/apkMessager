package com.facebook.messaging.msys.advancedcrypto.notification;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes3.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    private void TamNotificationHandler_TamNotificationHandleJNI(long j, String str, String str2, String str3, String str4, String str5, Number number, Number number2, Number number3, int i, int i2, String str6, boolean z, String str7, String str8, String str9, Number number4, boolean z2, boolean z3, boolean z4, Number number5, int i3, String str10, String str11, String str12, Number number6, Number number7, Number number8, String str13, int i4, String str14) {
        TamNotificationHandler_TamNotificationHandle(j, str, str2, str3, str4, str5, number, number2, number3, i, i2, str6, z, str7, str8, str9, number4, z2, z3, z4, number5, i3, str10, str11, str12, number6, number7, number8, str13, i4, str14);
    }

    /* renamed from: ACTIncomingMessageNotificationHandlingAndroidPluginExtensionsDestroy */
    public void m91x4c181e83() {
        this.mPluginContext = null;
    }

    public abstract void TamNotificationHandler_TamNotificationHandle(long j, String str, String str2, String str3, String str4, String str5, Number number, Number number2, Number number3, int i, int i2, String str6, boolean z, String str7, String str8, String str9, Number number4, boolean z2, boolean z3, boolean z4, Number number5, int i3, String str10, String str11, String str12, Number number6, Number number7, Number number8, String str13, int i4, String str14);
}
