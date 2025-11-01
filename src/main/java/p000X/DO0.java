package p000X;

import android.view.View;
import com.facebook.messaging.photos.editing.photolayer.photopicker.PhotoPickerBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class DO0 implements InterfaceC44521Ky3 {
    public final /* synthetic */ PhotoPickerBottomSheetFragment A00;

    public DO0(PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment) {
        this.A00 = photoPickerBottomSheetFragment;
    }

    @Override // p000X.InterfaceC44521Ky3
    public C0X0 Apn() {
        return AbstractC22355AkG.A0C(this.A00);
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW4() {
        PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        return photoPickerBottomSheetFragment.A00 != null;
    }

    @Override // p000X.InterfaceC44521Ky3
    public boolean BW5() {
        if (!BW4()) {
            return false;
        }
        PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment = this.A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        View view = photoPickerBottomSheetFragment.A00;
        return view != null && view.getVisibility() == 0;
    }
}
