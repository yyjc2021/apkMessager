package p000X;

/* loaded from: classes8.dex */
public final class KRA implements Runnable {
    public static final String __redex_internal_original_name = "VinylStickerDrawable$redrawRunnable$1";
    public final /* synthetic */ C38272IEf A00;

    public KRA(C38272IEf c38272IEf) {
        this.A00 = c38272IEf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C38272IEf c38272IEf = this.A00;
        c38272IEf.A03 = false;
        float f = c38272IEf.A00 + 1.08f;
        c38272IEf.A00 = f;
        if (f >= 360.0f) {
            c38272IEf.A00 = f - 360.0f;
        }
        c38272IEf.invalidateSelf();
    }
}
