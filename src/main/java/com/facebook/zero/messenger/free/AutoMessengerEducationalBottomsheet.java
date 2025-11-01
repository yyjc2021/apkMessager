package com.facebook.zero.messenger.free;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC26051CPu;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass000;
import p000X.C0DX;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C40691qE;
import p000X.ECF;

/* loaded from: classes8.dex */
public final class AutoMessengerEducationalBottomsheet extends BaseMigBottomSheetDialogFragment {
    public String A00;
    public final C273418w A01 = AbstractC22354AkF.A0V(this);
    public final C40691qE A02 = AbstractC36438HSt.A0o();

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("layout_inflater") : null;
        C24750yX.A0K(systemService, AnonymousClass000.A00(141));
        View viewInflate = ((LayoutInflater) systemService).inflate(C01932._name_removed__res_0x7f1e0095, (ViewGroup) null);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(75);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(679552144);
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A00 = bundle.getString("ARG_CARRIER_NAME");
        C0DX.A08(1472659947, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b075a);
        if (textViewA0D != null) {
            textViewA0D.setText(getString(2132018878));
            AbstractC22355AkG.A16(textViewA0D, AbstractC165627oS.A0o(this.A01));
        }
        TextView textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0755);
        if (textViewA0D2 != null) {
            textViewA0D2.setText(AbstractC22356AkH.A0q(this, this.A00, 2132018879));
            AbstractC36439HSu.A1F(textViewA0D2, this.A01.A00);
        }
        TextView textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0757);
        C40691qE c40691qE = this.A02;
        if (c40691qE.A05("semi_auto_messenger_bottomsheet_content")) {
            if (c40691qE.A05("free_messenger_paid_photo")) {
                if (textViewA0D3 != null) {
                    i = 2132032837;
                    textViewA0D3.setText(getString(i));
                    AbstractC36439HSu.A1F(textViewA0D3, this.A01.A00);
                }
            } else if (textViewA0D3 != null) {
                i = 2132032804;
                textViewA0D3.setText(getString(i));
                AbstractC36439HSu.A1F(textViewA0D3, this.A01.A00);
            }
        } else if (textViewA0D3 != null) {
            i = 2132018880;
            textViewA0D3.setText(getString(i));
            AbstractC36439HSu.A1F(textViewA0D3, this.A01.A00);
        }
        TextView textViewA0D4 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0759);
        if (textViewA0D4 != null) {
            textViewA0D4.setText(getString(2132018881));
            AbstractC36439HSu.A1F(textViewA0D4, this.A01.A00);
        }
    }
}
