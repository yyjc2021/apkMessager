package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethod$Result;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LSo extends C62082rd {
    public static final String __redex_internal_original_name = "MessengerAccountSearchResultFragment";
    public AccountRecoverySearchAccountMethod$Result A00;
    public InterfaceC44265Ktm A01;
    public C37500Hrv A02;
    public TextView A03;
    public RecyclerView A04;
    public final C0M4 A05 = AbstractC36439HSu.A0Q();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = (C37500Hrv) AbstractC165617oR.A0l(this, 114860);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A00 = (AccountRecoverySearchAccountMethod$Result) bundle2.getParcelable("account_search_result");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(972079747);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e041f);
        C0DX.A08(-607116952, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b003f);
        this.A04 = recyclerView;
        recyclerView.A19(this.A02);
        this.A04.A1G(new LinearLayoutManager(getContext()));
        this.A02.A03 = this.A01;
        AccountRecoverySearchAccountMethod$Result accountRecoverySearchAccountMethod$Result = this.A00;
        Preconditions.checkNotNull(accountRecoverySearchAccountMethod$Result);
        this.A00 = accountRecoverySearchAccountMethod$Result;
        C37500Hrv c37500Hrv = this.A02;
        c37500Hrv.A04 = accountRecoverySearchAccountMethod$Result.A00();
        c37500Hrv.A07();
        TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0046);
        this.A03 = textViewA0G;
        ViewOnClickListenerC48818NbV.A01(textViewA0G, this, 57);
    }
}
