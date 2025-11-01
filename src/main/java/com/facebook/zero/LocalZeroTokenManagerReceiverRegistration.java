package com.facebook.zero;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C18M;
import p000X.C271818c;
import p000X.C41771sF;
import p000X.C59282m8;
import p000X.L7A;

/* loaded from: classes4.dex */
public final class LocalZeroTokenManagerReceiverRegistration extends L7A {
    public boolean A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public LocalZeroTokenManagerReceiverRegistration() {
        super(new C271818c(9), new C271818c(16702));
        this.A02 = new C271818c(65725);
        this.A01 = new C271818c(16702);
        this.A03 = new C271818c(16860);
        this.A00 = false;
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        C41771sF c41771sF = (C41771sF) obj;
        if (intent != null) {
            String action = intent.getAction();
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            if ("com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED".equals(action)) {
                if (!AbstractC93734aB.A0O(this.A02).A0I()) {
                    ((C59282m8) this.A03.get()).A01(fbUserSessionA0N, "network_changed_in_foreground");
                    return;
                } else {
                    synchronized (this) {
                        this.A00 = true;
                    }
                    return;
                }
            }
            if (C18M.A00(21).equals(action)) {
                String stringExtra = intent.getStringExtra(AbstractC36434HSp.A00(10));
                if (stringExtra == null) {
                    stringExtra = C18M.A00(2199);
                }
                c41771sF.A0K(fbUserSessionA0N, stringExtra);
            }
        }
    }
}
