package com.facebook.rtc.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC103204s7;
import p000X.AbstractC165627oS;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C40531pn;
import p000X.C48c;
import p000X.C78343kV;
import p000X.C99234kL;

/* loaded from: classes5.dex */
public final class RtcDeviceStateBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(1710371530);
        C24750yX.A0I(context, intent);
        if (C24750yX.areEqual(intent.getAction(), "android.intent.action.ACTION_SHUTDOWN")) {
            C40531pn c40531pn = (C40531pn) AbstractC165627oS.A0w(AbstractC93764aE.A08(context));
            if (c40531pn.A00 != 0) {
                C99234kL c99234kL = (C99234kL) C272118f.A01(49167);
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C0Js c0Js = (C0Js) C272118f.A01(65751);
                C78343kV.A03.A05("RtcDeviceStateBroadcastReceiver", "Logging device shutdown info for ongoing RTC call %d %s", Integer.valueOf(Math.round(c99234kL.A01() * 100.0f)), c40531pn.A0j);
                C48c c48cEdit = fbSharedPreferencesA0W.edit();
                c48cEdit.CkB(AbstractC103204s7.A0Q, c0Js.now());
                c48cEdit.Ck8(AbstractC103204s7.A0O, Math.round(c99234kL.A01() * 100.0f));
                c48cEdit.CkF(AbstractC103204s7.A0P, c40531pn.A0j);
                c48cEdit.commitImmediately();
            }
            i = 1828570254;
        } else {
            i = -2109117098;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
