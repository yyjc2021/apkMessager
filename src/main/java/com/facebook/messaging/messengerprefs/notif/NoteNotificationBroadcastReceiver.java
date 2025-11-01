package com.facebook.messaging.messengerprefs.notif;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93764aE;
import p000X.C0LS;
import p000X.C0NL;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C32888Fe2;

/* loaded from: classes7.dex */
public final class NoteNotificationBroadcastReceiver extends C0LS {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        C18O.A1K(context, 0, intent);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        if (C24750yX.areEqual(intent.getAction(), "com.facebook.messaging.messengerprefs.notif.ACTION_MUTE_NOTE_NOTIFICATION")) {
            ((C32888Fe2) AbstractC29061Hl.A06(fbUserSessionA08, 99076)).A00(false);
        }
    }
}
