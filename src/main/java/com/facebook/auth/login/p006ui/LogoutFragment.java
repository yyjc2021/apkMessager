package com.facebook.auth.login.p006ui;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22351AkC;
import p000X.AbstractC44811L6q;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18O;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C46960MYe;
import p000X.ECF;
import p000X.ECJ;
import p000X.InterfaceC83863v3;
import p000X.LL8;
import p000X.N1H;

/* loaded from: classes9.dex */
public final class LogoutFragment extends AuthFragmentBase implements InterfaceC83863v3 {
    public C46960MYe A01;
    public FbUserSession A02;
    public C0M4 A03;
    public LL8 A04;
    public final C0M4 A05 = C271818c.A00(65687);
    public long A00 = 0;

    @Override // com.facebook.auth.login.p006ui.AuthFragmentBase, p000X.C62082rd
    public void A1S(Bundle bundle) {
        Bundle bundle2;
        super.A1S(bundle);
        this.A02 = ECJ.A09(this);
        this.A01 = (C46960MYe) C272118f.A01(101240);
        this.A03 = new C27801Bb(this, 49494);
        this.A00 = 0L;
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("logout_extras")) != null) {
            this.A00 = bundle2.getLong(AbstractC22351AkC.A00(198), 0L);
        }
        if (this.A00 == 0) {
            C0M4 c0m4 = this.A05;
            this.A00 = ECF.A0y(c0m4).generateNewFlowId(9699359);
            C18O.A1I(ECF.A0y(c0m4), "logout_initiated_unexpected_trigger", this.A00, false);
        }
        LL8 ll8A08 = AbstractC44811L6q.A08(this, "authLogout");
        this.A04 = ll8A08;
        N1H.A00(ll8A08, this, 0);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "logout";
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        C0DX.A02(-816361286);
        super.onActivityCreated(bundle);
        A1b();
        throw C0RU.createAndThrow();
    }
}
