package p000X;

/* renamed from: X.KQe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42900KQe implements Runnable {
    public static final String __redex_internal_original_name = "ActionSheetNativeBaseDialog$dismissWithSlidingAnimation$1";
    public final /* synthetic */ DialogC37023HhI A00;

    public RunnableC42900KQe(DialogC37023HhI dialogC37023HhI) {
        this.A00 = dialogC37023HhI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogC37023HhI dialogC37023HhI = this.A00;
        if (dialogC37023HhI.isShowing()) {
            super/*android.app.Dialog*/.dismiss();
        }
    }
}
