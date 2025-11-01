package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C22L;
import p000X.C24750yX;
import p000X.C26150CUf;
import p000X.C272118f;
import p000X.C29671DwQ;
import p000X.C29966E3h;
import p000X.C34;
import p000X.DGL;
import p000X.GTB;
import p000X.NL1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbSetupOptOutFragment extends BaseFragment {
    public GTB A00;
    public C26150CUf A01;
    public NL1 A02;
    public C22L A03;
    public final C0K4 A04 = AnonymousClass016.A00(C0RG.A0C, C29671DwQ.A00(this, 40));

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 82375);
        Context contextRequireContext = requireContext();
        C26150CUf c26150CUf = new C26150CUf();
        c26150CUf.A02 = AbstractC22354AkF.A0F();
        c26150CUf.A01 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 66213);
        c26150CUf.A03 = AbstractC29061Hl.A00(contextRequireContext, fbUserSessionA02, 163940);
        c26150CUf.A00 = AbstractC22352AkD.A0D(C34.A00);
        c26150CUf.A04 = AbstractC22354AkF.A0K();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c26150CUf;
        this.A03 = (C22L) C272118f.A01(67421);
        this.A02 = AbstractC22359AkK.A0b();
        this.A00 = AbstractC22359AkK.A0W();
        A1d().A09("SETUP_LOCAL_STORAGE_SCREEN_IMPRESSION");
        A1d().A0A("EbSetupOptOutFragment");
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C26150CUf c26150CUf = this.A01;
        if (c26150CUf == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(getViewLifecycleOwner(), c26150CUf.A00, C29966E3h.A00(this, 37), 67);
    }
}
