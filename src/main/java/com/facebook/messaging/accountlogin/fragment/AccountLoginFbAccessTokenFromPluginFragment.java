package com.facebook.messaging.accountlogin.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueFbAccessTokenFromPlugin;
import p000X.AbstractC22360AkL;
import p000X.AbstractC42681u7;
import p000X.AbstractC44967LEr;
import p000X.AbstractC46181Lsr;
import p000X.AbstractC46704MMj;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1YE;
import p000X.C22613AoX;
import p000X.C22672ApY;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C42811uK;
import p000X.C46196Lt6;
import p000X.C46197Lt7;
import p000X.C46198Lt8;
import p000X.C46199Lt9;
import p000X.C46200LtA;
import p000X.C46201LtB;
import p000X.C46202LtC;
import p000X.C46211LtP;
import p000X.C49552NqT;
import p000X.ECH;
import p000X.EnumC46585MGs;
import p000X.InterfaceC09350Kg;
import p000X.LtL;
import p000X.NCD;
import p000X.NM3;
import p000X.NOy;

/* loaded from: classes9.dex */
public final class AccountLoginFbAccessTokenFromPluginFragment extends AbstractC46181Lsr {
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A00(147641);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.LEr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum A03(AccountLoginFbAccessTokenFromPluginFragment accountLoginFbAccessTokenFromPluginFragment, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        AccountLoginFbAccessTokenFromPluginFragment accountLoginFbAccessTokenFromPluginFragment2;
        if (C22613AoX.A03(15, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(accountLoginFbAccessTokenFromPluginFragment, interfaceC09350Kg, 15);
            }
        }
        Object objA0F = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                AccountLoginFbAccessTokenFromPluginFragment accountLoginFbAccessTokenFromPluginFragment3 = (AccountLoginFbAccessTokenFromPluginFragment) c22613AoX.A01;
                C0AX.A01(objA0F);
                String str = (String) objA0F;
                if (str != null) {
                    ((AccountLoginSegueFbAccessTokenFromPlugin) accountLoginFbAccessTokenFromPluginFragment3.A02).A01 = str;
                    C273418w.A0G(accountLoginFbAccessTokenFromPluginFragment3.A01);
                    if (accountLoginFbAccessTokenFromPluginFragment3.A00 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    NM3 nm3 = ((AbstractC44967LEr) accountLoginFbAccessTokenFromPluginFragment3).A01;
                    C24750yX.A0C(nm3);
                    C22613AoX.A01(accountLoginFbAccessTokenFromPluginFragment3, null, c22613AoX, 2);
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22613AoX);
                    Context context = accountLoginFbAccessTokenFromPluginFragment3.getContext();
                    if (context == null) {
                        c42811uKA0w.resumeWith(C46198Lt8.A00);
                    } else {
                        C46211LtP c46211LtP = new C46211LtP(c42811uKA0w, 17);
                        C49552NqT c49552NqT = new C49552NqT(c42811uKA0w, 3);
                        LtL ltL = new LtL(context, c49552NqT);
                        ltL.A00 = c49552NqT;
                        NOy nOy = new NOy(accountLoginFbAccessTokenFromPluginFragment3, nm3, ltL, c46211LtP, "auth_sso_auto_login", "auth_sso_auto_login", "accessToken", false);
                        NOy.A03(nOy);
                        nOy.A05(ECH.A04("accessToken", str), "action_auth_with_fb_sso_from_plugin", 0);
                    }
                    objA0F = c42811uKA0w.A0F();
                    accountLoginFbAccessTokenFromPluginFragment2 = accountLoginFbAccessTokenFromPluginFragment3;
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                }
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                ?? r7 = (AbstractC44967LEr) c22613AoX.A01;
                C0AX.A01(objA0F);
                accountLoginFbAccessTokenFromPluginFragment2 = r7;
            }
            AbstractC46704MMj abstractC46704MMj = (AbstractC46704MMj) objA0F;
            if (C24750yX.areEqual(abstractC46704MMj, C46202LtC.A00)) {
                throw AnonymousClass001.A0R("mDelegate");
            }
            if (!C24750yX.areEqual(abstractC46704MMj, C46197Lt7.A00) && !C24750yX.areEqual(abstractC46704MMj, C46198Lt8.A00) && !C24750yX.areEqual(abstractC46704MMj, C46199Lt9.A00) && !C24750yX.areEqual(abstractC46704MMj, C46200LtA.A00) && !C24750yX.areEqual(abstractC46704MMj, C46201LtB.A00)) {
                if (!(abstractC46704MMj instanceof C46196Lt6)) {
                    throw C18N.A16();
                }
                AccountLoginSegueFbAccessTokenFromPlugin accountLoginSegueFbAccessTokenFromPlugin = (AccountLoginSegueFbAccessTokenFromPlugin) accountLoginFbAccessTokenFromPluginFragment2.A02;
                C46196Lt6 c46196Lt6 = (C46196Lt6) abstractC46704MMj;
                LoginErrorData loginErrorData = c46196Lt6.A00;
                String str2 = c46196Lt6.A02;
                String str3 = c46196Lt6.A01;
                boolean z = c46196Lt6.A03;
                accountLoginSegueFbAccessTokenFromPlugin.A00 = loginErrorData;
                accountLoginSegueFbAccessTokenFromPlugin.A02 = str3;
                accountLoginSegueFbAccessTokenFromPlugin.A03 = str2;
                accountLoginSegueFbAccessTokenFromPlugin.A04 = z;
                return EnumC46585MGs.A0T;
            }
        } else {
            C0AX.A01(objA0F);
            C1YE c1yeA00 = NCD.A00();
            c1yeA00.A05("messaging.accountlogin.accesstoken.AccessTokenRetrieverSpec", "getFacebookSsoAccessToken");
            c1yeA00.A00();
        }
        return EnumC46585MGs.A07;
    }

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        AbstractC42681u7.A02(null, null, new C22672ApY(this, null, 4), LifecycleOwnerKt.getLifecycleScope(this), 3);
    }
}
