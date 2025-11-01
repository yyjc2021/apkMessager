package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.os.Bundle;
import p000X.C0RU;
import p000X.HTS;
import p000X.NEZ;
import p000X.ORK;

/* loaded from: classes9.dex */
public abstract class AuthFragmentViewGroup extends HTS {
    public final ORK control;
    public final int mEnterTransitionAnimation;
    public final int mExitTransitionAnimation;
    public final int mPopEnterTransitionAnimation;
    public final int mPopExitTransitionAnimation;

    public AuthFragmentViewGroup(Context context, ORK ork) {
        super(context);
        this.control = ork;
        getArguments();
        throw C0RU.createAndThrow();
    }

    public Bundle getArguments() {
        ((AuthFragmentBase) this.control).A1b();
        throw C0RU.createAndThrow();
    }

    public int getResourceArgument(String str, int i) {
        getArguments();
        throw C0RU.createAndThrow();
    }

    public void setCustomAnimations(NEZ nez) {
        nez.A01(this.mEnterTransitionAnimation, this.mExitTransitionAnimation, this.mPopEnterTransitionAnimation, this.mPopExitTransitionAnimation);
    }
}
