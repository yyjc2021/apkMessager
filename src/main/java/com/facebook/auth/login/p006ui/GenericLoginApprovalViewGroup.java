package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC22359AkK;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C27428Cuv;
import p000X.C34820Gfu;
import p000X.C45212LZw;
import p000X.C79183m8;
import p000X.ECF;
import p000X.InterfaceC50577Oas;
import p000X.O75;
import p000X.OER;
import p000X.ViewOnClickListenerC48816NbT;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC22584Ao3;

/* loaded from: classes9.dex */
public class GenericLoginApprovalViewGroup extends AuthFragmentViewGroup {
    public static final String HIDE_LOGO_ON_SMALL_DISPLAYS = "orca:authparam:hide_logo";
    public static final String LAYOUT_RESOURCE = "orca:authparam:login_approval_layout";
    public static final long RESEND_CODE_BUTTON_ENABLED_DELAY_IN_MS = 60000;
    public static final String RESEND_CODE_STUB_ID = "orca:authparam:resend_code_stub_id";
    public InputMethodManager inputMethodManager;
    public final View loginButton;
    public C0M4 mAndroidThreadUtil;
    public C27428Cuv mDynamicLayoutUtil;
    public Runnable mEnableResendCodeButtonRunnable;
    public final boolean mHideLogoOnSmallDisplays;
    public View mResendCodeButton;
    public final TextView passwordText;

    public GenericLoginApprovalViewGroup(Context context, InterfaceC50577Oas interfaceC50577Oas) {
        super(context, interfaceC50577Oas);
        throw C0RU.createAndThrow();
    }

    public void afterResendCodeError(FbUserSession fbUserSession, ServiceException serviceException, Context context) {
        String string;
        String str;
        boolean z = serviceException.getCause() instanceof C79183m8;
        Throwable cause = serviceException.getCause();
        if (z) {
            ApiErrorResult apiErrorResult = ((C79183m8) cause).result;
            str = apiErrorResult.mErrorUserTitle;
            string = apiErrorResult.A04();
        } else {
            Preconditions.checkNotNull(cause);
            string = cause.toString();
            str = "";
        }
        ECF.A0M(this.mAndroidThreadUtil).A06(new OER(context, this, str, string));
    }

    public void afterResendCodeSuccess(FbUserSession fbUserSession) {
        if (this.mEnableResendCodeButtonRunnable != null) {
            ECF.A0M(this.mAndroidThreadUtil).A08(this.mEnableResendCodeButtonRunnable, 60000L);
        }
    }

    public static Bundle createParameterBundle(int i) {
        return createParameterBundle(i, false, -1);
    }

    public void onLoginClick() {
        if (this.passwordText.getText().toString().length() <= 0) {
            return;
        }
        AbstractC22359AkK.A1A(this, this.inputMethodManager);
        new C34820Gfu(getContext(), 2132024909);
        throw AnonymousClass001.A0R("doLogin");
    }

    private void setupResendButton(FbUserSession fbUserSession, Context context) {
        View view = this.mResendCodeButton;
        if (view != null) {
            view.setEnabled(false);
            this.mEnableResendCodeButtonRunnable = new O75(this);
            ECF.A0M(this.mAndroidThreadUtil).A08(this.mEnableResendCodeButtonRunnable, 60000L);
            ViewOnClickListenerC48816NbT.A00(this.mResendCodeButton, this, new C45212LZw(context, this, fbUserSession), 1);
        }
    }

    private void setupViewSizeBasedVisibility() {
        if (this.mHideLogoOnSmallDisplays) {
            C27428Cuv c27428Cuv = this.mDynamicLayoutUtil;
            View rootView = getRootView();
            rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(1, rootView, c27428Cuv, ImmutableList.m411of((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b0cfe))));
            this.mDynamicLayoutUtil.A00(getRootView(), ImmutableList.m412of((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b1707), (Object) Integer.valueOf(R.id._name_removed__res_0x7f0b068d)), ImmutableList.m412of((Object) Integer.valueOf(C01882._name_removed__res_0x7f190117), (Object) Integer.valueOf(C01882._name_removed__res_0x7f1900af)), ImmutableList.m412of((Object) Integer.valueOf(C01882._name_removed__res_0x7f19014a), (Object) Integer.valueOf(C01882._name_removed__res_0x7f1900b0)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-953559593);
        ECF.A0M(this.mAndroidThreadUtil).A05(this.mEnableResendCodeButtonRunnable);
        super.onDetachedFromWindow();
        C0DX.A0C(-1973991899, iA06);
    }

    public static Bundle createParameterBundle(int i, boolean z, int i2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(LAYOUT_RESOURCE, i);
        bundleA0G.putBoolean("orca:authparam:hide_logo", z);
        bundleA0G.putInt(RESEND_CODE_STUB_ID, i2);
        return bundleA0G;
    }

    public static Bundle createParameterBundle(int i, boolean z) {
        return createParameterBundle(i, z, -1);
    }
}
