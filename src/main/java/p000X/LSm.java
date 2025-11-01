package p000X;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes9.dex */
public final class LSm extends C62082rd {
    public static final String __redex_internal_original_name = "AuthAppLockFragment";
    public ColorDrawable A00;
    public boolean A01;
    public final C273418w A02 = C273318u.A00(98498);

    public LSm() {
        C273318u.A02(this, 66203);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A01 = bundle2.getBoolean(__redex_internal_original_name);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        int iA02 = C0DX.A02(1902515920);
        C24750yX.A0G(layoutInflater, 0);
        if (this.A01) {
            viewInflate = null;
        } else {
            C273418w.A0G(this.A02);
            viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e008f, viewGroup, false);
        }
        C0DX.A08(-924817122, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A01) {
            return;
        }
        View viewA0M = AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b018e);
        ColorDrawable colorDrawable = new ColorDrawable();
        this.A00 = colorDrawable;
        viewA0M.setBackground(colorDrawable);
    }
}
