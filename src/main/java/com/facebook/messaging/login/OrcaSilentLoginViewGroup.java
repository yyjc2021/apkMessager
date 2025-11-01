package com.facebook.messaging.login;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.login.p006ui.AuthFragmentViewGroup;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C47208MeH;
import p000X.ORK;

/* loaded from: classes9.dex */
public final class OrcaSilentLoginViewGroup extends AuthFragmentViewGroup {
    public static final C47208MeH Companion = new C47208MeH();
    public static final String LAYOUT_RESOURCE = "orca:authparam:silent_login_layout";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrcaSilentLoginViewGroup(Context context, ORK ork) {
        super(context, ork);
        C18P.A1I(context, ork);
        throw C0RU.createAndThrow();
    }

    public static final Bundle createParameterBundle(int i) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(LAYOUT_RESOURCE, i);
        return bundleA0G;
    }
}
