package com.facebook.xapp.messaging.events.common.threadview.threadlifecycle;

import android.os.Bundle;
import com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC90674Kz;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class OnThreadSaveInstanceState extends OnSaveInstanceState {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState");
    public final AbstractC90674Kz A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnThreadSaveInstanceState(Bundle bundle, AbstractC90674Kz abstractC90674Kz) {
        super(bundle);
        C24750yX.A0G(abstractC90674Kz, 1);
        this.A00 = abstractC90674Kz;
    }
}
