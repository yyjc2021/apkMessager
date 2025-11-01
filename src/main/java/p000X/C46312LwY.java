package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;

/* renamed from: X.LwY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46312LwY extends LSh {
    public static final String __redex_internal_original_name = "DDAuthConfirmFragment";

    @Override // p000X.LSh, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        DynamicDescriptorParams dynamicDescriptorParams;
        int iA02 = C0DX.A02(441499347);
        C24750yX.A0G(layoutInflater, 0);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewOnCreateView == null) {
            i = -266109336;
        } else {
            TextView textViewA0D = ECF.A0D(viewOnCreateView, R.id._name_removed__res_0x7f0b064d);
            if (textViewA0D != null && (dynamicDescriptorParams = this.A00) != null) {
                textViewA0D.setText(dynamicDescriptorParams.A03);
            }
            i = 491581840;
        }
        C0DX.A08(i, iA02);
        return viewOnCreateView;
    }
}
