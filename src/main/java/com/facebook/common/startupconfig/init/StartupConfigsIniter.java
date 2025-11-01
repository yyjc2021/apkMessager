package com.facebook.common.startupconfig.init;

import android.os.SystemClock;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p000X.C056002b;
import p000X.C1BN;
import p000X.C272118f;
import p000X.C46a;
import p000X.C98654jG;

/* loaded from: classes4.dex */
public final class StartupConfigsIniter implements C46a {
    public final C98654jG A00 = (C98654jG) C272118f.A01(68648);

    @Override // p000X.C46a
    public int Afn() {
        return -1;
    }

    @Override // p000X.C46a
    public void Bwy(int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C98654jG c98654jG = this.A00;
        if (SystemClock.elapsedRealtime() - C98654jG.A05.get() <= 10000) {
            C056002b.A00(c98654jG.A00);
        } else {
            C1BN.A09();
            c98654jG.A00();
        }
    }
}
