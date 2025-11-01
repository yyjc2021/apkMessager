package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public final class F2n extends C30607EVz {
    public static final String __redex_internal_original_name = "OmnipickerGlobalSearchFragment";
    public C34418GQk A00;

    @Override // p000X.C30607EVz, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(378733501);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        C34229GDq c34229GDq = this.A0K;
        c34229GDq.A0O = this.A04.getResources().getString(2132023260);
        C34229GDq.A00(c34229GDq);
        C0DX.A08(-2065152238, iA02);
        return viewOnCreateView;
    }

    @Override // p000X.C30607EVz, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        A1Y(requireArguments());
    }
}
