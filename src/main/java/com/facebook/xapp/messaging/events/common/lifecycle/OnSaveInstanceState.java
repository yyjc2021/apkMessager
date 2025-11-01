package com.facebook.xapp.messaging.events.common.lifecycle;

import android.os.Bundle;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState;
import java.util.List;
import p000X.InterfaceC872644c;

/* loaded from: classes4.dex */
public class OnSaveInstanceState implements InterfaceC872644c {
    public final Bundle A00;

    public OnSaveInstanceState(Bundle bundle) {
        this.A00 = bundle;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return this instanceof OnThreadSaveInstanceState ? "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState" : "com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        if (this instanceof OnThreadSaveInstanceState) {
            return OnThreadSaveInstanceState.A01;
        }
        return null;
    }
}
