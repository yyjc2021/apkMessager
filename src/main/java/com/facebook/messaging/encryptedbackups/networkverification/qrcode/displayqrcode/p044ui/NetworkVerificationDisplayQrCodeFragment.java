package com.facebook.messaging.encryptedbackups.networkverification.qrcode.displayqrcode.p044ui;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C1BC;
import p000X.C24750yX;
import p000X.C26166CVo;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27981DHd;
import p000X.C28070DKp;
import p000X.C29966E3h;
import p000X.C37035HhU;
import p000X.C5LH;
import p000X.C93834aM;
import p000X.DGL;
import p000X.EnumC118325hV;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NetworkVerificationDisplayQrCodeFragment extends BaseFragment {
    public C93834aM A00;
    public C37035HhU A01;
    public C26166CVo A02;
    public final C273418w A03 = C273518x.A00(16458);

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        Context contextA02 = AbstractC22354AkF.A02(this, 147763);
        FbUserSession fbUserSessionA1b = A1b();
        MigColorScheme migColorSchemeA1f = A1f();
        C26166CVo c26166CVo = new C26166CVo();
        c26166CVo.A00 = contextA02;
        c26166CVo.A03 = fbUserSessionA1b;
        c26166CVo.A08 = migColorSchemeA1f;
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c26166CVo.A02 = mutableLiveDataA0A;
        c26166CVo.A01 = mutableLiveDataA0A;
        c26166CVo.A06 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1b, 82245);
        c26166CVo.A07 = AbstractC22354AkF.A0M();
        c26166CVo.A04 = AbstractC22354AkF.A0F();
        c26166CVo.A05 = C273318u.A01(contextA02, 66826);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c26166CVo;
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("friend_user_id") : null;
        Bundle bundle3 = this.mArguments;
        String string2 = bundle3 != null ? bundle3.getString("friend_recovery_code") : null;
        if (string != null && string2 != null) {
            C26166CVo c26166CVo2 = this.A02;
            if (c26166CVo2 == null) {
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            }
            ((C5LH) C273418w.A0D(c26166CVo2.A06)).A02(EnumC118325hV.A02, AbstractC22361AkM.A0s(c26166CVo2.A07), string).A04(new C27981DHd(c26166CVo2, string2, string));
        }
        this.A00 = AbstractC22361AkM.A0X(this);
    }

    @Override // com.facebook.base.fragment.AbstractNavigableFragment
    public void A1X() {
        C37035HhU c37035HhU = this.A01;
        if (c37035HhU != null) {
            requireContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c37035HhU);
        }
    }

    @Override // com.facebook.base.fragment.AbstractNavigableFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-542239807);
        super.onDestroyView();
        C26166CVo c26166CVo = this.A02;
        if (c26166CVo == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        C18960nH.A0E("NetworkVerificationDisplayQrCodeViewData", "CleanupPakeSession");
        ((C5LH) C273418w.A0D(c26166CVo.A06)).A00(EnumC118325hV.A02, C0RG.A00, AbstractC22361AkM.A0s(c26166CVo.A07));
        C0DX.A08(-1263049942, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1752111972);
        super.onPause();
        C37035HhU c37035HhU = this.A01;
        if (c37035HhU != null) {
            try {
                AbstractC22364AkP.A0m(c37035HhU, this);
            } catch (Throwable th) {
                C18960nH.A0Q("NetworkVerificationDisplayQrCodeFragment", th, "Failed to unregister screenshot content observer");
            }
        }
        C0DX.A08(827821642, iA02);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C26166CVo c26166CVo = this.A02;
        if (c26166CVo == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, c26166CVo.A01, C29966E3h.A00(this, 20), 60);
        HandlerThread handlerThreadA01 = ((C1BC) C273418w.A0D(this.A03)).A01("content_observer");
        C24750yX.A0C(handlerThreadA01);
        this.A01 = new C37035HhU(requireContext(), AnonymousClass001.A0A(handlerThreadA01), new C28070DKp(view, this));
    }
}
