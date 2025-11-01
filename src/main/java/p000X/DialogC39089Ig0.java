package p000X;

import android.content.Context;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragmentContainer;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;

/* renamed from: X.Ig0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39089Ig0 extends DialogC64822wf {

    /* renamed from: $t */
    public final int f2266$t = 0;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39089Ig0(Context context, ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment, int i) {
        super(context, expandableBottomSheetDialogFragment, i);
        this.A00 = expandableBottomSheetDialogFragment;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (this.f2266$t != 0) {
            super.onBackPressed();
            return;
        }
        ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment = (ExpandableBottomSheetDialogFragment) this.A00;
        if (expandableBottomSheetDialogFragment.A1a()) {
            return;
        }
        if (expandableBottomSheetDialogFragment.A1X()) {
            ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer = expandableBottomSheetDialogFragment.A00;
            if (expandableBottomSheetDialogFragmentContainer == null) {
                C24750yX.A0O("container");
                throw C0RU.createAndThrow();
            }
            if (expandableBottomSheetDialogFragmentContainer.getLayoutParams().height == expandableBottomSheetDialogFragmentContainer.A01 - expandableBottomSheetDialogFragmentContainer.A03) {
                expandableBottomSheetDialogFragmentContainer.A07 = true;
                ExpandableBottomSheetDialogFragmentContainer.A00(expandableBottomSheetDialogFragmentContainer, expandableBottomSheetDialogFragmentContainer.A02);
                return;
            }
        }
        super.onBackPressed();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC39089Ig0(Context context, FullScreenDialogFragment fullScreenDialogFragment, int i) {
        super(context, fullScreenDialogFragment, i);
        this.A00 = fullScreenDialogFragment;
    }
}
