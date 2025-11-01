package com.facebook.messaging.montage.blocking;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165627oS;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C33786Fvh;
import p000X.C93784aG;
import p000X.GUS;

/* loaded from: classes7.dex */
public final class HideMontageDialogFragment extends AbstractC48312Ay {
    public C33786Fvh A00;
    public FbUserSession A01;
    public String A02;
    public final C93784aG A03 = AbstractC22358AkJ.A0l();

    @Override // p000X.C09Z
    public void A0s(C0A7 c0a7, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C09Z
    public void A0x(C0X0 c0x0, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        if (this.A02 == null) {
            A0z();
        }
        String strA14 = AbstractC165627oS.A14(requireContext(), this.A02, 2132027305);
        String strA0t = C18N.A0t(requireContext(), 2132027304);
        String strA0t2 = C18N.A0t(requireContext(), 2132027375);
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(this, this.A03);
        c23061AwOA0V.A0P(strA14);
        c23061AwOA0V.A0J(strA0t);
        c23061AwOA0V.A0E(GUS.A00(this, 57), strA0t2);
        GUS.A02(c23061AwOA0V, this, 58, 2132023532);
        return c23061AwOA0V.A0L();
    }

    @Override // p000X.C4C1
    public void A1G(C0A7 c0a7, String str, boolean z) {
        throw AnonymousClass001.A0p();
    }

    public final void A1R(C0X0 c0x0) {
        if (c0x0.A0a("hide_montage_dialog_fragment") == null) {
            super.A0x(c0x0, "hide_montage_dialog_fragment");
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(591771226);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        this.A02 = bundle2 != null ? bundle2.getString("other_user_name_key") : null;
        C0DX.A08(2096163579, iA02);
    }
}
