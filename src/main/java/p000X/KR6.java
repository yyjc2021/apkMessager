package p000X;

/* loaded from: classes8.dex */
public final class KR6 implements Runnable {
    public static final String __redex_internal_original_name = "FDSTooltipView$onAttachedToWindow$1";
    public final /* synthetic */ C37298Hmk A00;

    public KR6(C37298Hmk c37298Hmk) {
        this.A00 = c37298Hmk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37298Hmk c37298Hmk = this.A00;
        c37298Hmk.requestLayout();
        c37298Hmk.invalidate();
    }
}
