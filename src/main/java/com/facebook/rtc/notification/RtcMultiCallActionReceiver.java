package com.facebook.rtc.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000X.AbstractC78323kT;
import p000X.AnonymousClass001;
import p000X.C07950Cz;
import p000X.C0DX;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C8S7;
import p000X.EnumC78313kS;
import p000X.InterfaceC186928qq;

/* loaded from: classes3.dex */
public final class RtcMultiCallActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-915029749);
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        if (C07950Cz.A03().A04(context, intent, this)) {
            String action = intent.getAction();
            if (action != null && action.hashCode() == -1016139507 && action.equals("com.facebook.rtc.notification.DECLINE_MULTI_CALL_ACTION")) {
                String stringExtra = intent.getStringExtra("local_call_id");
                if (stringExtra == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0D(1281642503, iA01, intent);
                    throw illegalStateExceptionA0O;
                }
                AbstractC78323kT.A00(EnumC78313kS.A1G, null, stringExtra, null, null);
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(stringExtra);
                if (interfaceC186928qq != null) {
                    interfaceC186928qq.AZD().removeWhenEnded();
                    interfaceC186928qq.AZD().end(0, "decline_multi_call_via_notification", zA0Q);
                }
            } else {
                EnumC78313kS enumC78313kS = EnumC78313kS.A1N;
                String action2 = intent.getAction();
                if (action2 == null) {
                    action2 = "";
                }
                AbstractC78323kT.A00(enumC78313kS, null, null, null, C18O.A0x("action", action2));
            }
            i = 1085486319;
        } else {
            i = 1799415529;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
