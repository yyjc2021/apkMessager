package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2m.attachreceipt.models.BankDetailsComponent;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hwt */
/* loaded from: classes8.dex */
public final class C37753Hwt extends C62082rd {
    public static final String __redex_internal_original_name = "AttachReceiptBankDetailsFragment";
    public FbUserSession A00;
    public C37503Hry A01;
    public BankDetailsComponent A02;
    public ImmutableList A03;
    public final C273418w A04 = C273518x.A00(132004);

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    @Override // p000X.C62082rd, p000X.AbstractC883449r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1N(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        int i;
        C24750yX.A0G(layoutInflater, 0);
        super.A1N(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            Context context = view.getContext();
            MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
            TextView textViewA0C = ECI.A0C(view, R.id._name_removed__res_0x7f0b01fa);
            TextView textViewA0C2 = ECI.A0C(view, R.id._name_removed__res_0x7f0b01f9);
            BankDetailsComponent bankDetailsComponent = this.A02;
            if (bankDetailsComponent != null) {
                textViewA0C.setText(bankDetailsComponent.A02);
                BankDetailsComponent bankDetailsComponent2 = this.A02;
                C24750yX.A0F(bankDetailsComponent2);
                textViewA0C2.setText(bankDetailsComponent2.A01);
                AbstractC22355AkG.A16(textViewA0C, migColorSchemeA0Z);
                ECG.A1B(textViewA0C2, migColorSchemeA0Z);
            }
            if (this.A03 != null) {
                RecyclerView recyclerView = (RecyclerView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b01fb);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C37503Hry c37503Hry = new C37503Hry();
                c37503Hry.A00 = fbUserSession;
                c37503Hry.A04 = AnonymousClass001.A0t();
                c37503Hry.A01 = C273518x.A00(132004);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = c37503Hry;
                recyclerView.A1G(new LinearLayoutManager(context));
                recyclerView.A19(this.A01);
                ImmutableList immutableList = this.A03;
                C24750yX.A0F(immutableList);
                int iMin = Math.min(immutableList.size(), 4);
                C37503Hry c37503Hry2 = this.A01;
                C24750yX.A0F(c37503Hry2);
                ImmutableList immutableList2 = this.A03;
                C24750yX.A0F(immutableList2);
                ImmutableList immutableListSubList = immutableList2.subList(0, iMin);
                C24750yX.A0C(immutableListSubList);
                c37503Hry2.A04 = immutableListSubList;
                c37503Hry2.A07();
            }
            MigColorScheme migColorSchemeA0Z2 = AbstractC93754aD.A0Z(context, 66203);
            TextView textViewA0C3 = ECI.A0C(view, R.id._name_removed__res_0x7f0b01f8);
            textViewA0C3.setTextColor(migColorSchemeA0Z2.AwF());
            C37503Hry c37503Hry3 = this.A01;
            if (c37503Hry3 == null || this.A03 == null) {
                i = 8;
            } else {
                int size = c37503Hry3.A04.size();
                ImmutableList immutableList3 = this.A03;
                C24750yX.A0F(immutableList3);
                int size2 = immutableList3.size();
                i = 0;
                if (size >= size2) {
                }
            }
            textViewA0C3.setVisibility(i);
            textViewA0C3.setOnClickListener(new K0A(this, textViewA0C3, 56));
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-205607997);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A02 = (BankDetailsComponent) bundle2.getParcelable("bank_details_param_key");
        }
        BankDetailsComponent bankDetailsComponent = this.A02;
        if (bankDetailsComponent != null) {
            this.A03 = bankDetailsComponent.A00;
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0078, viewGroup, false);
        C0DX.A08(-602458385, iA02);
        return viewInflate;
    }
}
