package p000X;

import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class HA5 implements Runnable {
    public static final String __redex_internal_original_name = "EphemeralMediaViewerComposerController$2";
    public final /* synthetic */ GJJ A00;

    public HA5(GJJ gjj) {
        this.A00 = gjj;
    }

    @Override // java.lang.Runnable
    public void run() {
        GJJ gjj = this.A00;
        C136646ar c136646ar = gjj.A08;
        Preconditions.checkNotNull(c136646ar);
        c136646ar.A1q((InterfaceC187048r6) gjj.A06.get());
        gjj.A08.A1h();
        C33804Fvz c33804Fvz = gjj.A0A;
        if (c33804Fvz != null) {
            C41958JsT.A01(c33804Fvz.A00);
        }
    }
}
