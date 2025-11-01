package com.facebook.messaging.accountswitch.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.credentials.CloudBasedLoginCredentials;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.TwoFactorCredentials;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.CharMatcher;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONException;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC37941kT;
import p000X.AbstractC38141kx;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC48312Ay;
import p000X.AbstractC55342df;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C125865w9;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2OL;
import p000X.C30721Ph;
import p000X.C34368GKe;
import p000X.C34425GQr;
import p000X.C34472Ga0;
import p000X.C37931kS;
import p000X.C37981kX;
import p000X.C39511nr;
import p000X.C47P;
import p000X.C48300Mys;
import p000X.C48362N0c;
import p000X.C48452N5s;
import p000X.C48778Naq;
import p000X.C48849Nc3;
import p000X.C49554NqV;
import p000X.C49568Nqj;
import p000X.C50228OHo;
import p000X.C5ET;
import p000X.DialogC44986LGm;
import p000X.ECE;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC37701k2;
import p000X.EnumC46611MHt;
import p000X.GD1;
import p000X.GRP;
import p000X.HTL;
import p000X.InterfaceC36412HRm;
import p000X.InterfaceC83863v3;
import p000X.L6v;
import p000X.LL8;
import p000X.MGw;
import p000X.N1H;
import p000X.N2V;
import p000X.NFx;
import p000X.NHP;
import p000X.NNZ;
import p000X.NPK;
import p000X.Nc2;
import p000X.O8A;
import p000X.OZR;
import p000X.ViewOnClickListenerC34510Gai;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class BaseLoadingActionDialogFragment extends AbstractC48312Ay implements InterfaceC83863v3 {
    public Activity A00;
    public View A01;
    public View A02;
    public Button A03;
    public TextView A04;
    public FbUserSession A05;
    public LL8 A06;
    public C34368GKe A07;
    public C34425GQr A08;
    public String A0A;
    public InputMethodManager A0B;
    public Button A0C;
    public final C273418w A0I = C273518x.A00(98432);
    public final C273418w A0E = C18N.A0L();
    public final C273418w A0J = AbstractC22354AkF.A09();
    public final C273418w A0D = C273318u.A00(132363);
    public final C273418w A0K = C273518x.A00(101384);
    public final C273418w A0G = C273318u.A02(this, 16682);
    public final C273418w A0H = C273318u.A00(101383);
    public final C273418w A0L = C273318u.A00(66038);
    public final C273418w A0F = C273318u.A00(101379);
    public MigColorScheme A09 = LightColorScheme.A00();

    public static final NPK A09(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        return AbstractC44812L6r.A0b(baseLoadingActionDialogFragment.A0D);
    }

    public static final C2OL A0A(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        return (C2OL) C273418w.A0D(baseLoadingActionDialogFragment.A0K);
    }

    public static final void A0B(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        C273418w.A0G(baseLoadingActionDialogFragment.A0L);
    }

    public static final void A0C(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment) {
        View view = baseLoadingActionDialogFragment.mView;
        if (view == null || view.getWindowToken() == null) {
            return;
        }
        InputMethodManager inputMethodManager = baseLoadingActionDialogFragment.A0B;
        if (inputMethodManager == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        View view2 = baseLoadingActionDialogFragment.mView;
        if (view2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC22359AkK.A1A(view2, inputMethodManager);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC44986LGm dialogC44986LGm = new DialogC44986LGm(requireContext(), this, A0w());
        C5ET.A00(dialogC44986LGm);
        if (this.A06 == null) {
            LL8 ll8A08 = AbstractC44811L6q.A08(this, "loading_operation");
            this.A06 = ll8A08;
            N1H.A00(ll8A08, this, 5);
        }
        A1X(dialogC44986LGm);
        return dialogC44986LGm;
    }

    @Override // p000X.C4C1
    public void A1E(Bundle bundle) {
        this.A05 = C18P.A0L(this);
    }

    public int A1R() {
        return ((this instanceof SsoDialogFragment) || (this instanceof DblDialogFragment)) ? C01932._name_removed__res_0x7f1e0787 : this instanceof SwitchSavedAccountDialogFragment ? C01932._name_removed__res_0x7f1e0786 : this instanceof OneClickAddAccountDialogFragment ? C01932._name_removed__res_0x7f1e0789 : this instanceof LoginApprovalDialogFragment ? C01932._name_removed__res_0x7f1e0785 : ((this instanceof IGSSODialogFragment) || (this instanceof CblDialogFragment)) ? C01932._name_removed__res_0x7f1e0787 : C01932._name_removed__res_0x7f1e0782;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0444 A[PHI: r4
      0x0444: PHI (r4v1 java.lang.String) = 
      (r4v0 java.lang.String)
      (r4v0 java.lang.String)
      (r4v0 java.lang.String)
      (r4v4 java.lang.String)
      (r4v4 java.lang.String)
      (r4v4 java.lang.String)
      (r4v4 java.lang.String)
     binds: [B:400:0x041d, B:402:0x0426, B:404:0x042e, B:427:0x049e, B:430:0x04a7, B:432:0x04b4, B:411:0x0442] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x04db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S() throws Resources.NotFoundException {
        String str;
        BetterTextView betterTextView;
        boolean z;
        String str2;
        Bundle bundleA0G;
        String str3;
        ArrayList arrayList;
        CblDialogFragment cblDialogFragment;
        String str4;
        String str5;
        if (this instanceof SsoDialogFragment) {
            SsoDialogFragment ssoDialogFragment = (SsoDialogFragment) this;
            if (!ssoDialogFragment.A03 || !ssoDialogFragment.A04) {
                C48362N0c c48362N0c = (C48362N0c) C273418w.A0D(ssoDialogFragment.A0F);
                String str6 = ssoDialogFragment.A01;
                if (str6 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c48362N0c.A00(str6)) {
                    SsoDialogFragment.A06(ssoDialogFragment);
                    AbstractC44812L6r.A0b(ssoDialogFragment.A0D).A09(EnumC46611MHt.A0W);
                } else {
                    L6v.A05(AbstractC93744aC.A05(ssoDialogFragment), ssoDialogFragment, ssoDialogFragment.A02);
                    AbstractC44812L6r.A0b(ssoDialogFragment.A0D).A0H(EnumC46611MHt.A3U, ssoDialogFragment.A01);
                }
            }
            if (!ssoDialogFragment.A06.A00.Ac4(18311940959132718L) || (str5 = ssoDialogFragment.A00) == null) {
                return;
            }
            ssoDialogFragment.A05.A2O(str5);
            return;
        }
        if (this instanceof DblDialogFragment) {
            DblDialogFragment dblDialogFragment = (DblDialogFragment) this;
            if (!dblDialogFragment.A03) {
                C48362N0c c48362N0c2 = (C48362N0c) C273418w.A0D(dblDialogFragment.A0F);
                DblLiteCredentials dblLiteCredentials = dblDialogFragment.A01;
                if (dblLiteCredentials == null || (str4 = dblLiteCredentials.userId) == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c48362N0c2.A00(str4)) {
                    DblDialogFragment.A06(dblDialogFragment);
                }
            }
            L6v.A05(AbstractC93744aC.A05(dblDialogFragment), dblDialogFragment, dblDialogFragment.A02);
            AbstractC44812L6r.A0b(dblDialogFragment.A0D).A0H(EnumC46611MHt.A3P, dblDialogFragment.A02);
            z = dblDialogFragment.A03;
            cblDialogFragment = dblDialogFragment;
        } else {
            if (this instanceof SwitchSavedAccountDialogFragment) {
                SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = (SwitchSavedAccountDialogFragment) this;
                switchSavedAccountDialogFragment.A1a(AbstractC22361AkM.A0V(switchSavedAccountDialogFragment));
                MessengerAccountInfo messengerAccountInfo = switchSavedAccountDialogFragment.A03;
                if (messengerAccountInfo == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0q = AbstractC22356AkH.A0q(switchSavedAccountDialogFragment, messengerAccountInfo.A05, 2132029822);
                C24750yX.A0C(strA0q);
                switchSavedAccountDialogFragment.A1b(strA0q);
                TextView textViewA0G = AbstractC44812L6r.A0G(switchSavedAccountDialogFragment, R.id._name_removed__res_0x7f0b06a2);
                textViewA0G.setText(switchSavedAccountDialogFragment.getString(2132029815));
                AbstractC22355AkG.A16(textViewA0G, ((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A09);
                switchSavedAccountDialogFragment.A1c(switchSavedAccountDialogFragment.getString(2132021598));
                switchSavedAccountDialogFragment.A1d(switchSavedAccountDialogFragment.getString(2132021593));
                NPK npkA0b = AbstractC44812L6r.A0b(switchSavedAccountDialogFragment.A0D);
                EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3e;
                MessengerAccountInfo messengerAccountInfo2 = switchSavedAccountDialogFragment.A03;
                if (messengerAccountInfo2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                npkA0b.A0H(enumC46611MHt, messengerAccountInfo2.A0A);
                switchSavedAccountDialogFragment.A01 = (EditText) AbstractC22352AkD.A07(switchSavedAccountDialogFragment, R.id._name_removed__res_0x7f0b10b7);
                CheckBox checkBox = (CheckBox) AbstractC22352AkD.A07(switchSavedAccountDialogFragment, R.id._name_removed__res_0x7f0b12f6);
                switchSavedAccountDialogFragment.A00 = checkBox;
                if (checkBox == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                checkBox.setVisibility(0);
                CheckBox checkBox2 = switchSavedAccountDialogFragment.A00;
                if (checkBox2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                checkBox2.setChecked(!switchSavedAccountDialogFragment.A04);
                CheckBox checkBox3 = switchSavedAccountDialogFragment.A00;
                if (checkBox3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ECG.A1B(checkBox3, ((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A09);
                CheckBox checkBox4 = switchSavedAccountDialogFragment.A00;
                if (checkBox4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                checkBox4.setChecked(true);
                EditText editText = switchSavedAccountDialogFragment.A01;
                if (editText == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC22355AkG.A16(editText, ((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A09);
                EditText editText2 = switchSavedAccountDialogFragment.A01;
                if (editText2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                editText2.setHintTextColor(((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A09.B5o());
                EditText editText3 = switchSavedAccountDialogFragment.A01;
                if (editText3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                editText3.setOnEditorActionListener(new Nc2(switchSavedAccountDialogFragment, 1));
                C34472Ga0 c34472Ga0 = new C34472Ga0(switchSavedAccountDialogFragment, 1);
                EditText editText4 = switchSavedAccountDialogFragment.A01;
                if (editText4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                editText4.addTextChangedListener(c34472Ga0);
                SwitchSavedAccountDialogFragment.A06(switchSavedAccountDialogFragment);
                TextView textViewA0G2 = AbstractC44812L6r.A0G(switchSavedAccountDialogFragment, R.id._name_removed__res_0x7f0b08e4);
                textViewA0G2.setVisibility(0);
                textViewA0G2.setTextColor(((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A09.AwF());
                ViewOnClickListenerC34510Gai.A01(textViewA0G2, switchSavedAccountDialogFragment, 6);
                return;
            }
            if (this instanceof OneClickAddAccountDialogFragment) {
                OneClickAddAccountDialogFragment oneClickAddAccountDialogFragment = (OneClickAddAccountDialogFragment) this;
                if (oneClickAddAccountDialogFragment.A1f() || oneClickAddAccountDialogFragment.A00 == null) {
                    return;
                }
                NPK npkA0b2 = AbstractC44812L6r.A0b(oneClickAddAccountDialogFragment.A0D);
                EnumC46611MHt enumC46611MHt2 = EnumC46611MHt.A3p;
                String str7 = oneClickAddAccountDialogFragment.A01;
                AuthIdentifyUserResult authIdentifyUserResult = oneClickAddAccountDialogFragment.A00;
                if (authIdentifyUserResult == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                npkA0b2.A0L(enumC46611MHt2, str7, authIdentifyUserResult.A03);
                A0B(oneClickAddAccountDialogFragment);
                TraceLogger.broadcastEvent(10000008, 0, null);
                AuthIdentifyUserResult authIdentifyUserResult2 = oneClickAddAccountDialogFragment.A00;
                if (authIdentifyUserResult2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (authIdentifyUserResult2.A05) {
                    bundleA0G = AbstractC44814L6t.A07(new PasswordCredentials(oneClickAddAccountDialogFragment.A03, oneClickAddAccountDialogFragment.A02, C0RG.A01, "switcher_add_account_smartlock"));
                    oneClickAddAccountDialogFragment.A1Y(bundleA0G);
                    A0A(oneClickAddAccountDialogFragment).A02("OneClickAddAccountDialogFragment");
                    str3 = "auth_switch_accounts";
                } else {
                    if (!authIdentifyUserResult2.A04) {
                        return;
                    }
                    String str8 = authIdentifyUserResult2.A01;
                    bundleA0G = C18N.A0G();
                    if (str8 != null && (arrayList = oneClickAddAccountDialogFragment.A04) != null && oneClickAddAccountDialogFragment.A05 != null) {
                        int iIndexOf = arrayList.indexOf(str8);
                        ArrayList arrayList2 = oneClickAddAccountDialogFragment.A05;
                        if (arrayList2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Object obj = arrayList2.get(iIndexOf);
                        C24750yX.A0C(obj);
                        String str9 = (String) obj;
                        Integer num = C0RG.A00;
                        OpenIDCredential openIDCredential = new OpenIDCredential();
                        openIDCredential.A01 = str8;
                        openIDCredential.A00 = num;
                        openIDCredential.A02 = str9;
                        MGw mGw = MGw.A01;
                        OpenIDLoginCredentials openIDLoginCredentials = new OpenIDLoginCredentials();
                        openIDLoginCredentials.A02 = str8;
                        openIDLoginCredentials.A01 = openIDCredential;
                        openIDLoginCredentials.A00 = mGw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bundleA0G.putParcelable("openIDCredentials", openIDLoginCredentials);
                        bundleA0G.putStringArrayList("openid_tokens", AnonymousClass001.A0v(C24750yX.A07(str9)));
                        bundleA0G.putString("open_id_flow", NHP.A02(C0RG.A0j));
                    }
                    A0A(oneClickAddAccountDialogFragment).A02("OneClickAddAccountDialogFragment");
                    str3 = "open_id_auth_switch_accounts";
                }
                oneClickAddAccountDialogFragment.A1e(str3, bundleA0G);
                return;
            }
            if (this instanceof LoginApprovalDialogFragment) {
                LoginApprovalDialogFragment loginApprovalDialogFragment = (LoginApprovalDialogFragment) this;
                Resources resourcesA05 = AbstractC93744aC.A05(loginApprovalDialogFragment);
                TextView textViewA0G3 = AbstractC44812L6r.A0G(loginApprovalDialogFragment, R.id._name_removed__res_0x7f0b06a2);
                AbstractC22355AkG.A16(textViewA0G3, loginApprovalDialogFragment.A09);
                textViewA0G3.setText(2132029788);
                TextView textView = loginApprovalDialogFragment.A04;
                if (textView == null) {
                    throw AnonymousClass001.A0O();
                }
                textView.setText(2132029790);
                loginApprovalDialogFragment.A1c(resourcesA05.getString(2132021598));
                loginApprovalDialogFragment.A1d(resourcesA05.getString(2132021593));
                EditText editText5 = (EditText) AbstractC22352AkD.A07(loginApprovalDialogFragment, R.id._name_removed__res_0x7f0b048f);
                loginApprovalDialogFragment.A00 = editText5;
                if (editText5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC22355AkG.A16(editText5, loginApprovalDialogFragment.A09);
                EditText editText6 = loginApprovalDialogFragment.A00;
                if (editText6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                editText6.setHintTextColor(loginApprovalDialogFragment.A09.B5o());
                EditText editText7 = loginApprovalDialogFragment.A00;
                if (editText7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                editText7.setOnEditorActionListener(new Nc2(loginApprovalDialogFragment, 0));
                C34472Ga0 c34472Ga02 = new C34472Ga0(loginApprovalDialogFragment, 0);
                EditText editText8 = loginApprovalDialogFragment.A00;
                if (editText8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                editText8.addTextChangedListener(c34472Ga02);
                LoginApprovalDialogFragment.A06(loginApprovalDialogFragment);
                return;
            }
            if (this instanceof IGSSODialogFragment) {
                IGSSODialogFragment iGSSODialogFragment = (IGSSODialogFragment) this;
                C48362N0c c48362N0c3 = (C48362N0c) C273418w.A0D(iGSSODialogFragment.A0F);
                LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = iGSSODialogFragment.A00;
                if (linkedFbUserFromIgSessionInfo == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str10 = linkedFbUserFromIgSessionInfo.A02;
                C24750yX.A0C(str10);
                if (c48362N0c3.A00(str10)) {
                    IGSSODialogFragment.A06(iGSSODialogFragment);
                }
                Resources resourcesA052 = AbstractC93744aC.A05(iGSSODialogFragment);
                LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo2 = iGSSODialogFragment.A00;
                if (linkedFbUserFromIgSessionInfo2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                L6v.A05(resourcesA052, iGSSODialogFragment, linkedFbUserFromIgSessionInfo2.A03);
                return;
            }
            if (!(this instanceof CblDialogFragment)) {
                AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) this;
                addAccountDialogFragment.A08 = C50228OHo.A00;
                addAccountDialogFragment.A1a(AbstractC22361AkM.A0V(addAccountDialogFragment));
                TextView textView2 = ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A04;
                if (textView2 == null) {
                    throw AnonymousClass001.A0O();
                }
                textView2.setText(2132029798);
                addAccountDialogFragment.A1c(addAccountDialogFragment.getString(2132029796));
                addAccountDialogFragment.A1d(addAccountDialogFragment.getString(2132021593));
                TextView textViewA0G4 = AbstractC44812L6r.A0G(addAccountDialogFragment, R.id._name_removed__res_0x7f0b06a2);
                addAccountDialogFragment.A04 = textViewA0G4;
                if (textViewA0G4 != null) {
                    textViewA0G4.setText(addAccountDialogFragment.getString(2132029797));
                    TextView textView3 = addAccountDialogFragment.A04;
                    if (textView3 != null) {
                        AbstractC22355AkG.A16(textView3, ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09);
                        addAccountDialogFragment.A03 = (EditText) AbstractC22352AkD.A07(addAccountDialogFragment, R.id._name_removed__res_0x7f0b1813);
                        addAccountDialogFragment.A02 = (EditText) AbstractC22352AkD.A07(addAccountDialogFragment, R.id._name_removed__res_0x7f0b10b7);
                        addAccountDialogFragment.A01 = (CheckBox) AbstractC22352AkD.A07(addAccountDialogFragment, R.id._name_removed__res_0x7f0b12f6);
                        addAccountDialogFragment.A07 = (BetterTextView) AbstractC22352AkD.A07(addAccountDialogFragment, R.id._name_removed__res_0x7f0b08e4);
                        CheckBox checkBox5 = addAccountDialogFragment.A01;
                        String str11 = "requirePasswordCheckbox";
                        if (checkBox5 != null) {
                            ECG.A1B(checkBox5, ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09);
                            CheckBox checkBox6 = addAccountDialogFragment.A01;
                            if (checkBox6 != null) {
                                int i = 0;
                                checkBox6.setVisibility(0);
                                CheckBox checkBox7 = addAccountDialogFragment.A01;
                                if (checkBox7 != null) {
                                    checkBox7.setChecked(true);
                                    EditText editText9 = addAccountDialogFragment.A02;
                                    if (editText9 == null) {
                                        str = "passwordInput";
                                    } else {
                                        editText9.setOnEditorActionListener(new C48849Nc3(addAccountDialogFragment, 2));
                                        C48778Naq c48778Naq = new C48778Naq(addAccountDialogFragment, 2);
                                        EditText editText10 = addAccountDialogFragment.A03;
                                        str = "usernameInput";
                                        if (editText10 != null) {
                                            AbstractC22355AkG.A16(editText10, ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09);
                                            EditText editText11 = addAccountDialogFragment.A03;
                                            if (editText11 != null) {
                                                editText11.setHintTextColor(((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09.B5o());
                                                EditText editText12 = addAccountDialogFragment.A03;
                                                if (editText12 != null) {
                                                    editText12.addTextChangedListener(c48778Naq);
                                                    EditText editText13 = addAccountDialogFragment.A03;
                                                    if (editText13 != null) {
                                                        AbstractC22355AkG.A16(editText13, ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09);
                                                        EditText editText14 = addAccountDialogFragment.A03;
                                                        if (editText14 != null) {
                                                            editText14.setHintTextColor(((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09.B5o());
                                                            EditText editText15 = addAccountDialogFragment.A03;
                                                            if (editText15 != null) {
                                                                editText15.addTextChangedListener(c48778Naq);
                                                                AddAccountDialogFragment.A06(addAccountDialogFragment);
                                                                boolean z2 = AddAccountDialogFragment.A0H;
                                                                str11 = "forgotPasswordButton";
                                                                BetterTextView betterTextView2 = addAccountDialogFragment.A07;
                                                                if (z2) {
                                                                    if (betterTextView2 != null) {
                                                                        i = 8;
                                                                        betterTextView2.setVisibility(i);
                                                                        betterTextView = addAccountDialogFragment.A07;
                                                                        if (betterTextView != null) {
                                                                            betterTextView.setTextColor(((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09.AwF());
                                                                            BetterTextView betterTextView3 = addAccountDialogFragment.A07;
                                                                            if (betterTextView3 != null) {
                                                                                ViewOnClickListenerC34510Gai.A01(betterTextView3, addAccountDialogFragment, 3);
                                                                                HTL htl = (HTL) AbstractC272018e.A05(672);
                                                                                FragmentActivity activity = addAccountDialogFragment.getActivity();
                                                                                if (activity == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                N2V n2vA0G = htl.A0G(activity, C0RG.A01);
                                                                                addAccountDialogFragment.A06 = n2vA0G;
                                                                                n2vA0G.A02(new C49554NqV(addAccountDialogFragment));
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                    C24750yX.A0O(str11);
                                                                } else {
                                                                    if (betterTextView2 != null) {
                                                                        betterTextView2.setVisibility(i);
                                                                        betterTextView = addAccountDialogFragment.A07;
                                                                        if (betterTextView != null) {
                                                                        }
                                                                    }
                                                                    C24750yX.A0O(str11);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C24750yX.A0O(str);
                                } else {
                                    C24750yX.A0O(str11);
                                }
                            }
                        }
                    } else {
                        C24750yX.A0O("dialogDescription");
                    }
                }
                throw C0RU.createAndThrow();
            }
            CblDialogFragment cblDialogFragment2 = (CblDialogFragment) this;
            if (!cblDialogFragment2.A03) {
                C48362N0c c48362N0c4 = (C48362N0c) C273418w.A0D(cblDialogFragment2.A0F);
                CloudBasedLoginCredentials cloudBasedLoginCredentials = cblDialogFragment2.A00;
                if (cloudBasedLoginCredentials == null || (str2 = cloudBasedLoginCredentials.A01) == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c48362N0c4.A00(str2)) {
                    CblDialogFragment.A06(cblDialogFragment2);
                }
            }
            L6v.A05(AbstractC93744aC.A05(cblDialogFragment2), cblDialogFragment2, cblDialogFragment2.A02);
            AbstractC44812L6r.A0b(cblDialogFragment2.A0D).A08(EnumC46611MHt.A0J);
            z = cblDialogFragment2.A03;
            cblDialogFragment = cblDialogFragment2;
        }
        if (z) {
            cblDialogFragment.A1T();
            cblDialogFragment.A1W();
        }
    }

    public void A1T() {
        String str;
        if (this instanceof SsoDialogFragment) {
            SsoDialogFragment ssoDialogFragment = (SsoDialogFragment) this;
            AbstractC44812L6r.A0b(ssoDialogFragment.A0D).A0H(EnumC46611MHt.A3T, ssoDialogFragment.A01);
            SsoDialogFragment.A06(ssoDialogFragment);
            return;
        }
        if (this instanceof DblDialogFragment) {
            DblDialogFragment dblDialogFragment = (DblDialogFragment) this;
            AbstractC44812L6r.A0b(dblDialogFragment.A0D).A0H(EnumC46611MHt.A3O, dblDialogFragment.A02);
            DblDialogFragment.A06(dblDialogFragment);
            return;
        }
        if (this instanceof SwitchSavedAccountDialogFragment) {
            SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = (SwitchSavedAccountDialogFragment) this;
            CharMatcher charMatcher = CharMatcher.Whitespace.INSTANCE;
            EditText editText = switchSavedAccountDialogFragment.A01;
            if (editText == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strTrimFrom = charMatcher.trimFrom(AbstractC22356AkH.A0p(editText));
            C24750yX.A0C(strTrimFrom);
            MessengerAccountInfo messengerAccountInfo = switchSavedAccountDialogFragment.A03;
            if (messengerAccountInfo == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str2 = messengerAccountInfo.A0A;
            if (!switchSavedAccountDialogFragment.A1f()) {
                CheckBox checkBox = switchSavedAccountDialogFragment.A00;
                if (checkBox == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zIsChecked = checkBox.isChecked();
                if (!switchSavedAccountDialogFragment.A0B.A00.Ac4(18312284556385480L)) {
                    C18N.A1I(C273418w.A0A(switchSavedAccountDialogFragment.A0E), C30721Ph.A03, zIsChecked);
                }
                NFx nFx = (NFx) C273418w.A0D(switchSavedAccountDialogFragment.A06);
                FbUserSession fbUserSession = switchSavedAccountDialogFragment.A02;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                nFx.A02(fbUserSession, "opt_out_checkbox", str2, zIsChecked);
                Bundle bundleA07 = AbstractC44814L6t.A07(new PasswordCredentials(str2, C0RG.A01, strTrimFrom));
                bundleA07.putBoolean("mo_account", switchSavedAccountDialogFragment.A05);
                bundleA07.putString("targetUserId", str2);
                switchSavedAccountDialogFragment.A1Y(bundleA07);
                A0A(switchSavedAccountDialogFragment).A02("SwitchSavedAccountDialogFragment");
                switchSavedAccountDialogFragment.A1e("auth_switch_accounts", bundleA07);
            }
            NPK npkA0b = AbstractC44812L6r.A0b(switchSavedAccountDialogFragment.A0D);
            EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3a;
            MessengerAccountInfo messengerAccountInfo2 = switchSavedAccountDialogFragment.A03;
            if (messengerAccountInfo2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            npkA0b.A0H(enumC46611MHt, messengerAccountInfo2.A0A);
            return;
        }
        if (this instanceof OneClickAddAccountDialogFragment) {
            return;
        }
        if (this instanceof LoginApprovalDialogFragment) {
            LoginApprovalDialogFragment loginApprovalDialogFragment = (LoginApprovalDialogFragment) this;
            CharMatcher charMatcher2 = CharMatcher.Whitespace.INSTANCE;
            EditText editText2 = loginApprovalDialogFragment.A00;
            if (editText2 == null) {
                throw AnonymousClass001.A0O();
            }
            String strTrimFrom2 = charMatcher2.trimFrom(AbstractC22356AkH.A0p(editText2));
            C24750yX.A0F(strTrimFrom2);
            if (loginApprovalDialogFragment.A1f()) {
                return;
            }
            Bundle bundleA0G = C18N.A0G();
            String str3 = loginApprovalDialogFragment.A02;
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            LoginErrorData loginErrorData = loginApprovalDialogFragment.A01;
            if (loginErrorData == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strValueOf = String.valueOf(loginErrorData.A00);
            String str4 = loginErrorData.A05;
            TwoFactorCredentials twoFactorCredentials = new TwoFactorCredentials(str3, C0RG.A0I, strTrimFrom2);
            twoFactorCredentials.A02 = strValueOf;
            twoFactorCredentials.A01 = strTrimFrom2;
            twoFactorCredentials.A00 = str4;
            bundleA0G.putParcelable("passwordCredentials", twoFactorCredentials);
            loginApprovalDialogFragment.A1Y(bundleA0G);
            AbstractC44813L6s.A14(loginApprovalDialogFragment, A0A(loginApprovalDialogFragment), "LoginApprovalDialogFragment");
            loginApprovalDialogFragment.A1e("auth_switch_accounts", bundleA0G);
            return;
        }
        if (this instanceof IGSSODialogFragment) {
            IGSSODialogFragment.A06((IGSSODialogFragment) this);
            return;
        }
        if (this instanceof CblDialogFragment) {
            CblDialogFragment cblDialogFragment = (CblDialogFragment) this;
            AbstractC44812L6r.A0b(cblDialogFragment.A0D).A08(EnumC46611MHt.A0I);
            CblDialogFragment.A06(cblDialogFragment);
            return;
        }
        AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) this;
        CharMatcher charMatcher3 = CharMatcher.Whitespace.INSTANCE;
        EditText editText3 = addAccountDialogFragment.A03;
        if (editText3 == null) {
            str = "usernameInput";
        } else {
            String strTrimFrom3 = charMatcher3.trimFrom(AbstractC22356AkH.A0p(editText3));
            EditText editText4 = addAccountDialogFragment.A02;
            if (editText4 == null) {
                str = "passwordInput";
            } else {
                String strTrimFrom4 = charMatcher3.trimFrom(AbstractC22356AkH.A0p(editText4));
                C24750yX.A0F(strTrimFrom3);
                C24750yX.A0F(strTrimFrom4);
                if (addAccountDialogFragment.A1f()) {
                    return;
                }
                N2V n2v = addAccountDialogFragment.A06;
                if (n2v != null) {
                    C48300Mys c48300Mys = n2v.A01;
                    c48300Mys.A00("regular_login_attempt");
                    ECF.A0y(c48300Mys.A01).flowAnnotate(c48300Mys.A00, "NULL_CREDENTIAL", "");
                }
                CheckBox checkBox2 = addAccountDialogFragment.A01;
                if (checkBox2 == null) {
                    str = "requirePasswordCheckbox";
                } else {
                    boolean zIsChecked2 = checkBox2.isChecked();
                    if (!addAccountDialogFragment.A0G.A00.Ac4(18312284556385480L)) {
                        C18N.A1I(C273418w.A0A(((BaseLoadingActionDialogFragment) addAccountDialogFragment).A0E), C30721Ph.A03, zIsChecked2);
                    }
                    NFx nFx2 = (NFx) C273418w.A0D(addAccountDialogFragment.A0C);
                    FbUserSession fbUserSession2 = addAccountDialogFragment.A05;
                    if (fbUserSession2 != null) {
                        nFx2.A02(fbUserSession2, "opt_out_checkbox", null, zIsChecked2);
                        Bundle bundleA072 = AbstractC44814L6t.A07(new PasswordCredentials(C0RG.A01, strTrimFrom3, strTrimFrom4, "switcher_add_account", addAccountDialogFragment.A00 + 1));
                        addAccountDialogFragment.A1Y(bundleA072);
                        A0A(addAccountDialogFragment).A02("AddAccountDialogFragment");
                        A0B(addAccountDialogFragment);
                        TraceLogger.broadcastEvent(10000008, 0, null);
                        addAccountDialogFragment.A1e("auth_switch_accounts", bundleA072);
                        return;
                    }
                    str = "fbUserSession";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1U() {
        C34368GKe c34368GKe = this.A07;
        if (c34368GKe == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c34368GKe.A02("_flow_cancel", AYw(), null);
        A0C(this);
        A10();
        AbstractC44812L6r.A0b(this.A0D).A0H(EnumC46611MHt.A3K, null);
        NFx nFx = (NFx) C273418w.A0D(this.A0H);
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        NFx.A00(fbUserSession, nFx, C0RG.A0u, null, null);
    }

    public final void A1V() {
        Intent intentA0E = C18N.A0E(getContext(), MessengerAccountRecoveryActivity.class);
        intentA0E.putExtra("extra_from_switch_account", true);
        AbstractC93754aD.A0c(this.A0J).A0D(intentA0E, this, 1);
    }

    public final void A1W() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new O8A(this));
        }
    }

    public void A1X(Dialog dialog) {
        Window window;
        if (this instanceof SsoDialogFragment) {
            SsoDialogFragment ssoDialogFragment = (SsoDialogFragment) this;
            Bundle bundle = ssoDialogFragment.mArguments;
            if (bundle == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!bundle.containsKey("sso_user_name") || !bundle.containsKey("sso_token") || !bundle.containsKey("sso_uid")) {
                throw AnonymousClass001.A0T("There should be info on the account!");
            }
            String string = bundle.getString("sso_uid");
            if (string == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ssoDialogFragment.A01 = string;
            String string2 = bundle.getString("sso_user_name");
            if (string2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ssoDialogFragment.A02 = string2;
            String string3 = bundle.getString("sso_token");
            if (string3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ssoDialogFragment.A00 = string3;
            ssoDialogFragment.A03 = bundle.getBoolean("sso_auto_login");
            return;
        }
        if (this instanceof DblDialogFragment) {
            DblDialogFragment dblDialogFragment = (DblDialogFragment) this;
            Bundle bundle2 = dblDialogFragment.mArguments;
            if (bundle2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA00 = ECE.A00(479);
            if (bundle2.containsKey(strA00)) {
                String strA002 = ECE.A00(478);
                if (bundle2.containsKey(strA002)) {
                    String string4 = bundle2.getString(strA00);
                    if (string4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    dblDialogFragment.A02 = string4;
                    Parcelable parcelable = bundle2.getParcelable(strA002);
                    if (parcelable == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    dblDialogFragment.A01 = (DblLiteCredentials) parcelable;
                    return;
                }
            }
            throw AnonymousClass001.A0T("There should be info on the account!");
        }
        if (this instanceof SwitchSavedAccountDialogFragment) {
            SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = (SwitchSavedAccountDialogFragment) this;
            C24750yX.A0G(dialog, 0);
            Bundle bundle3 = switchSavedAccountDialogFragment.mArguments;
            if (bundle3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (bundle3.containsKey("account_info")) {
                String strA003 = ECE.A00(483);
                if (bundle3.containsKey(strA003)) {
                    Object obj = bundle3.get("account_info");
                    C24750yX.A0K(obj, ECE.A00(625));
                    switchSavedAccountDialogFragment.A03 = (MessengerAccountInfo) obj;
                    switchSavedAccountDialogFragment.A04 = bundle3.getBoolean(strA003);
                    switchSavedAccountDialogFragment.A05 = bundle3.getBoolean("mo_account");
                    C0M4 c0m4 = switchSavedAccountDialogFragment.A0E.A00;
                    if (C24750yX.areEqual(C18N.A0R(c0m4).BGH(AbstractC37941kT.A05), "switcher_second_impression")) {
                        String strBGH = C18N.A0R(c0m4).BGH(AbstractC37941kT.A06);
                        if (strBGH == null) {
                            strBGH = "";
                        }
                        if (!strBGH.equals("")) {
                            MessengerAccountInfo messengerAccountInfo = switchSavedAccountDialogFragment.A03;
                            if (messengerAccountInfo == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (strBGH.equals(messengerAccountInfo.A0A)) {
                                AbstractC44812L6r.A0b(switchSavedAccountDialogFragment.A0D).A09(EnumC46611MHt.A0S);
                            }
                        }
                    }
                    if (switchSavedAccountDialogFragment.A1f()) {
                        return;
                    }
                    window = dialog.getWindow();
                    if (window == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
            }
            throw AnonymousClass001.A0T("There should be info on the account and default dbl enabled!");
        }
        if (this instanceof OneClickAddAccountDialogFragment) {
            OneClickAddAccountDialogFragment oneClickAddAccountDialogFragment = (OneClickAddAccountDialogFragment) this;
            Bundle bundle4 = oneClickAddAccountDialogFragment.mArguments;
            if (bundle4 != null) {
                String strA004 = ECE.A00(435);
                if (bundle4.containsKey(strA004) && bundle4.containsKey("device_emails")) {
                    String strA005 = ECE.A00(628);
                    if (bundle4.containsKey(strA005)) {
                        String strA006 = ECE.A00(693);
                        if (bundle4.containsKey(strA006) && bundle4.containsKey("sl_password") && bundle4.containsKey("logging_prefix")) {
                            oneClickAddAccountDialogFragment.A00 = (AuthIdentifyUserResult) bundle4.getParcelable(strA004);
                            oneClickAddAccountDialogFragment.A04 = bundle4.getStringArrayList("device_emails");
                            oneClickAddAccountDialogFragment.A05 = bundle4.getStringArrayList(strA005);
                            oneClickAddAccountDialogFragment.A03 = bundle4.getString(strA006);
                            oneClickAddAccountDialogFragment.A02 = bundle4.getString("sl_password");
                            String string5 = bundle4.getString("logging_prefix");
                            oneClickAddAccountDialogFragment.A01 = string5;
                            if (oneClickAddAccountDialogFragment.A00 != null && oneClickAddAccountDialogFragment.A04 != null && oneClickAddAccountDialogFragment.A05 != null && oneClickAddAccountDialogFragment.A03 != null && oneClickAddAccountDialogFragment.A02 != null && string5 != null) {
                                return;
                            }
                        }
                    }
                }
            }
            oneClickAddAccountDialogFragment.A0z();
            return;
        }
        if (this instanceof LoginApprovalDialogFragment) {
            LoginApprovalDialogFragment loginApprovalDialogFragment = (LoginApprovalDialogFragment) this;
            C24750yX.A0G(dialog, 0);
            Bundle bundle5 = loginApprovalDialogFragment.mArguments;
            if (bundle5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!bundle5.containsKey("user_id")) {
                throw AnonymousClass001.A0T("There should be info on the account!");
            }
            String string6 = bundle5.getString("user_id");
            if (string6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            loginApprovalDialogFragment.A02 = string6;
            Parcelable parcelable2 = bundle5.getParcelable("login_error");
            if (parcelable2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            loginApprovalDialogFragment.A01 = (LoginErrorData) parcelable2;
            if (loginApprovalDialogFragment.A1f()) {
                return;
            }
            window = dialog.getWindow();
            if (window == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            if (this instanceof IGSSODialogFragment) {
                IGSSODialogFragment iGSSODialogFragment = (IGSSODialogFragment) this;
                Bundle bundle6 = iGSSODialogFragment.mArguments;
                if (bundle6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Parcelable parcelable3 = bundle6.getParcelable(ECE.A00(564));
                if (parcelable3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                iGSSODialogFragment.A00 = (LinkedFbUserFromIgSessionInfo) parcelable3;
                return;
            }
            if (this instanceof CblDialogFragment) {
                CblDialogFragment cblDialogFragment = (CblDialogFragment) this;
                Bundle bundle7 = cblDialogFragment.mArguments;
                if (bundle7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA007 = ECE.A00(450);
                if (!bundle7.containsKey(strA007) || !bundle7.containsKey("cbl_cred")) {
                    throw AnonymousClass001.A0T("There should be info on the account!");
                }
                String string7 = bundle7.getString(strA007);
                if (string7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                cblDialogFragment.A02 = string7;
                Parcelable parcelable4 = bundle7.getParcelable("cbl_cred");
                if (parcelable4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                cblDialogFragment.A00 = (CloudBasedLoginCredentials) parcelable4;
                return;
            }
            C24750yX.A0G(dialog, 0);
            if (A1f()) {
                return;
            }
            window = dialog.getWindow();
            if (window == null) {
                throw AnonymousClass001.A0O();
            }
        }
        window.setSoftInputMode(4);
    }

    public final void A1Y(Bundle bundle) {
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession != null) {
            MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(this.A0I)).AX5(((FbUserSessionImpl) fbUserSession).A02);
            if (messengerAccountInfoAX5 == null || messengerAccountInfoAX5.A09 != null) {
                return;
            }
            bundle.putString("alternative_token_app_id", "1517268191927890");
        }
    }

    public final void A1Z(ServiceException serviceException) {
        String strName;
        ApiErrorResult apiErrorResultA0A;
        int iA00;
        EnumC37701k2 enumC37701k2 = serviceException.errorCode;
        EnumC37701k2 enumC37701k22 = EnumC37701k2.API_ERROR;
        if (enumC37701k2 == enumC37701k22 && (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) != null && ((iA00 = apiErrorResultA0A.A00()) == 400 || iA00 == 401 || iA00 == 405 || iA00 == 407)) {
            C34368GKe c34368GKe = this.A07;
            if (c34368GKe == null) {
                throw AnonymousClass001.A0O();
            }
            c34368GKe.A02("_op_usererror", AYw(), String.valueOf(iA00));
        } else {
            EnumC37701k2 enumC37701k23 = serviceException.errorCode;
            if (enumC37701k22 == enumC37701k23) {
                strName = serviceException.result.errorDescription;
            } else if (enumC37701k23 == null || (strName = enumC37701k23.name()) == null) {
                strName = "Unknown Error [ACCOUNT SWITCH]";
            }
            C34368GKe c34368GKe2 = this.A07;
            if (c34368GKe2 == null) {
                throw AnonymousClass001.A0O();
            }
            c34368GKe2.A02("_op_failure", AYw(), strName);
        }
        C125865w9 c125865w9 = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        Activity activityA1J = this.A00;
        if (activityA1J == null) {
            activityA1J = A1J();
        }
        GD1 gd1A00 = GRP.A00(requireContext());
        gd1A00.A00 = this.A09.Ajy();
        gd1A00.A03 = serviceException;
        c125865w9.A01(activityA1J, new GRP(gd1A00));
    }

    public final void A1a(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        this.A09 = migColorScheme;
        A0q(2, migColorScheme.Ajy());
    }

    public final void A1b(CharSequence charSequence) {
        TextView textView = this.A04;
        if (textView == null) {
            throw AnonymousClass001.A0O();
        }
        textView.setText(charSequence);
    }

    public final void A1c(String str) {
        Button button = this.A03;
        if (button == null) {
            C24750yX.A0O("primaryAction");
            throw C0RU.createAndThrow();
        }
        button.setText(str);
    }

    public final void A1d(String str) {
        Button button = this.A0C;
        if (button == null) {
            C24750yX.A0O("secondaryAction");
            throw C0RU.createAndThrow();
        }
        button.setText(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1e(String str, Bundle bundle) {
        boolean z;
        DblLiteCredentials dblLiteCredentialsA01;
        String str2;
        A0C(this);
        LL8 ll8 = this.A06;
        if (ll8 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ll8.A1R(bundle, fbUserSession, str);
        C34368GKe c34368GKe = this.A07;
        if (c34368GKe == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c34368GKe.A02("_op_start", AYw(), null);
        AccountSwitchPerfLogger accountSwitchPerfLogger = (AccountSwitchPerfLogger) C272118f.A01(131476);
        String string = bundle.getString("targetUserId");
        if (string == null || (dblLiteCredentialsA01 = ((C37981kX) C272118f.A01(16683)).A01(string)) == null || (str2 = dblLiteCredentialsA01.nonce) == null) {
            z = false;
        } else {
            z = true;
            if (str2.length() == 0) {
            }
        }
        if (this.A05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        accountSwitchPerfLogger.A05(str, Boolean.valueOf(z));
        NFx nFx = (NFx) C273418w.A0D(this.A0H);
        FbUserSession fbUserSession2 = this.A05;
        if (((C39511nr) C273418w.A0D(nFx.A00)).A00.Ac4(18311940959329329L) && ((AccountSwitchPerfLogger) C273418w.A0D(nFx.A02)).A06()) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put("operation_type", str);
            NFx.A00(fbUserSession2, nFx, C0RG.A1O, null, linkedHashMapA10);
        }
        this.A0A = str;
        A1W();
    }

    public final boolean A1f() {
        LL8 ll8 = this.A06;
        return ll8 != null && ll8.A1T();
    }

    /* JADX WARN: Removed duplicated region for block: B:396:0x02ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A1g(ServiceException serviceException) throws JSONException {
        ApiErrorResult apiErrorResultA0A;
        NPK npkA0K;
        EnumC46611MHt enumC46611MHt;
        ApiErrorResult apiErrorResultA0A2;
        ApiErrorResult apiErrorResultA0A3;
        NPK npkA0b;
        EnumC46611MHt enumC46611MHt2;
        String str;
        ApiErrorResult apiErrorResultA0A4;
        if (this instanceof SwitchSavedAccountDialogFragment) {
            SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = (SwitchSavedAccountDialogFragment) this;
            C24750yX.A0G(serviceException, 0);
            AccountSwitchPerfLogger accountSwitchPerfLogger = (AccountSwitchPerfLogger) C272118f.A01(131476);
            AbstractC165627oS.A0L().A05(switchSavedAccountDialogFragment);
            accountSwitchPerfLogger.A03();
            if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A4 = AbstractC44811L6q.A0A(serviceException)) == null) {
                return false;
            }
            int iA00 = apiErrorResultA0A4.A00();
            if (iA00 == 406) {
                LoginErrorData loginErrorDataA01 = LoginErrorData.A01(apiErrorResultA0A4.A02());
                C34425GQr c34425GQr = ((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A08;
                if (c34425GQr != null) {
                    C34368GKe c34368GKe = ((BaseLoadingActionDialogFragment) switchSavedAccountDialogFragment).A07;
                    if (c34368GKe == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c34368GKe.A02("_op_redirect", "mswitch_accounts_saved", null);
                    Intent intentA08 = AnonymousClass001.A08("com.facebook.messaging.accountswitch.TWO_FAC_AUTH_REQUIRED");
                    MessengerAccountInfo messengerAccountInfo = switchSavedAccountDialogFragment.A03;
                    if (messengerAccountInfo == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC44815L6u.A0t(intentA08, loginErrorDataA01, c34425GQr, messengerAccountInfo.A0A);
                }
            } else {
                if (iA00 != 405) {
                    return false;
                }
                try {
                    if (apiErrorResultA0A4.A02() == null) {
                        throw C18N.A0k();
                    }
                    AbstractC38141kx abstractC38141kxA0F = ((C47P) C273418w.A0D(switchSavedAccountDialogFragment.A0A)).A0F(apiErrorResultA0A4.A02());
                    String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0F, "url", "");
                    String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0F, "flow_id", "");
                    if (strA0q == null || strA0q.length() == 0 || strA0q2 == null || strA0q2.length() == 0) {
                        C18960nH.A0N("SwitchSavedAccountDialogFragment", "error response contains invalid data, url=%s, flowId=s%", strA0q, strA0q2);
                        return false;
                    }
                    C273418w.A0G(switchSavedAccountDialogFragment.A07);
                    Context context = switchSavedAccountDialogFragment.getContext();
                    if (context == null) {
                        return false;
                    }
                    C273418w.A0G(switchSavedAccountDialogFragment.A08);
                    C48452N5s.A00(context, new C49568Nqj(context, switchSavedAccountDialogFragment, strA0q, strA0q2), null, null, null).show();
                } catch (IOException e) {
                    C18960nH.A0H("SwitchSavedAccountDialogFragment", "failed to parse checkpoint error", e);
                    return false;
                }
            }
        } else {
            if (this instanceof SsoDialogFragment) {
                SsoDialogFragment ssoDialogFragment = (SsoDialogFragment) this;
                C24750yX.A0G(serviceException, 0);
                if (serviceException.errorCode != EnumC37701k2.API_ERROR) {
                    return false;
                }
                ApiErrorResult apiErrorResultA0A5 = AbstractC44811L6q.A0A(serviceException);
                if (apiErrorResultA0A5 == null || apiErrorResultA0A5.A00() != 190) {
                    boolean z = ssoDialogFragment.A03;
                    NPK npkA0b2 = AbstractC44812L6r.A0b(ssoDialogFragment.A0D);
                    if (!z) {
                        npkA0b2.A0H(EnumC46611MHt.A3V, ssoDialogFragment.A01);
                        return false;
                    }
                    npkA0b2.A09(EnumC46611MHt.A0X);
                    ((C37931kS) C273418w.A0D(ssoDialogFragment.A0G)).A03();
                    return false;
                }
                SsoDialogFragment.A08(ssoDialogFragment);
                npkA0b = AbstractC44812L6r.A0b(ssoDialogFragment.A0D);
                enumC46611MHt2 = EnumC46611MHt.A3Q;
                str = ssoDialogFragment.A01;
            } else {
                if (this instanceof OneClickAddAccountDialogFragment) {
                    OneClickAddAccountDialogFragment oneClickAddAccountDialogFragment = (OneClickAddAccountDialogFragment) this;
                    if (oneClickAddAccountDialogFragment.A00 == null) {
                        return false;
                    }
                    NPK npkA0b3 = AbstractC44812L6r.A0b(oneClickAddAccountDialogFragment.A0D);
                    EnumC46611MHt enumC46611MHt3 = EnumC46611MHt.A3q;
                    String str2 = oneClickAddAccountDialogFragment.A01;
                    AuthIdentifyUserResult authIdentifyUserResult = oneClickAddAccountDialogFragment.A00;
                    if (authIdentifyUserResult == null) {
                        throw AnonymousClass001.A0O();
                    }
                    npkA0b3.A0L(enumC46611MHt3, str2, authIdentifyUserResult.A03);
                    return false;
                }
                if (this instanceof LoginApprovalDialogFragment) {
                    return false;
                }
                if (this instanceof IGSSODialogFragment) {
                    IGSSODialogFragment iGSSODialogFragment = (IGSSODialogFragment) this;
                    C34425GQr c34425GQr2 = iGSSODialogFragment.A08;
                    if (c34425GQr2 != null) {
                        C34368GKe c34368GKe2 = iGSSODialogFragment.A07;
                        if (c34368GKe2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Intent intentA06 = AbstractC44815L6u.A06(c34368GKe2, "mswitch_accounts_ig_sso");
                        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = iGSSODialogFragment.A00;
                        if (linkedFbUserFromIgSessionInfo == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        intentA06.putExtra("name", linkedFbUserFromIgSessionInfo.A03);
                        LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo2 = iGSSODialogFragment.A00;
                        if (linkedFbUserFromIgSessionInfo2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        intentA06.putExtra("user_id", linkedFbUserFromIgSessionInfo2.A02);
                        c34425GQr2.A05(intentA06);
                    }
                } else if (this instanceof DblDialogFragment) {
                    DblDialogFragment dblDialogFragment = (DblDialogFragment) this;
                    C24750yX.A0G(serviceException, 0);
                    AccountSwitchPerfLogger accountSwitchPerfLogger2 = (AccountSwitchPerfLogger) C272118f.A01(131476);
                    if (dblDialogFragment.A00 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    accountSwitchPerfLogger2.A03();
                    if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A3 = AbstractC44811L6q.A0A(serviceException)) == null) {
                        return false;
                    }
                    int iA002 = apiErrorResultA0A3.A00();
                    if (iA002 == 6101 || iA002 == 6100 || iA002 == 401) {
                        C34425GQr c34425GQr3 = dblDialogFragment.A08;
                        if (c34425GQr3 != null) {
                            C34368GKe c34368GKe3 = dblDialogFragment.A07;
                            if (c34368GKe3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Intent intentA062 = AbstractC44815L6u.A06(c34368GKe3, "mswitch_accounts_dbl");
                            intentA062.putExtra("name", dblDialogFragment.A02);
                            DblLiteCredentials dblLiteCredentials = dblDialogFragment.A01;
                            if (dblLiteCredentials == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            intentA062.putExtra("user_id", dblLiteCredentials.userId);
                            intentA062.putExtra("enable_dbl", true);
                            c34425GQr3.A05(intentA062);
                        }
                        npkA0b = AbstractC44812L6r.A0b(dblDialogFragment.A0D);
                        enumC46611MHt2 = EnumC46611MHt.A3M;
                        str = dblDialogFragment.A02;
                    } else {
                        if (iA002 != 406) {
                            return false;
                        }
                        LoginErrorData loginErrorDataA012 = LoginErrorData.A01(apiErrorResultA0A3.A02());
                        C34425GQr c34425GQr4 = dblDialogFragment.A08;
                        if (c34425GQr4 != null) {
                            C34368GKe c34368GKe4 = dblDialogFragment.A07;
                            if (c34368GKe4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c34368GKe4.A02("_op_redirect", "mswitch_accounts_dbl", null);
                            Intent intentA082 = AnonymousClass001.A08("com.facebook.messaging.accountswitch.TWO_FAC_AUTH_REQUIRED");
                            DblLiteCredentials dblLiteCredentials2 = dblDialogFragment.A01;
                            if (dblLiteCredentials2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            AbstractC44815L6u.A0t(intentA082, loginErrorDataA012, c34425GQr4, dblLiteCredentials2.userId);
                        }
                    }
                } else {
                    if (!(this instanceof CblDialogFragment)) {
                        AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) this;
                        C24750yX.A0G(serviceException, 0);
                        C0M4 c0m4 = addAccountDialogFragment.A0A.A00;
                        NPK npkA0K2 = AbstractC44810L6p.A0K(c0m4);
                        String str3 = "fbUserSession";
                        if (addAccountDialogFragment.A05 != null) {
                            EnumC46611MHt enumC46611MHt4 = EnumC46611MHt.A2F;
                            String strA00 = C18M.A00(590);
                            npkA0K2.A0E(enumC46611MHt4, strA00);
                            if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) == null) {
                                NPK npkA0K3 = AbstractC44810L6p.A0K(c0m4);
                                if (addAccountDialogFragment.A05 != null) {
                                    npkA0K3.A0E(EnumC46611MHt.A1q, strA00);
                                    return false;
                                }
                            } else {
                                LoginErrorData loginErrorDataA013 = LoginErrorData.A01(apiErrorResultA0A.A02());
                                int iA003 = apiErrorResultA0A.A00();
                                if (iA003 == 406) {
                                    C34425GQr c34425GQr5 = ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A08;
                                    if (c34425GQr5 != null) {
                                        C34368GKe c34368GKe5 = ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A07;
                                        if (c34368GKe5 != null) {
                                            c34368GKe5.A02("_op_redirect", "mswitch_accounts_add", null);
                                        }
                                        Intent intentA083 = AnonymousClass001.A08("com.facebook.messaging.accountswitch.TWO_FAC_AUTH_REQUIRED");
                                        CharMatcher charMatcher = CharMatcher.Whitespace.INSTANCE;
                                        EditText editText = addAccountDialogFragment.A03;
                                        if (editText != null) {
                                            AbstractC44815L6u.A0t(intentA083, loginErrorDataA013, c34425GQr5, charMatcher.trimFrom(AbstractC22356AkH.A0p(editText)));
                                        }
                                        str3 = "usernameInput";
                                    }
                                } else {
                                    if (iA003 == 401) {
                                        addAccountDialogFragment.A00++;
                                        N2V n2v = addAccountDialogFragment.A06;
                                        if (n2v != null) {
                                            n2v.A01.A00("bad_password");
                                        }
                                        FragmentActivity activity = addAccountDialogFragment.getActivity();
                                        if (activity == null) {
                                            return false;
                                        }
                                        HTL htl = (HTL) C273418w.A0D(addAccountDialogFragment.A0D);
                                        FbUserSession fbUserSession = addAccountDialogFragment.A05;
                                        if (fbUserSession != null) {
                                            CharMatcher charMatcher2 = CharMatcher.Whitespace.INSTANCE;
                                            EditText editText2 = addAccountDialogFragment.A03;
                                            if (editText2 != null) {
                                                NNZ nnzA0F = htl.A0F(activity, fbUserSession, addAccountDialogFragment.A0F, C0RG.A0u, C0RG.A00, charMatcher2.trimFrom(AbstractC22356AkH.A0p(editText2)), "", strA00);
                                                if (addAccountDialogFragment.A05 != null) {
                                                    nnzA0F.A03();
                                                    if (nnzA0F.A05() && loginErrorDataA013.A08) {
                                                        NPK npkA0K4 = AbstractC44810L6p.A0K(c0m4);
                                                        if (addAccountDialogFragment.A05 != null) {
                                                            npkA0K4.A0E(EnumC46611MHt.A1p, strA00);
                                                            addAccountDialogFragment.A09 = loginErrorDataA013.A08;
                                                            if (nnzA0F.A00 != null && !nnzA0F.A06(nnzA0F.A02, true, true)) {
                                                                OZR.A00(nnzA0F);
                                                            }
                                                            addAccountDialogFragment.A1W();
                                                        }
                                                    } else if (nnzA0F.A05() && AbstractC44810L6p.A1U(loginErrorDataA013.A04)) {
                                                        npkA0K = AbstractC44810L6p.A0K(c0m4);
                                                        if (addAccountDialogFragment.A05 != null) {
                                                            enumC46611MHt = EnumC46611MHt.A28;
                                                            npkA0K.A0E(enumC46611MHt, strA00);
                                                            nnzA0F.A04();
                                                            addAccountDialogFragment.A1W();
                                                        }
                                                    } else if (nnzA0F.A05() && loginErrorDataA013.A0A) {
                                                        npkA0K = AbstractC44810L6p.A0K(c0m4);
                                                        if (addAccountDialogFragment.A05 != null) {
                                                            enumC46611MHt = EnumC46611MHt.A1k;
                                                            npkA0K.A0E(enumC46611MHt, strA00);
                                                            nnzA0F.A04();
                                                            addAccountDialogFragment.A1W();
                                                        }
                                                    }
                                                }
                                            } else {
                                                str3 = "usernameInput";
                                            }
                                        }
                                    } else {
                                        if (iA003 == 400) {
                                            N2V n2v2 = addAccountDialogFragment.A06;
                                            if (n2v2 != null) {
                                                n2v2.A01.A00("bad_identifier");
                                            }
                                        }
                                        NPK npkA0K32 = AbstractC44810L6p.A0K(c0m4);
                                        if (addAccountDialogFragment.A05 != null) {
                                        }
                                    }
                                    addAccountDialogFragment.A1Z(serviceException);
                                    addAccountDialogFragment.A1W();
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    CblDialogFragment cblDialogFragment = (CblDialogFragment) this;
                    C24750yX.A0G(serviceException, 0);
                    AccountSwitchPerfLogger accountSwitchPerfLogger3 = (AccountSwitchPerfLogger) C272118f.A01(131476);
                    if (cblDialogFragment.A01 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    accountSwitchPerfLogger3.A03();
                    if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A2 = AbstractC44811L6q.A0A(serviceException)) == null) {
                        return false;
                    }
                    int iA004 = apiErrorResultA0A2.A00();
                    if (iA004 == 6101 || iA004 == 6100 || iA004 == 401) {
                        C34425GQr c34425GQr6 = cblDialogFragment.A08;
                        CloudBasedLoginCredentials cloudBasedLoginCredentials = cblDialogFragment.A00;
                        if (c34425GQr6 != null) {
                            C34368GKe c34368GKe6 = cblDialogFragment.A07;
                            if (c34368GKe6 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Intent intentA063 = AbstractC44815L6u.A06(c34368GKe6, "mswitch_accounts_cbl");
                            intentA063.putExtra("name", cblDialogFragment.A02);
                            if (cloudBasedLoginCredentials == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            intentA063.putExtra("user_id", cloudBasedLoginCredentials.A01);
                            intentA063.putExtra("enable_dbl", true);
                            c34425GQr6.A05(intentA063);
                        }
                        AbstractC44812L6r.A0b(cblDialogFragment.A0D).A08(EnumC46611MHt.A0K);
                    } else {
                        if (iA004 != 406) {
                            return false;
                        }
                        LoginErrorData loginErrorDataA014 = LoginErrorData.A01(apiErrorResultA0A2.A02());
                        C34425GQr c34425GQr7 = cblDialogFragment.A08;
                        if (c34425GQr7 != null) {
                            C34368GKe c34368GKe7 = cblDialogFragment.A07;
                            if (c34368GKe7 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c34368GKe7.A02("_op_redirect", "mswitch_accounts_cbl", null);
                            Intent intentA084 = AnonymousClass001.A08("com.facebook.messaging.accountswitch.TWO_FAC_AUTH_REQUIRED");
                            CloudBasedLoginCredentials cloudBasedLoginCredentials2 = cblDialogFragment.A00;
                            if (cloudBasedLoginCredentials2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            AbstractC44815L6u.A0t(intentA084, loginErrorDataA014, c34425GQr7, cloudBasedLoginCredentials2.A01);
                        }
                    }
                }
            }
            npkA0b.A0H(enumC46611MHt2, str);
        }
        return true;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("account_user_id");
            String stringExtra2 = intent.getStringExtra("account_password");
            if (AbstractC29281Ij.A0D(stringExtra, stringExtra2)) {
                return;
            }
            if (stringExtra == null || stringExtra2 == null) {
                throw C18N.A0k();
            }
            if (A1f()) {
                return;
            }
            Bundle bundleA07 = AbstractC44814L6t.A07(new PasswordCredentials(stringExtra, stringExtra2, C0RG.A01, ECE.A00(709)));
            A1Y(bundleA07);
            A1e("auth_switch_accounts", bundleA07);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof LL8) {
            LL8 ll8 = (LL8) fragment;
            this.A06 = ll8;
            if (ll8 == null) {
                throw AnonymousClass001.A0O();
            }
            N1H.A00(ll8, this, 5);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-83543636);
        super.onCreate(bundle);
        this.A0B = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A07 = (C34368GKe) AbstractC272018e.A05(101385);
        C0DX.A08(527103224, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-642759398);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(A1R(), viewGroup, false);
        C0DX.A08(-1304453459, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-295796470);
        super.onDestroy();
        Activity activity = this.A00;
        if (activity != null) {
            AbstractC55342df.A00(activity, -1);
        }
        C0DX.A08(473707904, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C34425GQr c34425GQr = this.A08;
        if (c34425GQr != null) {
            if (c34425GQr.A0d == this) {
                c34425GQr.A0d = null;
            }
            this.A08 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1133219745);
        super.onResume();
        A1W();
        C0DX.A08(-1998983587, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b06ad);
        this.A04 = textViewA0G;
        if (textViewA0G == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C0AH.A0I(textViewA0G, true);
        this.A03 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06aa);
        this.A0C = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06ab);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b061a);
        this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ccd);
        A1W();
        A1S();
        TextView textView = this.A04;
        if (textView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC22355AkG.A16(textView, this.A09);
        Button button = this.A03;
        String str = "primaryAction";
        if (button != null) {
            button.setTextColor(this.A09.AwF());
            Button button2 = this.A03;
            if (button2 != null) {
                ViewOnClickListenerC34510Gai.A01(button2, this, 4);
                Button button3 = this.A0C;
                str = "secondaryAction";
                if (button3 != null) {
                    button3.setTextColor(this.A09.AwF());
                    Button button4 = this.A0C;
                    if (button4 != null) {
                        ViewOnClickListenerC34510Gai.A01(button4, this, 5);
                        Activity activityA1J = A1J();
                        this.A00 = activityA1J;
                        if (activityA1J != null) {
                            AbstractC55342df.A00(activityA1J, 14);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
