package p000X;

import android.content.Context;

/* loaded from: classes10.dex */
public final class RU0 implements Runnable {
    public static final String __redex_internal_original_name = "SmartPlayerThreadBooster$addThreadIdToBooster$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;

    public RU0(Context context, int i, long j) {
        this.A00 = i;
        this.A02 = context;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C158007b3.A00(this.A02, this.A00, this.A01);
    }
}
