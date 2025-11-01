package p000X;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes6.dex */
public final class DDK implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f1162$t;
    public final Object A00;
    public final Object A01;

    public DDK(Object obj, Object obj2, int i) {
        this.f1162$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        Button button;
        Object objA0o;
        MigColorScheme migColorScheme;
        switch (this.f1162$t) {
            case 0:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                objA0o = AbstractC165617oR.A0o(this.A01);
                migColorScheme = (MigColorScheme) objA0o;
                button.setTextColor(migColorScheme.B98());
                return;
            case 1:
            case 2:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = (PromptResponsesThreeDotMenusBottomSheetFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                migColorScheme = promptResponsesThreeDotMenusBottomSheetFragment.A01;
                if (migColorScheme == null) {
                    AbstractC22352AkD.A15();
                    throw C0RU.createAndThrow();
                }
                button.setTextColor(migColorScheme.B98());
                return;
            case 3:
                button = ((DialogInterfaceC37358Hog) this.A01).A00.A0K;
                objA0o = this.A00;
                migColorScheme = (MigColorScheme) objA0o;
                button.setTextColor(migColorScheme.B98());
                return;
            default:
                View viewFindViewById = ((Dialog) this.A00).findViewById(R.id._name_removed__res_0x7f0b0697);
                if (viewFindViewById != null) {
                    CHM chm = (CHM) this.A01;
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.height = -1;
                    viewFindViewById.setLayoutParams(layoutParams);
                    BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(viewFindViewById);
                    C24750yX.A0C(bottomSheetBehaviorA02);
                    bottomSheetBehaviorA02.A0B(3);
                    AbstractC22353AkE.A0k(chm.A04).A01(CDQ.A00);
                    return;
                }
                return;
        }
    }
}
