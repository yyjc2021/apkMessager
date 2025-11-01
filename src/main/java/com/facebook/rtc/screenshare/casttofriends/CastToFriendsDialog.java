package com.facebook.rtc.screenshare.casttofriends;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18P;
import p000X.C22688Apo;
import p000X.C22689App;
import p000X.C23123AxZ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C50888OgQ;

/* loaded from: classes6.dex */
public final class CastToFriendsDialog extends AbstractC48312Ay {
    public LithoView A00;
    public final C0K4 A03;
    public final C273418w A02 = AbstractC22354AkF.A0W(this);
    public final FbUserSession A01 = C18P.A0L(this);

    public CastToFriendsDialog() {
        C50888OgQ c50888OgQ = new C50888OgQ(this, 7);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C50888OgQ(new C50888OgQ(this, 4), 5));
        this.A03 = AbstractC22352AkD.A0C(new C50888OgQ(c0k4A00, 6), c50888OgQ, new C22688Apo(24, null, c0k4A00), AbstractC93734aB.A1G(C23123AxZ.class));
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        A0z();
        return true;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1827434335);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0106, false);
        C0DX.A08(743079305, iA02);
        return viewA0F;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1105866274);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-791620789, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b0585);
        C22689App.A01(this, AbstractC22355AkG.A0E(this), 44);
    }
}
