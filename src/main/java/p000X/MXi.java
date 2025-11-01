package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.fbservice.service.BlueServiceJobIntentService;

/* loaded from: classes9.dex */
public final class MXi {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public void A00() {
        C1Ei c1Ei = (C1Ei) this.A02.get();
        synchronized (c1Ei) {
            c1Ei.A00 = true;
            c1Ei.A03.get();
            Context context = c1Ei.A01;
            Intent intentA0E = C18N.A0E(context, BlueServiceJobIntentService.class);
            intentA0E.setAction("Orca.DRAIN");
            AbstractServiceC21140rA.A01(context, intentA0E, BlueServiceJobIntentService.class);
        }
        ((C60192oE) this.A03.get()).enterLameDuckMode();
    }
}
