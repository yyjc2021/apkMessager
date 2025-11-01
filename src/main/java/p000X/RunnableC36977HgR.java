package p000X;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: X.HgR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36977HgR implements Runnable {
    public static final String __redex_internal_original_name = "BottomSheetBehavior$SettleRunnable";
    public int A00;
    public boolean A01;
    public final View A02;
    public final /* synthetic */ BottomSheetBehavior A03;

    public RunnableC36977HgR(View view, BottomSheetBehavior bottomSheetBehavior, int i) {
        this.A03 = bottomSheetBehavior;
        this.A02 = view;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        BottomSheetBehavior bottomSheetBehavior = this.A03;
        HW0 hw0 = bottomSheetBehavior.A0J;
        if (hw0 == null || !hw0.A0E()) {
            bottomSheetBehavior.A0C(this.A00);
        } else {
            this.A02.postOnAnimation(this);
        }
        this.A01 = false;
    }
}
