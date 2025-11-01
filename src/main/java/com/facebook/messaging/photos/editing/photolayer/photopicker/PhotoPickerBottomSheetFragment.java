package com.facebook.messaging.photos.editing.photolayer.photopicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C40646JMo;
import p000X.C6HV;

/* loaded from: classes6.dex */
public final class PhotoPickerBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public View A00;
    public C40646JMo A01;
    public C6HV A02;

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1F(bundle, layoutInflater, view, viewGroup);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2038207171);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-1248244806, iA02);
    }
}
