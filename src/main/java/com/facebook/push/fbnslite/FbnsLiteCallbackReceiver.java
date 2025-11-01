package com.facebook.push.fbnslite;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC33001b8;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C208929wO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.RunnableC50133ODt;

/* loaded from: classes9.dex */
public class FbnsLiteCallbackReceiver extends BroadcastReceiver {
    public final C273418w A00 = C273518x.A00(132531);
    public final C273418w A01 = C273518x.A00(69577);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-51479263);
        C24750yX.A0I(context, intent);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        AbstractC33001b8.A00(context);
        ((C208929wO) C273418w.A0D(this.A01)).A00(fbUserSessionA08, new RunnableC50133ODt(intent, fbUserSessionA08, this));
        C0DX.A0D(311887440, iA01, intent);
    }
}
