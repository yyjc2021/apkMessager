package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.common.BaseHTBottomSheetDialogFragment;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: X.AtC */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnShowListenerC22880AtC implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f1021$t;
    public final Object A00;

    public DialogInterfaceOnShowListenerC22880AtC(Object obj, int i) {
        this.f1021$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0078  */
    @Override // android.content.DialogInterface.OnShowListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onShow(DialogInterface dialogInterface) {
        Button button;
        BottomSheetBehavior bottomSheetBehaviorA1V;
        switch (this.f1021$t) {
            case 0:
                bottomSheetBehaviorA1V = ((BaseHTBottomSheetDialogFragment) this.A00).A1R();
                bottomSheetBehaviorA1V.A0B(3);
                return;
            case 1:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0J;
                if (button == null) {
                    throw AnonymousClass001.A0O();
                }
                break;
            case 2:
                button = ((DialogInterfaceC37358Hog) this.A00).A00.A0K;
                if (button == null) {
                    throw AnonymousClass001.A0O();
                }
                break;
            case 3:
                C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
                View viewFindViewById = ((Dialog) dialogInterface).findViewById(R.id._name_removed__res_0x7f0b0697);
                if (viewFindViewById != null) {
                    BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                    if (!(baseMigBottomSheetDialogFragment instanceof MetaAiThreadSummaryBottomSheet)) {
                        viewFindViewById.setBackgroundResource(0);
                    }
                    if (Build.VERSION.SDK_INT >= 35) {
                        if (baseMigBottomSheetDialogFragment.getContext() instanceof ContextWrapper) {
                            Context context = baseMigBottomSheetDialogFragment.getContext();
                            C24750yX.A0K(context, "null cannot be cast to non-null type android.content.ContextWrapper");
                            if (((ContextWrapper) context).getBaseContext() != null) {
                                if (baseMigBottomSheetDialogFragment.requireContext().getApplicationInfo().targetSdkVersion >= 35) {
                                    viewFindViewById.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC22929Au1(baseMigBottomSheetDialogFragment));
                                }
                            }
                        }
                        bottomSheetBehaviorA1V.A0B(3);
                        return;
                    }
                }
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment2 = (BaseMigBottomSheetDialogFragment) this.A00;
                if (baseMigBottomSheetDialogFragment2.skipCollapsedState) {
                    bottomSheetBehaviorA1V = baseMigBottomSheetDialogFragment2.A1V();
                    bottomSheetBehaviorA1V.A0B(3);
                    return;
                }
                return;
            default:
                View viewFindViewById2 = ((Dialog) this.A00).findViewById(R.id._name_removed__res_0x7f0b0697);
                if (viewFindViewById2 != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
                    layoutParams.height = -1;
                    viewFindViewById2.setLayoutParams(layoutParams);
                    bottomSheetBehaviorA1V = BottomSheetBehavior.A02(viewFindViewById2);
                    C24750yX.A0C(bottomSheetBehaviorA1V);
                    bottomSheetBehaviorA1V.A0B(3);
                    return;
                }
                return;
        }
        button.setTextColor(EnumC22631Aot.RED.colorInt);
    }
}
