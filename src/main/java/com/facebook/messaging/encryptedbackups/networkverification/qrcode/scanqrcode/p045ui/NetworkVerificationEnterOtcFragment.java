package com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.p045ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.confirmation.NetworkVerificationRestoreSuccessConfirmationFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC29061Hl;
import p000X.BSk;
import p000X.C0A7;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24208Bc5;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27991DHn;
import p000X.C29966E3h;
import p000X.C5LH;
import p000X.C93834aM;
import p000X.CHO;
import p000X.CV1;
import p000X.DGL;
import p000X.EnumC118325hV;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NetworkVerificationEnterOtcFragment extends BaseFragment {
    public CV1 A00;
    public C93834aM A01;

    public static final void A07(BSk bSk, NetworkVerificationEnterOtcFragment networkVerificationEnterOtcFragment) {
        View view;
        if (bSk.A02) {
            C0A7 c0a7A0H = AbstractC22353AkE.A0H(networkVerificationEnterOtcFragment);
            c0a7A0H.A0P(new NetworkVerificationRestoreSuccessConfirmationFragment(), R.id._name_removed__res_0x7f0b07af);
            c0a7A0H.A06();
            return;
        }
        if (bSk.A01 && (view = networkVerificationEnterOtcFragment.mView) != null) {
            C93834aM c93834aM = networkVerificationEnterOtcFragment.A01;
            if (c93834aM == null) {
                C24750yX.A0O("snackbar");
                throw C0RU.createAndThrow();
            }
            c93834aM.A01(null, view, networkVerificationEnterOtcFragment.A1f(), new CHO(networkVerificationEnterOtcFragment, 1), C18N.A0t(networkVerificationEnterOtcFragment.requireContext(), 2132029053), null, -1);
        }
        LithoView lithoViewA1c = networkVerificationEnterOtcFragment.A1c();
        FbUserSession fbUserSessionA1b = networkVerificationEnterOtcFragment.A1b();
        MigColorScheme migColorSchemeA1f = networkVerificationEnterOtcFragment.A1f();
        C24208Bc5 c24208Bc5 = new C24208Bc5();
        c24208Bc5.A00 = fbUserSessionA1b;
        c24208Bc5.A02 = migColorSchemeA1f;
        c24208Bc5.A01 = bSk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA1c.A11(c24208Bc5);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        super.A1S(bundle);
        Context contextA02 = AbstractC22354AkF.A02(this, 147764);
        FbUserSession fbUserSessionA1b = A1b();
        CV1 cv1 = new CV1();
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        cv1.A01 = mutableLiveDataA0A;
        cv1.A04 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82245);
        cv1.A05 = AbstractC22354AkF.A0M();
        cv1.A02 = AbstractC22363AkO.A0G(fbUserSessionA1b);
        cv1.A03 = AbstractC22354AkF.A0F();
        cv1.A00 = mutableLiveDataA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cv1;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (string = bundle2.getString("one_time_code")) != null) {
            CV1 cv12 = this.A00;
            if (cv12 == null) {
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            }
            C27991DHn.A00(((C5LH) C273418w.A0D(cv12.A04)).A01(EnumC118325hV.A02, string, AbstractC22361AkM.A0s(cv12.A05)), cv12, 7);
        }
        this.A01 = AbstractC22361AkM.A0X(this);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A07(new BSk(null, 7, 4, false, false, false), this);
        CV1 cv1 = this.A00;
        if (cv1 == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, cv1.A00, C29966E3h.A00(this, 21), 61);
    }
}
