package com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.persistentnavigationcomposerlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.InterfaceC161457h9;

/* loaded from: classes4.dex */
public final class PersistentNavigationComposerLifecycleImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final InterfaceC161457h9 A03;
    public final Context A04;

    public PersistentNavigationComposerLifecycleImplementation(Context context, FbUserSession fbUserSession, InterfaceC161457h9 interfaceC161457h9) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC161457h9, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A04 = context;
        this.A03 = interfaceC161457h9;
        this.A00 = fbUserSession;
        this.A02 = C27791Ba.A00(context, 67839);
        this.A01 = C273518x.A00(16424);
    }
}
