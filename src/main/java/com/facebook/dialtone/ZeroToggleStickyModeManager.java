package com.facebook.dialtone;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.common.ZeroToken;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C1O2;
import p000X.C271818c;
import p000X.InterfaceC879347t;
import p000X.KUD;

/* loaded from: classes4.dex */
public final class ZeroToggleStickyModeManager implements InterfaceC879347t {
    public final C0M4 A00 = new C271818c(98397);
    public final C0M4 A02 = new C271818c(16691);
    public final C0M4 A01 = new C271818c(16702);

    @NeverInline
    public ZeroToggleStickyModeManager() {
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
        Activity activityA0C = AbstractC93754aD.A0C(this.A00);
        if (activityA0C == null || !AbstractC93734aB.A0t(this.A02).A05("switch_to_dialtone_mode")) {
            return;
        }
        activityA0C.runOnUiThread(new KUD(fbUserSession, this));
    }
}
