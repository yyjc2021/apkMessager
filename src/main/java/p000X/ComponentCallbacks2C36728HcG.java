package p000X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.HcG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ComponentCallbacks2C36728HcG implements ComponentCallbacks2, InterfaceC09170Jg {
    public final Set A00;

    public ComponentCallbacks2C36728HcG(Context context, InterfaceC24090wu interfaceC24090wu) {
        Set setSynchronizedSet = Collections.synchronizedSet(AbstractC165607oQ.A1B());
        C24750yX.A0C(setSynchronizedSet);
        this.A00 = setSynchronizedSet;
        context.getApplicationContext().registerComponentCallbacks(this);
        if (interfaceC24090wu != null) {
            interfaceC24090wu.A6J(this);
        }
    }

    private final void A00() {
        Iterator it = AbstractC12100Xa.A0m(this.A00).iterator();
        while (it.hasNext()) {
            ((InterfaceC44373Kvb) it.next()).Byx();
        }
    }

    @Override // p000X.InterfaceC09840My
    public void BoP(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        if (c04o == C04O.RED) {
            A00();
        }
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        if (c04o == C04O.RED) {
            A00();
        }
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        if (c04o == C04O.RED) {
            A00();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        A00();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 80) {
            A00();
        }
    }
}
