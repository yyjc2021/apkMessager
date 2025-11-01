package p000X;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class Jv1 implements ComponentCallbacks {
    public final /* synthetic */ C40265J7g A00;

    public Jv1(C40265J7g c40265J7g) {
        this.A00 = c40265J7g;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C40265J7g c40265J7g = this.A00;
        EnumC39923Ix6 enumC39923Ix6A01 = AbstractC41092Jc1.A01(c40265J7g.A01.getRotation());
        if (c40265J7g.A04 != enumC39923Ix6A01) {
            c40265J7g.A04 = enumC39923Ix6A01;
            Iterator it = c40265J7g.A07.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
