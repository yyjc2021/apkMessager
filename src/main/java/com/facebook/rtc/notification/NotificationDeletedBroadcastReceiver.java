package com.facebook.rtc.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.rsys.callmanager.gen.CallApi;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.AbstractC78323kT;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.InterfaceC186928qq;

/* loaded from: classes5.dex */
public final class NotificationDeletedBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        InterfaceC186928qq interfaceC186928qqA0U;
        CallApi callApiAZD;
        int iA01 = C0DX.A01(-176658916);
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        String stringExtra = intent.getStringExtra("notification_type_tag");
        String stringExtra2 = intent.getStringExtra("local_call_id");
        if (stringExtra2 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0D(-1914513611, iA01, intent);
            throw illegalStateExceptionA0O;
        }
        boolean booleanExtra = intent.getBooleanExtra("for_foreground", false);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (stringExtra != null) {
            arrayListA0t.add(stringExtra);
        }
        if (booleanExtra) {
            arrayListA0t.add("foreground");
        }
        AbstractC78323kT.A01("call_notification_dismissed", stringExtra2, null, arrayListA0t, null, false);
        if (intent.getBooleanExtra("end_call_on_notification_dismiss", false) && (interfaceC186928qqA0U = AbstractC165617oR.A0U(stringExtra2)) != null && (callApiAZD = interfaceC186928qqA0U.AZD()) != null) {
            callApiAZD.end(0, "call_notification_dismissed", zA0Q);
        }
        C0DX.A0D(396870345, iA01, intent);
    }
}
