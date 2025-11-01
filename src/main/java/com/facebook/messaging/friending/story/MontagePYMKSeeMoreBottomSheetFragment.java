package com.facebook.messaging.friending.story;

import android.content.Context;
import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C21D;
import p000X.C24750yX;
import p000X.C26897ClM;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4KS;
import p000X.D0X;
import p000X.DN8;
import p000X.DNL;
import p000X.EAV;

/* loaded from: classes6.dex */
public final class MontagePYMKSeeMoreBottomSheetFragment extends MigBottomSheetDialogFragment {
    public EAV A00;
    public C21D A01;
    public C26897ClM A02;
    public MigColorScheme A03;
    public final C4KS A05 = new DNL(this, 4);
    public final C273418w A04 = C273518x.A00(82512);

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A11() {
        super.A11();
        requireActivity().setTheme(C01942._name_removed__res_0x7f1f04e4);
    }

    @Override // p000X.C4C1
    public void A1E(Bundle bundle) {
        requireActivity().setTheme(C01942._name_removed__res_0x7f1f0309);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1630381690);
        super.onCreate(bundle);
        C21D c21d = (C21D) AbstractC22353AkE.A0r(this, 82500);
        this.A01 = c21d;
        if (c21d != null) {
            c21d.A08(this.A05);
            this.A03 = AbstractC22361AkM.A0V(this);
            Context contextA02 = AbstractC22354AkF.A02(this, 82508);
            C0X0 parentFragmentManager = getParentFragmentManager();
            C21D c21d2 = this.A01;
            if (c21d2 != null) {
                this.A00 = new DN8(AbstractC29061Hl.A02(this.fbUserSession, 82499), D0X.A00(contextA02, parentFragmentManager, c21d2), this, requireArguments().getString("param_origin"));
                C0DX.A08(-1536902418, iA02);
                return;
            }
        }
        C24750yX.A0O("inboxPymkRepository");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1491979303);
        super.onDestroy();
        C21D c21d = this.A01;
        if (c21d == null) {
            C24750yX.A0O("inboxPymkRepository");
            throw C0RU.createAndThrow();
        }
        c21d.A09(this.A05);
        C0DX.A08(-624856752, iA02);
    }
}
