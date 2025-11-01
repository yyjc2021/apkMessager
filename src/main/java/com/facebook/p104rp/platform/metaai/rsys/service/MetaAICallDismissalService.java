package com.facebook.p104rp.platform.metaai.rsys.service;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.facebook.rsys.callmanager.gen.CallApi;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC07770Ce;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C8S7;
import p000X.InterfaceC186928qq;

/* loaded from: classes3.dex */
public final class MetaAICallDismissalService extends Service {
    public String A00;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String string;
        int iA01 = AbstractC07770Ce.A01(this, -697490143);
        int iA04 = C0DX.A04(-1348122078);
        if (intent == null) {
            stopSelf(i2);
            C0DX.A0A(2009119798, iA04);
            AbstractC07770Ce.A03(1572537912, iA01);
            return 2;
        }
        Bundle extras = intent.getExtras();
        if (extras == null || (string = extras.getString("LOCAL_CALL_ID")) == null) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Local call ID missing in MetaAICallDismissalService intent");
            C0DX.A0A(-1271429931, iA04);
            AbstractC07770Ce.A03(24338277, iA01);
            throw illegalStateExceptionA0P;
        }
        this.A00 = string;
        C0DX.A0A(-546620654, iA04);
        AbstractC07770Ce.A03(-117893138, iA01);
        return 3;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        CallApi callApiAZD;
        Function1 function1 = C8S7.A01;
        String str = this.A00;
        if (str == null) {
            C24750yX.A0O("localCallId");
            throw C0RU.createAndThrow();
        }
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) function1.invoke(str);
        if (interfaceC186928qq == null || (callApiAZD = interfaceC186928qq.AZD()) == null) {
            return;
        }
        callApiAZD.end(1, "app_removed_from_recents", true);
        callApiAZD.removeWhenEnded();
    }
}
