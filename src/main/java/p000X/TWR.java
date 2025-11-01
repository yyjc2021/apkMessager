package p000X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.Reference;
import java.util.Iterator;
import kotlin.Deprecated;

/* loaded from: classes11.dex */
public final class TWR implements ComponentCallbacks2 {
    public final /* synthetic */ Configuration A00;
    public final /* synthetic */ C58322T9q A01;

    public TWR(Configuration configuration, C58322T9q c58322T9q) {
        this.A00 = configuration;
        this.A01 = c58322T9q;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.A00;
        configuration2.updateFrom(configuration);
        Iterator itA10 = AnonymousClass001.A10(this.A01.A00);
        while (itA10.hasNext()) {
            ((Reference) C18P.A0g(itA10)).get();
            itA10.remove();
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    @Deprecated(message = "This callback is superseded by onTrimMemory")
    public void onLowMemory() {
        this.A01.A00.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        this.A01.A00.clear();
    }
}
