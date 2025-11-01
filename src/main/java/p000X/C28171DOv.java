package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragmentContainer;
import com.facebook.messaging.media.mediapicker.standalone.composer.fragment.StandaloneMediaPickerFragment;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.DOv */
/* loaded from: classes6.dex */
public final class C28171DOv implements InterfaceC55863RrH {
    public boolean A00;
    public final /* synthetic */ StandaloneMediaPickerFragment A01;

    public C28171DOv(StandaloneMediaPickerFragment standaloneMediaPickerFragment) {
        this.A01 = standaloneMediaPickerFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(int i) {
        LithoView lithoView;
        StandaloneMediaPickerFragment standaloneMediaPickerFragment = this.A01;
        standaloneMediaPickerFragment.A00 = i;
        boolean z = this.A00;
        if (i != 0) {
            ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer = ((ExpandableBottomSheetDialogFragment) standaloneMediaPickerFragment).A00;
            if (expandableBottomSheetDialogFragmentContainer != null) {
                expandableBottomSheetDialogFragmentContainer.A0U(i, z);
                lithoView = standaloneMediaPickerFragment.A01;
                if (lithoView == null) {
                }
            }
            C24750yX.A0O("container");
            throw C0RU.createAndThrow();
        }
        ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer2 = ((ExpandableBottomSheetDialogFragment) standaloneMediaPickerFragment).A00;
        if (expandableBottomSheetDialogFragmentContainer2 != null) {
            expandableBottomSheetDialogFragmentContainer2.A0U(i, false);
            lithoView = standaloneMediaPickerFragment.A01;
            if (lithoView == null) {
                lithoView.setTranslationY(standaloneMediaPickerFragment.A00 > 0 ? -AbstractC93744aC.A05(standaloneMediaPickerFragment).getDimension(C01882._name_removed__res_0x7f19000e) : 0.0f);
                return;
            }
            return;
        }
        C24750yX.A0O("container");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB0(int i) {
        A00(i);
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB8(boolean z, int i) {
        if (z) {
            A00(i);
        } else if (i == 0) {
            A00(0);
        }
    }

    @Override // p000X.InterfaceC55863RrH
    public void CLr(boolean z) {
        this.A00 = z;
    }
}
