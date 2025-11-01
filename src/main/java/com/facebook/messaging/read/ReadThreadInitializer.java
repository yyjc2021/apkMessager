package com.facebook.messaging.read;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.AbstractC93734aB;
import p000X.C272118f;
import p000X.C27U;
import p000X.C49Y;
import p000X.C4BJ;

/* loaded from: classes4.dex */
public final class ReadThreadInitializer {
    public Context A00;
    public final C4BJ A01;
    public final C49Y A02;
    public final C27U A03;

    public ReadThreadInitializer() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A02 = (C49Y) AbstractC93734aB.A12(contextA00);
        this.A01 = (C4BJ) C272118f.A01(66262);
        this.A03 = (C27U) C272118f.A01(16750);
    }
}
