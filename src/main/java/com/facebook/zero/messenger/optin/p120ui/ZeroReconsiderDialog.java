package com.facebook.zero.messenger.optin.p120ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C18O;
import p000X.C1g4;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C40691qE;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.InterfaceC90234Iy;

/* loaded from: classes8.dex */
public final class ZeroReconsiderDialog extends AbstractC48312Ay {
    public int A00;
    public FbUserSession A01;
    public String A02;
    public String A03;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C40691qE A06 = AbstractC36438HSt.A0o();
    public final C273418w A05 = AbstractC165607oQ.A0L();

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Context contextRequireContext = requireContext();
        AbstractC272018e.A05(68401);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
        C24750yX.A0I(contextRequireContext, migColorSchemeA0o);
        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA0o);
        c23061AwO.A0M(2132031480);
        c23061AwO.A0J(C18O.A0f(contextRequireContext, this.A03, 2132031477));
        c23061AwO.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(this, 42), 2132031479);
        c23061AwO.A0B(null, 2132031478);
        return c23061AwO.A0L();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1422289621);
        super.onCreate(bundle);
        this.A01 = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        this.A03 = bundle != null ? bundle.getString("ARG_CARRIER_NAME") : requireArguments().getString("ARG_CARRIER_NAME");
        this.A02 = bundle != null ? bundle.getString("ARG_FEATURE") : requireArguments().getString("ARG_FEATURE");
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A00 = bundle.getInt("QPL_INSTANCE");
        C0DX.A08(606433907, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A03;
        if (str != null) {
            bundle.putString("ARG_CARRIER_NAME", str);
        }
        String str2 = this.A02;
        if (str2 != null) {
            bundle.putString("ARG_FEATURE", str2);
        }
        bundle.putInt("QPL_INSTANCE", this.A00);
    }
}
