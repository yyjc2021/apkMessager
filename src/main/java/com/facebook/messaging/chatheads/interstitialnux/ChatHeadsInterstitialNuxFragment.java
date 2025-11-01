package com.facebook.messaging.chatheads.interstitialnux;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C24N;
import p000X.C26776CjN;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30605EVv;
import p000X.C33911Fy0;
import p000X.C6F;
import p000X.L77;

/* loaded from: classes6.dex */
public final class ChatHeadsInterstitialNuxFragment extends FullScreenDialogFragment {
    public Dialog A00;
    public C33911Fy0 A01;
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03 = C273518x.A00(65777);
    public final C273418w A04 = AbstractC22354AkF.A09();

    public static final void A06(ChatHeadsInterstitialNuxFragment chatHeadsInterstitialNuxFragment) {
        if (((L77) C273418w.A0D(chatHeadsInterstitialNuxFragment.A03)).A0B()) {
            AbstractC22359AkK.A1Q(C273418w.A0A(chatHeadsInterstitialNuxFragment.A02), C24N.A09);
            C33911Fy0 c33911Fy0 = chatHeadsInterstitialNuxFragment.A01;
            if (c33911Fy0 != null) {
                C30605EVv.A03(c33911Fy0.A00);
            }
        }
        chatHeadsInterstitialNuxFragment.A10();
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = C01942._name_removed__res_0x7f1f00fb;
        }
        this.A00 = dialogA0y;
        return dialogA0y;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        A06(this);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(193430891);
        super.onCreate(bundle);
        C0DX.A08(1728562678, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(311837423);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0113, viewGroup, false);
        C0DX.A08(-1582410559, iA02);
        return viewInflate;
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C6F c6f = new C6F();
        Dialog dialog = this.A00;
        if (dialog != null) {
            c6f.A00 = dialog.getWindow();
        }
        c6f.A02 = new C26776CjN(this);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0O(c6f, R.id._name_removed__res_0x7f0b0bd5);
        c0a7A0L.A06();
    }
}
