package com.facebook.zero.messenger.free;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C18O;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.DDF;

/* loaded from: classes6.dex */
public final class AutoMessengerSwitchToPaidDialog extends AbstractC48312Ay {
    public String A00;
    public final C273418w A01 = AbstractC22354AkF.A0V(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Context contextRequireContext = requireContext();
        AbstractC272018e.A05(68401);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(contextRequireContext, this.A01);
        c23061AwOA0U.A0P(C18O.A0f(contextRequireContext, this.A00, 2132018897));
        c23061AwOA0U.A05(2132018895);
        DDF.A04(c23061AwOA0U, this, 143, 2132018896);
        return c23061AwOA0U.A0L();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(351207155);
        super.onCreate(bundle);
        String strA00 = AbstractC36434HSp.A00(31);
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A00 = bundle.getString(strA00);
        C0DX.A08(-181221199, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A00;
        if (str != null) {
            bundle.putString(AbstractC36434HSp.A00(31), str);
        }
    }
}
