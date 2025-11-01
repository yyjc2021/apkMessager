package com.facebook.auth.login.p006ui;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC272018e;
import p000X.AnonymousClass066;
import p000X.C49666Nta;
import p000X.ECJ;
import p000X.JZC;
import p000X.NEZ;

/* loaded from: classes9.dex */
public final class OxygenTosAcceptanceFragment extends AuthFragmentBase {
    public FbUserSession A00;
    public JZC A01;

    @Override // com.facebook.auth.login.p006ui.AuthFragmentBase, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        JZC jzc = (JZC) AbstractC272018e.A05(115401);
        this.A01 = jzc;
        AnonymousClass066.A00(jzc);
        if (jzc.A00(getChildFragmentManager(), new C49666Nta(this)) == null) {
            A1Y(new NEZ(FirstPartySsoFragment.class).A00);
        }
    }
}
