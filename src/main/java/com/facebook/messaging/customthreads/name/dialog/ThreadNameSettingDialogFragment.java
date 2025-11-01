package com.facebook.messaging.customthreads.name.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC29281Ij;
import p000X.AbstractC40471JFq;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C125865w9;
import p000X.C18N;
import p000X.C18P;
import p000X.C1E6;
import p000X.C1XT;
import p000X.C22475AmF;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C26G;
import p000X.C273418w;
import p000X.C29677DwW;
import p000X.C30640EYz;
import p000X.C34472Ga0;
import p000X.C34658GdC;
import p000X.C463822g;
import p000X.DDM;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECF;
import p000X.ECr;
import p000X.EDM;
import p000X.FUU;
import p000X.GDQ;
import p000X.GQY;

/* loaded from: classes7.dex */
public final class ThreadNameSettingDialogFragment extends AbstractC48312Ay {
    public InputMethodManager A00;
    public EditText A01;
    public ThreadKey A02;
    public C125865w9 A03;
    public String A04;
    public TextView A05;
    public C0M4 A06;
    public String A07;
    public final C273418w A08 = ECF.A0b();

    public static final void A06(FbUserSession fbUserSession, ThreadNameSettingDialogFragment threadNameSettingDialogFragment, String str) {
        String str2 = str;
        FUU fuu = (FUU) AbstractC29061Hl.A06(fbUserSession, 98364);
        ThreadKey threadKey = threadNameSettingDialogFragment.A02;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        String str3 = threadNameSettingDialogFragment.A07;
        C29677DwW c29677DwW = new C29677DwW(9, threadNameSettingDialogFragment, fbUserSession);
        C22475AmF c22475AmF = new C22475AmF(threadNameSettingDialogFragment, 33);
        if (!ThreadKey.A0V(threadKey)) {
            C34658GdC c34658GdC = (C34658GdC) AbstractC93754aD.A0l(100107);
            FbUserSession fbUserSession2 = fuu.A01;
            if (str == null) {
                str2 = "";
            }
            C1E6.A0D(new C30640EYz(c22475AmF, c29677DwW, 1), c34658GdC.A00(fbUserSession2, ((GDQ) AbstractC93754aD.A0l(82473)).A01(fuu.A00, 2132034524), threadKey, str2, str3));
            return;
        }
        C463822g c463822g = (C463822g) AbstractC29061Hl.A06(fuu.A01, 65769);
        if (str == null) {
            str2 = "";
        }
        if (!ThreadKey.A0V(threadKey)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("updateThreadName not supported for thread type: ");
            throw AnonymousClass001.A0q(AnonymousClass001.A0b(threadKey.A06, sbA0k));
        }
        GQY gqyA01 = C463822g.A01(c463822g);
        ECr.A01(GQY.A00(gqyA01).A0F(GQY.A01(gqyA01).A01(threadKey), str2), gqyA01, 72);
        c29677DwW.invoke();
    }

    public static final void A08(ThreadNameSettingDialogFragment threadNameSettingDialogFragment) {
        EditText editText = threadNameSettingDialogFragment.A01;
        if (editText != null) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(25)});
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String str;
        ThreadKey threadKey;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = AbstractC22355AkG.A0T(bundle2);
        this.A04 = bundle2.getString("current_thread_name");
        CallerContext callerContext = (CallerContext) bundle2.getParcelable("caller_context");
        String strA0t = C18N.A0t(requireContext(), 2132027102);
        String strA0t2 = C18N.A0t(requireContext(), 2132027101);
        if (callerContext != null) {
            str = callerContext.A02;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
        } else {
            str = null;
        }
        this.A07 = str;
        View viewInflate = LayoutInflater.from(getContext()).inflate(C01932._name_removed__res_0x7f1e0472, (ViewGroup) null);
        C24750yX.A0C(viewInflate);
        this.A05 = (TextView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b16d8);
        this.A01 = (EditText) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b16d7);
        ThreadKey threadKey2 = this.A02;
        if (threadKey2 != null && threadKey2.A11()) {
            C0M4 c0m4 = this.A06;
            if (c0m4 != null) {
                if (c0m4.get() != null) {
                    C0M4 c0m42 = this.A06;
                    if (c0m42 != null) {
                        Object obj = c0m42.get();
                        C24750yX.A0F(obj);
                        C1E6.A0E(EDM.A00(this, 16), ((C1XT) obj).A03(), C26G.A01);
                    }
                } else {
                    A08(this);
                }
            }
            C24750yX.A0O("secureMessageOverWAMailbox");
            throw C0RU.createAndThrow();
        }
        EditText editText = this.A01;
        C24750yX.A0F(editText);
        editText.setText(this.A04);
        EditText editText2 = this.A01;
        C24750yX.A0F(editText2);
        EditText editText3 = this.A01;
        C24750yX.A0F(editText3);
        editText2.setSelection(editText3.getText().length());
        EditText editText4 = this.A01;
        C24750yX.A0F(editText4);
        editText4.addTextChangedListener(new C34472Ga0(this, 2));
        Context contextA09 = ECF.A09(this);
        EditText editText5 = this.A01;
        C24750yX.A0F(editText5);
        AbstractC40471JFq.A00(contextA09, editText5);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        TextView textView = this.A05;
        C24750yX.A0F(textView);
        textView.setText(strA0t);
        TextView textView2 = this.A05;
        C24750yX.A0F(textView2);
        AbstractC22355AkG.A16(textView2, migColorSchemeA0V);
        EditText editText6 = this.A01;
        C24750yX.A0F(editText6);
        editText6.setHint(strA0t2);
        EditText editText7 = this.A01;
        C24750yX.A0F(editText7);
        editText7.setHintTextColor(migColorSchemeA0V.B5o());
        EditText editText8 = this.A01;
        C24750yX.A0F(editText8);
        AbstractC22355AkG.A16(editText8, migColorSchemeA0V);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C23061AwO c23061AwO = new C23061AwO(AbstractC22354AkF.A02(this, 68401), migColorSchemeA0V);
        c23061AwO.A0P("");
        c23061AwO.A0J(null);
        c23061AwO.A0I(viewInflate);
        c23061AwO.A0D(null, 2132034231);
        c23061AwO.A07(null);
        String str2 = this.A04;
        if (str2 != null && str2.length() != 0 && (threadKey = this.A02) != null && !threadKey.A11() && !ThreadKey.A0a(threadKey)) {
            c23061AwO.A0C(null, 2132034230);
        }
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DDM(3, dialogInterfaceC37358HogA0L, fbUserSessionA0L, this));
        return dialogInterfaceC37358HogA0L;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(330338901);
        super.onActivityCreated(bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
        C0DX.A08(-186015921, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1374426186);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A03 = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        this.A06 = AbstractC29061Hl.A02(fbUserSessionA0L, 65548);
        C0DX.A08(-1725359089, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Button button;
        int iA02 = C0DX.A02(721923686);
        super.onResume();
        EditText editText = this.A01;
        if (editText != null) {
            C24750yX.A0C(editText.getText());
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) this.mDialog;
            if (dialogInterfaceC37358Hog != null && (button = dialogInterfaceC37358Hog.A00.A0K) != null) {
                button.setEnabled(!AbstractC29281Ij.A09(r2));
            }
        }
        C0DX.A08(1860111229, iA02);
    }
}
