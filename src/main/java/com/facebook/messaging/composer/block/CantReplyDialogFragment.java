package com.facebook.messaging.composer.block;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C273418w;
import p000X.C34356GJr;
import p000X.GUR;
import p000X.GUS;

/* loaded from: classes7.dex */
public final class CantReplyDialogFragment extends AbstractC48312Ay {
    public C34356GJr A00;
    public C0M4 A01;
    public final C273418w A02 = AbstractC22354AkF.A0V(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C0M4 c0m4 = this.A01;
        if (c0m4 == null || c0m4.get() == null) {
            return super.A0y(bundle);
        }
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(requireContext(), this.A02);
        c23061AwOA0U.A05(2132029659);
        c23061AwOA0U.A0C(new GUR(fbUserSessionA0L, this, 3), 2132029661);
        c23061AwOA0U.A09(GUS.A00(this, 17));
        return c23061AwOA0U.A0L();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(131656624);
        super.onCreate(bundle);
        this.A00 = (C34356GJr) AbstractC272018e.A05(100598);
        this.A01 = AbstractC22354AkF.A0O();
        C0DX.A08(-383303236, iA02);
    }
}
