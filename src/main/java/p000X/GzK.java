package p000X;

import android.content.Intent;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GzK implements InterfaceC24600yD {
    public final /* synthetic */ C34809Gfg A00;

    public GzK(C34809Gfg c34809Gfg) {
        this.A00 = c34809Gfg;
    }

    @Override // p000X.InterfaceC24600yD
    public void Csq(Intent intent) {
        Iterator it = this.A00.A05.iterator();
        while (it.hasNext()) {
            it.next();
            GM0.A00(intent);
        }
    }
}
