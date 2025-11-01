package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.accountlogin.fragment.AccountLoginFbAccessTokenFromPluginFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.listview.EmptyListViewItem;

/* renamed from: X.Lsr */
/* loaded from: classes9.dex */
public abstract class AbstractC46181Lsr extends AbstractC44967LEr {
    public static final String __redex_internal_original_name = "AccountLoginBaseLayoutFragment";

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(845024215);
        if (!(this instanceof C46179Lsp) && !(this instanceof C46178Lso) && (this instanceof C46177Lsm)) {
            C0DX.A08(-2001169505, iA02);
            return null;
        }
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e058a);
        C0DX.A08(1240363114, iA02);
        return viewA0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0028  */
    @Override // p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onViewCreated(View view, Bundle bundle) {
        View viewRequireViewById;
        super.onViewCreated(view, bundle);
        if ((this instanceof C46179Lsp) || (this instanceof C46178Lso)) {
            viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b149e);
        } else {
            if (this instanceof C46177Lsm) {
                return;
            }
            if (this instanceof AccountLoginFbAccessTokenFromPluginFragment) {
                C24750yX.A0G(view, 0);
                viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b149e);
                C24750yX.A0C(viewRequireViewById);
            }
        }
        ((EmptyListViewItem) viewRequireViewById).A0G(true);
    }
}
