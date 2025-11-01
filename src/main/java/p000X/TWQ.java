package p000X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.Deprecated;

/* loaded from: classes11.dex */
public final class TWQ implements ComponentCallbacks2 {
    public final /* synthetic */ TEQ A00;

    public TWQ(TEQ teq) {
        this.A00 = teq;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.A00.A00();
    }

    @Override // android.content.ComponentCallbacks
    @Deprecated(message = "This callback is superseded by onTrimMemory")
    public void onLowMemory() {
        this.A00.A00();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        this.A00.A00();
    }
}
