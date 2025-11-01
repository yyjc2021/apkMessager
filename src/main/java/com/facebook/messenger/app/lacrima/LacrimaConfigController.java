package com.facebook.messenger.app.lacrima;

import android.content.Context;
import com.facebook.inject.FbInjector;
import p000X.C10400Pn;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes.dex */
public final class LacrimaConfigController {
    public final Context A00;
    public final C273418w A01;

    public static final C10400Pn A00(LacrimaConfigController lacrimaConfigController) {
        return (C10400Pn) lacrimaConfigController.A01.A0L();
    }

    public LacrimaConfigController() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273318u.A00(293);
    }
}
