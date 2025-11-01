package com.facebook.earlyfetch;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C271818c;

/* loaded from: classes7.dex */
public class EarlyFetchController {
    public Intent A00;
    public final Context A02 = FbInjector.A00();
    public final C0M4 A01 = C271818c.A00(131430);

    private void A00(Intent intent) {
        int intExtra;
        if (C18N.A1X(C1CO.A03(), 72339223639884118L)) {
            return;
        }
        String strA00 = C18M.A00(2155);
        if (!intent.hasExtra(strA00) || (intExtra = intent.getIntExtra(strA00, -1)) < 0 || intExtra > 1224 || intExtra == 248) {
            return;
        }
        C18O.A0C().A04(intent.getExtras());
        this.A01.get();
    }

    public void onBeforeStartActivity(Intent intent) {
        AbstractC93764aE.A0i();
        A00(intent);
        this.A00 = intent;
    }

    public void onStartActivity(FbUserSession fbUserSession, Intent intent) {
        if (this.A00 != intent) {
            A00(intent);
        }
        this.A00 = null;
    }
}
