package p000X;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;

/* renamed from: X.QpC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ComponentCallbacksC54103QpC implements ComponentCallbacks {
    public final /* synthetic */ AbstractC51389OsH A00;

    public ComponentCallbacksC54103QpC(AbstractC51389OsH abstractC51389OsH) {
        this.A00 = abstractC51389OsH;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.A00.onLowMemory();
    }
}
