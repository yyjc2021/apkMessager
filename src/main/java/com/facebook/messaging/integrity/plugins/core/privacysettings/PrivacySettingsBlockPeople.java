package com.facebook.messaging.integrity.plugins.core.privacysettings;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.EOB;
import p000X.FKW;
import p000X.Gv5;
import p000X.TRw;

/* loaded from: classes7.dex */
public final class PrivacySettingsBlockPeople {
    public Context A00;
    public FbUserSession A01;

    public final C27602CyP A00() {
        AbstractC272018e.A05(99787);
        AbstractC272018e.A05(82966);
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 0);
        EOB eob = new EOB(context, fbUserSession, FKW.A02);
        eob.ABu();
        return C34350GJk.A00(TRw.A00(context), Gv5.A03(eob, 27), C18N.A0t(context, 2132030681), context.getString(2132030975), "blocked_accounts");
    }
}
