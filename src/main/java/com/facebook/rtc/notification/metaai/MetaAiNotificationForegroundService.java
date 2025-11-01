package com.facebook.rtc.notification.metaai;

import android.content.Intent;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rtc.notification.RtcNotificationForegroundService;
import p000X.AbstractC165617oR;
import p000X.AbstractC76793hO;
import p000X.C78333kU;
import p000X.InterfaceC186928qq;

/* loaded from: classes5.dex */
public final class MetaAiNotificationForegroundService extends RtcNotificationForegroundService {
    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        C78333kU c78333kU;
        Throwable th;
        String str;
        String str2;
        CallApi callApiAZD;
        String str3 = this.A02;
        if (str3 == null) {
            c78333kU = C78333kU.A00;
            th = null;
            str = "MetaAiNotificationForegroundService";
            str2 = "Unable to end session on task removed because of null localCallId";
        } else {
            InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str3);
            if (interfaceC186928qqA0U != null && (callApiAZD = interfaceC186928qqA0U.AZD()) != null) {
                callApiAZD.end(1, AbstractC76793hO.A00(374), true);
                callApiAZD.removeWhenEnded();
                return;
            } else {
                c78333kU = C78333kU.A00;
                th = null;
                str = "MetaAiNotificationForegroundService";
                str2 = "Unable to end session on task removed  because of null call API";
            }
        }
        c78333kU.A06(str, str2, th);
    }
}
