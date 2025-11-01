package com.facebook.powermanagement;

import android.content.Context;
import android.os.Handler;
import com.facebook.inject.FbInjector;
import p000X.C1Dq;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;

/* loaded from: classes4.dex */
public final class RadioPowerManagerInstaller {
    public Context A00;
    public C1Dq A01;
    public final Handler A02;
    public final C273418w A03;
    public final C273418w A04 = C273518x.A00(68419);

    public RadioPowerManagerInstaller() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        C24750yX.A0B(contextA00);
        this.A03 = C27791Ba.A00(contextA00, 65621);
        this.A02 = (Handler) C272118f.A01(65617);
    }
}
