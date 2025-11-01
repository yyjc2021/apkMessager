package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C27428Cuv;
import p000X.MFG;
import p000X.NEZ;
import p000X.ORK;
import p000X.ORL;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC22584Ao3;

/* loaded from: classes9.dex */
public abstract class AuthFragmentLogoViewGroup extends AuthFragmentViewGroup {
    public static final String HELP_URL = "orca:authparam:help_url";
    public static final String HIDE_LOGO_ON_SMALL_DISPLAYS = "orca:authparam:hide_logo";
    public static final String LAYOUT_RESOURCE = "orca:authparam:layout_resource";
    public static final int LOGIN_GROUP_ANIM_DELAY_MS = 375;
    public static final int LOGIN_GROUP_ANIM_DURATION_MS = 125;
    public static final String LOGO1_RESOURCE = "orca:authparam:logo1";
    public static final String LOGO2_RESOURCE = "orca:authparam:logo2";
    public static final int SLIDE_ANIM_DELAY_MS = 200;
    public static final int SLIDE_ANIM_DURATION_MS = 500;
    public static final String SPLASH_LOGO1_RESOURCE = "orca:authparam:spash_logo1";
    public static final String SPLASH_LOGO2_RESOURCE = "orca:authparam:spash_logo2";
    public static final String SPLASH_TRANSITION = "orca:authparam:splash_transition";
    public final View mBottomGroup;
    public C27428Cuv mDynamicLayoutUtil;
    public final int mEnterTransitionAnimation;
    public final int mExitTransitionAnimation;
    public final ImageButton mHelpButton;
    public final boolean mHideLogoOnSmallDisplays;
    public final ORL mLayoutDelegate;
    public final int mLogo1ResId;
    public final ImageView mLogo1View;
    public final int mLogo2ResId;
    public final ImageView mLogo2View;
    public final View mLogoGroup;
    public final View mMainGroup;
    public final int mPopEnterTransitionAnimation;
    public final int mPopExitTransitionAnimation;
    public final View mRootGroup;
    public final View mSplashGroup;
    public int mSplashLogo1ResId;
    public final ImageView mSplashLogo1View;
    public int mSplashLogo2ResId;
    public final ImageView mSplashLogo2View;

    public AuthFragmentLogoViewGroup(Context context, ORK ork) {
        super(context, ork);
        throw C0RU.createAndThrow();
    }

    public static Bundle createParameterBundle(int i, int i2, int i3, boolean z) {
        return createParameterBundle(i, i2, i3, 0, 0, MFG.NONE, 0, 0, 0, 0, z, null);
    }

    private boolean isLegacyLayout() {
        View[] viewArr = {this.mSplashGroup, this.mSplashLogo1View, this.mSplashLogo2View, this.mRootGroup, this.mMainGroup, this.mBottomGroup, this.mLogoGroup, this.mHelpButton};
        int i = 0;
        while (viewArr[i] != null) {
            i++;
            if (i >= 8) {
                return false;
            }
        }
        return true;
    }

    private void setupViewSizeBasedVisibility() {
        if (this.mHideLogoOnSmallDisplays) {
            C27428Cuv c27428Cuv = this.mDynamicLayoutUtil;
            View rootView = getRootView();
            rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(1, rootView, c27428Cuv, ImmutableList.m411of((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b0cfe))));
            this.mDynamicLayoutUtil.A00(getRootView(), ImmutableList.m411of((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b1707)), ImmutableList.m411of((Object) Integer.valueOf(C01882._name_removed__res_0x7f190117)), ImmutableList.m411of((Object) Integer.valueOf(C01882._name_removed__res_0x7f190147)));
        }
    }

    public abstract int getDefaultLayoutResource();

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C0DX.A06(1800606462);
        super.onAttachedToWindow();
        throw AnonymousClass001.A0R("onAttachedToWindow");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        throw AnonymousClass001.A0R("onConfigurationChanged");
    }

    public void onHelpClick() {
        getArguments();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.auth.login.p006ui.AuthFragmentViewGroup
    public void setCustomAnimations(NEZ nez) {
        nez.A01(this.mEnterTransitionAnimation, this.mExitTransitionAnimation, this.mPopEnterTransitionAnimation, this.mPopExitTransitionAnimation);
    }

    public static Bundle createParameterBundle(int i, int i2, int i3) {
        return createParameterBundle(i, i2, i3, 0, 0, MFG.NONE, null);
    }

    public static Bundle createParameterBundle(int i, int i2, int i3, int i4, int i5, MFG mfg, int i6, int i7, int i8, int i9, boolean z, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(LAYOUT_RESOURCE, i);
        bundleA0G.putInt(LOGO1_RESOURCE, i2);
        bundleA0G.putInt(LOGO2_RESOURCE, i3);
        bundleA0G.putInt(SPLASH_LOGO1_RESOURCE, i4);
        bundleA0G.putInt(SPLASH_LOGO2_RESOURCE, i5);
        bundleA0G.putSerializable(SPLASH_TRANSITION, mfg);
        bundleA0G.putInt("com.facebook.fragment.ENTER_ANIM", i6);
        bundleA0G.putInt("com.facebook.fragment.EXIT_ANIM", i7);
        bundleA0G.putInt("com.facebook.fragment.POP_ENTER_ANIM", i8);
        bundleA0G.putInt("com.facebook.fragment.POP_EXIT_ANIM", i9);
        bundleA0G.putString(HELP_URL, str);
        bundleA0G.putBoolean("orca:authparam:hide_logo", z);
        return bundleA0G;
    }

    public static Bundle createParameterBundle(int i, int i2, int i3, int i4, int i5, MFG mfg, String str) {
        return createParameterBundle(i, i2, i3, i4, i5, mfg, 0, 0, 0, 0, false, str);
    }

    public static Bundle createParameterBundle(int i, int i2, int i3, String str) {
        return createParameterBundle(i, i2, i3, 0, 0, MFG.NONE, str);
    }
}
