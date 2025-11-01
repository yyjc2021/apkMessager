package com.facebook.messaging.msys.thread.debug;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import p000X.AbstractC165597oP;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22360AkL;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0RG;
import p000X.C18P;
import p000X.C22382Aki;
import p000X.C22398Aky;
import p000X.C22589Ao8;
import p000X.C23153Ay5;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27603CyQ;
import p000X.L9S;

/* loaded from: classes6.dex */
public final class MessageDebugMenuFragment extends AbstractC48312Ay implements C0LR {
    public Bundle A00;
    public FbUserSession A01;
    public LithoView A02;
    public String A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public MessageDebugMenuFragment() {
        C22382Aki c22382Aki = new C22382Aki(this, 42);
        C0K4 c0k4A07 = C22382Aki.A07(C0RG.A0C, new C22382Aki(this, 39), 40);
        this.A05 = AbstractC22352AkD.A0C(new C22382Aki(c0k4A07, 41), c22382Aki, C22398Aky.A04(null, c0k4A07, 19), AbstractC93734aB.A1G(C23153Ay5.class));
        this.A04 = C22382Aki.A07(C0RG.A01, this, 38);
    }

    @Override // p000X.C4C1
    public void A1D(Bundle bundle) {
        C22589Ao8.A09(this, AbstractC22355AkG.A0E(this), 21);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2021507947);
        super.onCreate(bundle);
        A0q(0, R.style.Theme.Light.NoTitleBar.Fullscreen);
        this.A01 = C18P.A0L(this);
        C0DX.A08(-624701075, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-813187405);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A02 = lithoViewA0Q;
        C0DX.A08(1101810995, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1654191233);
        super.onDestroyView();
        this.A02 = null;
        ((L9S) C273418w.A0D(((C27603CyQ) this.A04.getValue()).A04)).A0B("msg_debug_menu");
        C0DX.A08(1526374438, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("message_pk")) == null) {
            return;
        }
        this.A03 = string;
        Bundle bundle3 = this.mArguments;
        this.A00 = bundle3 != null ? bundle3.getBundle(AbstractC165597oP.A00(501)) : null;
    }
}
