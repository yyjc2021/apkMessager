package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.fig.listitem.FigListItem;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.Hx7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37767Hx7 extends C62082rd {
    public static final String __redex_internal_original_name = "OfflineExperimentDetailFragment";
    public MJG A00;
    public N27 A01;
    public C44955LEa A02;

    public static void A01(C37767Hx7 c37767Hx7) {
        ViewGroup viewGroup = (ViewGroup) AbstractC22352AkD.A07(c37767Hx7, R.id._name_removed__res_0x7f0b0fb9);
        viewGroup.removeAllViews();
        int iA00 = C44955LEa.A00(c37767Hx7.A02, c37767Hx7.A00);
        FigListItem figListItem = new FigListItem(c37767Hx7.getContext(), 2);
        figListItem.A0K(2132029478);
        if (iA00 == -1) {
            figListItem.A0L("\u2713");
        }
        figListItem.setOnClickListener(new ViewOnClickListenerC42234Jzr(iA00, 0, c37767Hx7));
        viewGroup.addView(figListItem);
        for (int i = 0; i < c37767Hx7.A00.groupCount; i++) {
            FigListItem figListItem2 = new FigListItem(c37767Hx7.getContext(), 2);
            figListItem2.A0O(c37767Hx7.A00.A00(i));
            if (iA00 == i) {
                figListItem2.A0L("\u2713");
            }
            figListItem2.setOnClickListener(new ViewOnClickListenerC42232Jzp(c37767Hx7, iA00, i));
            viewGroup.addView(figListItem2);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = (C44955LEa) AbstractC272018e.A05(131282);
        this.A01 = (N27) AbstractC272018e.A05(131833);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2076617418);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e053f);
        C0DX.A08(-453738031, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A00 = MJG.valueOf(bundle2.getString("offline_experiment_selected"));
            ((FigListItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fba)).A0M(this.A00.name);
            ((FigListItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fbb)).A0M(Integer.toString((this.A00.groupSize * 100) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS));
            ((FigListItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fbc)).A0M(this.A00.startDate.toString());
            ((FigListItem) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0fb8)).A0M(this.A00.endDate.toString());
            A01(this);
        }
    }
}
