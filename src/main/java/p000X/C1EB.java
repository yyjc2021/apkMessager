package p000X;

import android.provider.Settings;

/* renamed from: X.1EB */
/* loaded from: classes2.dex */
public final class C1EB extends L77 {
    public boolean A00 = false;
    public final Object A02 = new Object();
    public Boolean A01 = null;

    public static void A00(C1EB c1eb, Boolean bool) {
        synchronized (c1eb.A02) {
            c1eb.A01 = bool;
        }
    }

    @Override // p000X.L77
    public boolean A0B() {
        boolean zCanDrawOverlays;
        boolean z;
        synchronized (this.A02) {
            Boolean bool = this.A01;
            if (bool != null) {
                zCanDrawOverlays = bool.booleanValue();
                z = true;
            } else {
                zCanDrawOverlays = false;
                z = false;
            }
        }
        if (!z) {
            zCanDrawOverlays = Settings.canDrawOverlays(super.A01);
            A00(this, Boolean.valueOf(zCanDrawOverlays));
            if (!this.A00) {
                this.A00 = true;
                C19510oB.A04(new C63252tb(this, 1), false);
            }
        }
        return zCanDrawOverlays;
    }
}
