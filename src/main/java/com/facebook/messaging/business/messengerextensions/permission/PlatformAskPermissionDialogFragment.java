package com.facebook.messaging.business.messengerextensions.permission;

import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC165617oR;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC44812L6r;
import p000X.AbstractC48312Ay;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C47754Mnd;
import p000X.C49149NhZ;
import p000X.C49150Nha;
import p000X.ECG;
import p000X.MXC;
import p000X.ViewOnClickListenerC48816NbT;

/* loaded from: classes9.dex */
public final class PlatformAskPermissionDialogFragment extends AbstractC48312Ay implements CallerContextable {
    public static final CallerContext A08 = CallerContext.A06(PlatformAskPermissionDialogFragment.class);
    public FbUserSession A00;
    public BrowserLiteJSBridgeCall A01;
    public C49150Nha A02;
    public C49149NhZ A03;
    public C47754Mnd A04;
    public MXC A05;
    public String A06;
    public String A07;

    public static final void A06(TextView textView, String str) {
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        Window window2 = dialogA0y.getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.windowAnimations = C01942._name_removed__res_0x7f1f0719;
        }
        return dialogA0y;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1051723426);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        this.A05 = (MXC) AbstractC165617oR.A0l(this, 131520);
        this.A03 = (C49149NhZ) C272118f.A01(131519);
        this.A02 = (C49150Nha) AbstractC272018e.A05(131535);
        C0DX.A08(-936759265, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-397065257);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0652, viewGroup, false);
        C0DX.A08(-1582426426, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string = bundle2.getString("profile_image_uri_string");
        FbDraweeView fbDraweeView = (FbDraweeView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0159);
        if (string == null || string.length() == 0) {
            fbDraweeView.setVisibility(8);
        } else {
            fbDraweeView.setVisibility(0);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(string);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            fbDraweeView.A08(uriA04, A08);
        }
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b015a);
        C24750yX.A0K(viewA07, "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView");
        A06((TextView) viewA07, bundle2.getString("title"));
        View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0158);
        C24750yX.A0K(viewA072, "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView");
        A06((TextView) viewA072, bundle2.getString("description"));
        ThreadKey threadKeyA0T = ECG.A0T(bundle2.getString(C18M.A00(114)));
        if (threadKeyA0T == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A07 = C18O.A0g(threadKeyA0T);
        this.A06 = bundle2.getString("page_id");
        TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0157);
        A06(textViewA0G, bundle2.getString(AbstractC22351AkC.A00(22)));
        ViewOnClickListenerC48816NbT.A00(textViewA0G, bundle2, this, 17);
        TextView textViewA0G2 = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0156);
        A06(textViewA0G2, bundle2.getString(AbstractC76793hO.A00(56)));
        ViewOnClickListenerC48816NbT.A00(textViewA0G2, bundle2, this, 18);
        this.A01 = (BrowserLiteJSBridgeCall) bundle2.getParcelable("js_bridge_call");
    }
}
