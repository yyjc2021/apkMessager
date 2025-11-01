package com.facebook.messaging.aibot.plugins.core.threadsettings.aiupdates;

import android.content.Context;
import p000X.AbstractC44811L6q;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.ECF;
import p000X.EnumC34131dQ;

/* loaded from: classes9.dex */
public final class ThreadSettingsAIUpdatesRow {
    public final Context A00;

    public ThreadSettingsAIUpdatesRow(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public final C31788EtO A00() {
        C2ZU c2zuA0O = AbstractC44811L6q.A0O(EnumC34131dQ.A0I);
        String strA0t = C18N.A0t(this.A00, 2132026760);
        return new C31788EtO(null, c2zuA0O, ECF.A12(), C0RG.A00, "ai_bot_updates_row", strA0t, null, null, false);
    }
}
