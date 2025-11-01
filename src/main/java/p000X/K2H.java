package p000X;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.view.View;

/* loaded from: classes8.dex */
public final class K2H implements U7T {

    /* renamed from: $t */
    public final int f2343$t;
    public final Object A00;
    public final Object A01;

    public K2H(Object obj, Object obj2, int i) {
        this.f2343$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.U7T
    public void dispose() {
        Context applicationContext;
        ComponentCallbacks componentCallbacks;
        switch (this.f2343$t) {
            case 0:
                C41641Jkx c41641Jkx = (C41641Jkx) this.A00;
                View view = (View) this.A01;
                int i = c41641Jkx.A00 - 1;
                c41641Jkx.A00 = i;
                if (i == 0) {
                    C0B9.A00(view, null);
                    C0VV.A01(view, null);
                    view.removeOnAttachStateChangeListener(c41641Jkx.A0A);
                    return;
                }
                return;
            case 1:
                applicationContext = ((Context) this.A01).getApplicationContext();
                componentCallbacks = (TWR) this.A00;
                break;
            default:
                applicationContext = ((Context) this.A01).getApplicationContext();
                componentCallbacks = (TWQ) this.A00;
                break;
        }
        applicationContext.unregisterComponentCallbacks(componentCallbacks);
    }
}
