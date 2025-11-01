package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.os.Bundle;
import p000X.C0RU;
import p000X.C18N;
import p000X.ORK;

/* loaded from: classes9.dex */
public class GenericSilentLoginViewGroup extends AuthFragmentViewGroup {
    public static final String LAYOUT_RESOURCE = "layout_resource";

    public GenericSilentLoginViewGroup(Context context, ORK ork) {
        super(context, ork);
        throw C0RU.createAndThrow();
    }

    public static Bundle createParameterBundle(int i) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(LAYOUT_RESOURCE, i);
        return bundleA0G;
    }
}
