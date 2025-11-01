package com.facebook.xapp.messaging.events.common.lifecycle;

import androidx.activity.result.ActivityResult;
import java.util.List;
import p000X.C24750yX;
import p000X.InterfaceC872644c;

/* loaded from: classes7.dex */
public final class OnActivityResult implements InterfaceC872644c {
    public final ActivityResult A00;

    public OnActivityResult(ActivityResult activityResult) {
        C24750yX.A0G(activityResult, 1);
        this.A00 = activityResult;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}
