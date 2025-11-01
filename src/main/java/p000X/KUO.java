package p000X;

import com.facebook.litho.widget.LithoScrollView;

/* loaded from: classes8.dex */
public final class KUO implements Runnable {
    public static final String __redex_internal_original_name = "LithoScrollView$setScrollPosition$1";
    public final /* synthetic */ IFG A00;
    public final /* synthetic */ LithoScrollView A01;

    public KUO(IFG ifg, LithoScrollView lithoScrollView) {
        this.A01 = lithoScrollView;
        this.A00 = ifg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.setScrollY(this.A00.A00);
    }
}
