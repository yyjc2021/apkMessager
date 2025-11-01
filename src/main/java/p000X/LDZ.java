package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class LDZ implements Runnable {
    public static final String __redex_internal_original_name = "CDSBloksBottomSheetDelegate$prepareEntryAndPushToNavStackEager$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ LDX A01;
    public final /* synthetic */ C44945LDp A02;

    public LDZ(Context context, LDX ldx, C44945LDp c44945LDp) {
        this.A01 = ldx;
        this.A00 = context;
        this.A02 = c44945LDp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A09(this.A00, this.A02);
    }
}
