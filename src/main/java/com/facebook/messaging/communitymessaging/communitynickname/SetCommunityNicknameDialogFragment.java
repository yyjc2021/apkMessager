package com.facebook.messaging.communitymessaging.communitynickname;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22362AkN;
import p000X.AbstractC48312Ay;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22463Am3;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C26187CWz;
import p000X.C26798Cjj;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27391CuE;
import p000X.C27791Ba;
import p000X.C52742Wq;
import p000X.C59011Tgi;
import p000X.C5ET;
import p000X.DDF;
import p000X.DEV;
import p000X.DGK;
import p000X.DGL;
import p000X.DialogInterfaceC37358Hog;
import p000X.HK8;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class SetCommunityNicknameDialogFragment extends AbstractC48312Ay {
    public static final C27391CuE A09 = new C27391CuE();
    public EditText A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Long A03;
    public String A04;
    public String A05;
    public final C273418w A06 = AbstractC22354AkF.A0N();
    public final C273418w A08 = C273318u.A00(83076);
    public final C273418w A07 = C27791Ba.A01(this, 82750);

    /* JADX WARN: Removed duplicated region for block: B:30:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment) {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        Button button;
        boolean z;
        Dialog dialog = setCommunityNicknameDialogFragment.mDialog;
        if (!(dialog instanceof DialogInterfaceC37358Hog) || (dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) dialog) == null || (button = dialogInterfaceC37358Hog.A00.A0I) == null) {
            return;
        }
        String str = setCommunityNicknameDialogFragment.A05;
        if (str != null) {
            z = str.length() == 0;
        }
        button.setEnabled(!z);
    }

    public static final void A08(SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment, String str) {
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(str);
        C24750yX.A0C(spannableStringBuilderValueOf);
        setCommunityNicknameDialogFragment.A05 = str;
        EditText editText = setCommunityNicknameDialogFragment.A00;
        if (editText != null) {
            editText.setText(spannableStringBuilderValueOf);
        }
        EditText editText2 = setCommunityNicknameDialogFragment.A00;
        if (editText2 != null) {
            editText2.setSelection(0, editText2.length());
        }
        A06(setCommunityNicknameDialogFragment);
    }

    public static final void A09(SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment, boolean z) {
        MutableLiveData mutableLiveDataA0A;
        Long l = setCommunityNicknameDialogFragment.A03;
        if (l != null) {
            long jLongValue = l.longValue();
            EditText editText = setCommunityNicknameDialogFragment.A00;
            String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
            String strA14 = AbstractC165627oS.A14(setCommunityNicknameDialogFragment.requireContext(), z ? AbstractC22353AkE.A0z((User) C273418w.A0D(setCommunityNicknameDialogFragment.A06)) : strValueOf, 2132020457);
            FragmentActivity fragmentActivityRequireActivity = setCommunityNicknameDialogFragment.requireActivity();
            C26798Cjj c26798Cjj = (C26798Cjj) C273418w.A0D(setCommunityNicknameDialogFragment.A08);
            FbUserSession fbUserSession = setCommunityNicknameDialogFragment.A01;
            if (z) {
                if (fbUserSession != null) {
                    long jA05 = AbstractC22362AkN.A05(setCommunityNicknameDialogFragment.A06);
                    mutableLiveDataA0A = AbstractC22352AkD.A0A();
                    ((C52742Wq) C1C7.A02(null, fbUserSession, 65699)).A0L(C22463Am3.A00(mutableLiveDataA0A, c26798Cjj, 35), null, null, "", null, jLongValue, jA05);
                    DGL.A00(fragmentActivityRequireActivity, mutableLiveDataA0A, new HK8(fragmentActivityRequireActivity, setCommunityNicknameDialogFragment, strA14, 3), 19);
                    ((C26187CWz) C273418w.A0D(setCommunityNicknameDialogFragment.A07)).A00(setCommunityNicknameDialogFragment.A04, setCommunityNicknameDialogFragment.A05, 2, 1);
                    return;
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            if (fbUserSession != null) {
                long jA052 = AbstractC22362AkN.A05(setCommunityNicknameDialogFragment.A06);
                C24750yX.A0G(strValueOf, 3);
                mutableLiveDataA0A = AbstractC22352AkD.A0A();
                ((C52742Wq) C1C7.A02(null, fbUserSession, 65699)).A0L(C22463Am3.A00(mutableLiveDataA0A, c26798Cjj, 35), null, null, strValueOf, null, jLongValue, jA052);
                DGL.A00(fragmentActivityRequireActivity, mutableLiveDataA0A, new HK8(fragmentActivityRequireActivity, setCommunityNicknameDialogFragment, strA14, 3), 19);
                ((C26187CWz) C273418w.A0D(setCommunityNicknameDialogFragment.A07)).A00(setCommunityNicknameDialogFragment.A04, setCommunityNicknameDialogFragment.A05, 2, 1);
                return;
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) throws Resources.NotFoundException {
        this.A02 = AbstractC22362AkN.A0k(this);
        EditText editText = new EditText(getContext());
        editText.setSingleLine(true);
        editText.setHint(AbstractC22353AkE.A0z((User) C273418w.A0D(this.A06)));
        MigColorScheme migColorScheme = this.A02;
        String str = "colorScheme";
        if (migColorScheme != null) {
            editText.setHintTextColor(migColorScheme.B5o());
            int dimensionPixelSize = AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            linearLayout.addView(editText, layoutParams);
            this.A00 = editText;
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50)});
            MigColorScheme migColorScheme2 = this.A02;
            if (migColorScheme2 != null) {
                AbstractC22355AkG.A16(editText, migColorScheme2);
                Context contextA0D = AbstractC22358AkJ.A0D(this);
                MigColorScheme migColorScheme3 = this.A02;
                if (migColorScheme3 != null) {
                    C23061AwO c23061AwO = new C23061AwO(contextA0D, migColorScheme3);
                    c23061AwO.A0M(2132020458);
                    c23061AwO.A05(2132020454);
                    c23061AwO.A0I(linearLayout);
                    c23061AwO.A0K(true);
                    DDF.A04(c23061AwO, this, 30, 2132020456);
                    c23061AwO.A0C(new DDF(this, 31), 2132020453);
                    DDF.A03(c23061AwO, this, 32, 2132020455);
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                    C5ET.A00(dialogInterfaceC37358HogA0L);
                    Window window = dialogInterfaceC37358HogA0L.getWindow();
                    if (window != null) {
                        window.setSoftInputMode(36);
                    }
                    Long l = this.A03;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        C273418w c273418wA0W = AbstractC93734aB.A0W();
                        Object objA0D = C273418w.A0D(this.A08);
                        FbUserSession fbUserSession = this.A01;
                        if (fbUserSession == null) {
                            str = "fbUserSession";
                        } else {
                            long jA05 = AbstractC22362AkN.A05(this.A06);
                            MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65699);
                            C22463Am3 c22463Am3A00 = C22463Am3.A00(mutableLiveDataA0A, objA0D, 34);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C59011Tgi(1, jLongValue, jA05, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                            mutableLiveDataA0A.observe(this, new DGK(0, this, mutableLiveDataA0A, c273418wA0W));
                        }
                    }
                    EditText editText2 = this.A00;
                    if (editText2 != null) {
                        editText2.addTextChangedListener(new DEV(this, 1));
                    }
                    C26187CWz c26187CWz = (C26187CWz) C273418w.A0D(this.A07);
                    Long lValueOf = Long.valueOf(AbstractC22362AkN.A05(this.A06));
                    Long l2 = this.A03;
                    c26187CWz.A02 = lValueOf;
                    c26187CWz.A01 = l2;
                    c26187CWz.A03 = C18O.A0e();
                    return dialogInterfaceC37358HogA0L;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1386934370);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        if (bundle != null) {
            this.A04 = bundle.getString("arg_current_nickname");
            this.A05 = bundle.getString("arg_entered_nickname");
        } else {
            this.A04 = requireArguments().getString("arg_current_nickname");
            this.A05 = requireArguments().getString("arg_entered_nickname");
            bundle = requireArguments();
        }
        this.A03 = AbstractC22356AkH.A0j(bundle, "arg_community_id");
        C0DX.A08(919557532, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-152005488);
        super.onResume();
        A06(this);
        String str = this.A05;
        if (str != null && str.length() != 0) {
            A08(this, str);
        }
        C0DX.A08(-1743154564, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("arg_current_nickname", this.A04);
        bundle.putString("arg_entered_nickname", this.A05);
        Long l = this.A03;
        if (l != null) {
            bundle.putLong("arg_community_id", l.longValue());
        }
    }
}
