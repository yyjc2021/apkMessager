package com.facebook.messaging.wellbeing.plugins.core.privacysettings;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AEK;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.TRw;

/* loaded from: classes11.dex */
public final class PrivacySettingsMessageRow {
    public FbUserSession A00;
    public C273418w A01;

    public final C27602CyP A00(Context context) throws Resources.NotFoundException {
        C24750yX.A0G(context, 0);
        String strA0t = C18N.A0t(context, 2132031393);
        C273418w.A0G(this.A01);
        String string = context.getResources().getString(2132031394);
        C24750yX.A0C(string);
        return C34350GJk.A00(TRw.A00(context), new AEK(context, this, 4), string, strA0t, "message_delivery");
    }
}
