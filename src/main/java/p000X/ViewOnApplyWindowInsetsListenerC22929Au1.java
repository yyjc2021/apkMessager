package p000X;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;

/* renamed from: X.Au1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnApplyWindowInsetsListenerC22929Au1 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ BaseMigBottomSheetDialogFragment A00;

    public ViewOnApplyWindowInsetsListenerC22929Au1(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment) {
        this.A00 = baseMigBottomSheetDialogFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    @Override // android.view.View.OnApplyWindowInsetsListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        boolean z;
        boolean zA0Q = C24750yX.A0Q(0, view, windowInsets);
        BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        if (baseMigBottomSheetDialogFragment.A1O()) {
            z = baseMigBottomSheetDialogFragment.A1b();
        }
        int iSystemBars = WindowInsets.Type.systemBars();
        if (z) {
            iSystemBars |= WindowInsets.Type.ime();
        }
        Insets insets = windowInsets.getInsets(iSystemBars);
        C24750yX.A0C(insets);
        if (BaseMigBottomSheetDialogFragment.A08(baseMigBottomSheetDialogFragment) instanceof C22951AuO) {
            BottomSheetBehavior bottomSheetBehaviorA1V = baseMigBottomSheetDialogFragment.bottomSheetBehavior;
            if (bottomSheetBehaviorA1V == null) {
                bottomSheetBehaviorA1V = baseMigBottomSheetDialogFragment.A1V();
            }
            bottomSheetBehaviorA1V.A0D(Math.min((int) (AbstractC22950AuN.A00(baseMigBottomSheetDialogFragment.requireContext()) * (100.0f / 100.0f)), ((int) (AbstractC22950AuN.A00(baseMigBottomSheetDialogFragment.requireContext()) * (((C22951AuO) r8).A00 / 100.0f))) + insets.bottom), false);
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        view.setPadding(insets.left, Math.max(insets.top - iArr[zA0Q ? 1 : 0], 0), insets.right, 0);
        BaseMigBottomSheetDialogFragment.A09(baseMigBottomSheetDialogFragment, insets.bottom);
        C22948AuL c22948AuL = (C22948AuL) C28231Dh.A01(AbstractC93734aB.A0B(view), 83198);
        int i = windowInsets.getInsets(8).bottom - windowInsets.getInsets(2).bottom;
        if (i < 0) {
            i = 0;
        }
        Iterator it = c22948AuL.A00.iterator();
        while (it.hasNext()) {
            C28172DOw c28172DOw = ((C26954CmI) it.next()).A00;
            if (c28172DOw.A00() && c28172DOw.A00 == 0 && i != 0) {
                c28172DOw.A06.invoke(Boolean.valueOf(zA0Q), Integer.valueOf(i));
            }
        }
        return WindowInsets.CONSUMED;
    }
}
