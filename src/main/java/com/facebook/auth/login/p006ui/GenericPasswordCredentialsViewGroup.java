package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.C0RU;
import p000X.C34820Gfu;
import p000X.C53F;
import p000X.C53G;
import p000X.C5LL;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC50578Oat;
import p000X.InterfaceC84623wX;
import p000X.MMP;
import p000X.ORM;
import p000X.OT3;
import p000X.OWE;

/* loaded from: classes9.dex */
public class GenericPasswordCredentialsViewGroup extends AuthFragmentLogoViewGroup implements OT3, CallerContextable {
    public static final CallerContext CALLER_CONTEXT = CallerContext.A06(GenericPasswordCredentialsViewGroup.class);
    public final TextView emailText;
    public final Button loginButton;
    public final boolean mInitialized;
    public MMP mPasswordCredentialsViewGroupHelper;
    public final TextView notYouLink;
    public final TextView passwordText;
    public final Button signupButton;
    public final TextView userName;
    public final ImageView userPhoto;

    public GenericPasswordCredentialsViewGroup(Context context, InterfaceC50578Oat interfaceC50578Oat) {
        new C34820Gfu(context, 2132024909);
        super(context, interfaceC50578Oat);
        throw C0RU.createAndThrow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUser() {
        Bundle bundle = ((Fragment) ((InterfaceC50578Oat) this.control)).mArguments;
        if (bundle != null) {
            bundle.remove("orca:authparam:phone");
            bundle.remove("orca:authparam:name");
            bundle.remove("orca:authparam:photourl");
        }
        this.emailText.setText("");
        this.emailText.setVisibility(0);
        this.userPhoto.setVisibility(8);
        this.userName.setVisibility(8);
        this.notYouLink.setVisibility(8);
        Button button = this.signupButton;
        if (button != null) {
            button.setVisibility(0);
        }
    }

    @Override // com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup
    public int getDefaultLayoutResource() {
        return C01932._name_removed__res_0x7f1e0587;
    }

    public boolean handleUserAuthError() {
        return false;
    }

    public void onAuthFailure(ServiceException serviceException) {
    }

    public void onAuthSuccess() {
    }

    public boolean onHandleCheckpointError(String str, String str2) {
        return false;
    }

    public void onUserAuthError(int i) {
    }

    public void onUserAuthErrorLimitHit() {
    }

    public void removeProgressIndicator() {
    }

    @Override // p000X.OT3
    public void setUser(String str, String str2, String str3, boolean z) {
        Preconditions.checkState(z);
        this.emailText.setText(str);
        this.emailText.setVisibility(8);
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str3, null);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        c53gA0E.A01(interfaceC84623wX);
        c53gA0E.A09(interfaceC84623wX, C01925.orca_phone_unknown_contact);
        AbstractC1286864n.A05(this.userPhoto, new C53F(c53gA0E), interfaceC162197iLA02, CALLER_CONTEXT);
        this.userPhoto.setVisibility(str3 != null ? 0 : 8);
        this.userName.setText(str2);
        this.userName.setVisibility(0);
        this.notYouLink.setVisibility(0);
        Button button = this.signupButton;
        if (button != null) {
            button.setVisibility(8);
        }
    }

    public GenericPasswordCredentialsViewGroup(Context context, InterfaceC50578Oat interfaceC50578Oat, ORM orm) {
        new C34820Gfu(context, 2132024909);
        super(context, interfaceC50578Oat);
        throw C0RU.createAndThrow();
    }

    public GenericPasswordCredentialsViewGroup(Context context, InterfaceC50578Oat interfaceC50578Oat, OWE owe) {
        super(context, interfaceC50578Oat);
        throw C0RU.createAndThrow();
    }

    public GenericPasswordCredentialsViewGroup(Context context, InterfaceC50578Oat interfaceC50578Oat, ORM orm, OWE owe) {
        super(context, interfaceC50578Oat);
        throw C0RU.createAndThrow();
    }
}
