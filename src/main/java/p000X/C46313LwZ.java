package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.LwZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46313LwZ extends LSh {
    public static final String __redex_internal_original_name = "DDFinalNoticeFragment";
    public boolean A00;

    @Override // p000X.LSh, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ImageView imageViewA0k;
        int iA02 = C0DX.A02(1230734060);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A00 = bundle2.getBoolean("attempts_exhausted", false);
        }
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewOnCreateView != null && (imageViewA0k = AbstractC36435HSq.A0k(viewOnCreateView, R.id._name_removed__res_0x7f0b065d)) != null) {
            boolean z = this.A00;
            int i = C01892.community_commerce_badge;
            if (z) {
                i = C01892.payments_growth_assets_warningbadge;
            }
            imageViewA0k.setImageResource(i);
        }
        C0DX.A08(914510672, iA02);
        return viewOnCreateView;
    }
}
