package p000X;

/* loaded from: classes8.dex */
public final class HV8 implements Runnable {
    public static final String __redex_internal_original_name = "DrawableWrapper$invalidateDrawable$1";
    public final /* synthetic */ HV5 A00;

    public HV8(HV5 hv5) {
        this.A00 = hv5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.invalidateSelf();
    }
}
