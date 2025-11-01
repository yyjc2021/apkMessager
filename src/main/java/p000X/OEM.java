package p000X;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class OEM implements Runnable {
    public static final String __redex_internal_original_name = "zzb";
    public final /* synthetic */ AbstractC48406N3h A00;
    public final /* synthetic */ N3X A01;
    public final /* synthetic */ String A02;

    public OEM(AbstractC48406N3h abstractC48406N3h, N3X n3x, String str) {
        this.A00 = abstractC48406N3h;
        this.A02 = str;
        this.A01 = n3x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N3X n3x = this.A01;
        if (n3x.A00 > 0) {
            AbstractC48406N3h abstractC48406N3h = this.A00;
            Bundle bundle = n3x.A01;
            abstractC48406N3h.A05(bundle != null ? bundle.getBundle(this.A02) : null);
        }
        if (n3x.A00 >= 2) {
            this.A00.A03();
        }
        if (n3x.A00 >= 3) {
            this.A00.A02();
        }
        if (n3x.A00 >= 4) {
            this.A00.A04();
        }
    }
}
