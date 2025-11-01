package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Img, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39308Img extends AbstractC37359Hoh {
    public static final String __redex_internal_original_name = "NTControllerContainerBottomSheetDialogFragment";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1203295320);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e053a, viewGroup, false);
        C0DX.A08(-1667592809, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        if (bundle == null) {
            C37779HxK c37779HxK = new C37779HxK();
            c37779HxK.setArguments(this.mArguments);
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0O(c37779HxK, R.id._name_removed__res_0x7f0b08f6);
            c0a7A0L.A06();
        }
    }
}
