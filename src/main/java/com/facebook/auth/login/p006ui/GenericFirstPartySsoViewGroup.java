package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.content.res.Resources;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC44813L6s;
import p000X.C0DK;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C34820Gfu;
import p000X.C44998LIt;
import p000X.C46457M2o;
import p000X.InterfaceC50503OVu;
import p000X.InterfaceC50576Oar;

/* loaded from: classes9.dex */
public class GenericFirstPartySsoViewGroup extends AuthFragmentLogoViewGroup implements InterfaceC50503OVu {
    public final C0M4 fbAppType;
    public final Button loginButton;
    public final TextView loginText;

    public GenericFirstPartySsoViewGroup(Context context, InterfaceC50576Oar interfaceC50576Oar) {
        super(context, interfaceC50576Oar);
        throw C0RU.createAndThrow();
    }

    public static /* synthetic */ void access$100(GenericFirstPartySsoViewGroup genericFirstPartySsoViewGroup) {
        genericFirstPartySsoViewGroup.onNotYouClicked();
        throw C0RU.createAndThrow();
    }

    public void onLoginClicked() {
        this.fbAppType.get();
        FirstPartySsoFragment.A02((FirstPartySsoFragment) ((InterfaceC50576Oar) this.control), new C34820Gfu(getContext(), 2132024909));
    }

    private void onNotYouClicked() {
        ((AuthFragmentBase) ((InterfaceC50576Oar) this.control)).A1b();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup
    public int getDefaultLayoutResource() {
        return C01932._name_removed__res_0x7f1e058c;
    }

    public void handleLoginClick() {
    }

    public void onSsoFailure(ServiceException serviceException) {
    }

    public void onSsoSuccess() {
    }

    @Override // p000X.InterfaceC50503OVu
    public void setSsoSessionInfo(FirstPartySsoSessionInfo firstPartySsoSessionInfo) {
        String strReplace = firstPartySsoSessionInfo.A06.replace(' ', '\u00a0');
        Resources resources = getResources();
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(resources.getString(2132033408));
        c0dk.A06(null, "[[name]]", strReplace, 33);
        AbstractC44813L6s.A0t(this.loginButton, c0dk);
        C44998LIt c44998LIt = new C44998LIt();
        c44998LIt.A00 = new C46457M2o(this, 0);
        C0DK c0dk2 = new C0DK(resources);
        c0dk2.A05(c44998LIt, 33);
        c0dk2.A03(resources.getString(2132033409));
        c0dk2.A01();
        AbstractC44813L6s.A0t(this.loginText, c0dk2);
        this.loginText.setSaveEnabled(false);
    }
}
