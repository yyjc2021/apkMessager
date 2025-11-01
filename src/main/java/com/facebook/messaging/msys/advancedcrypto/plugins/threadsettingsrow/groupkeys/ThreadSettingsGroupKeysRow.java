package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.groupkeys;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44811L6q;
import p000X.C0RG;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GE9;

/* loaded from: classes9.dex */
public final class ThreadSettingsGroupKeysRow {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public final C31788EtO A00() {
        String string;
        String string2;
        boolean zA02 = ((GE9) AbstractC29061Hl.A06(this.A01, 81932)).A02(this.A02);
        Context context = this.A00;
        if (zA02) {
            string = context.getString(2132022292);
            string2 = context.getString(2132022290);
        } else {
            string = context.getString(2132022291);
            string2 = null;
        }
        C2ZU c2zuA0O = AbstractC44811L6q.A0O(EnumC34131dQ.A4n);
        return new C31788EtO(FND.A06, c2zuA0O, ECF.A12(), C0RG.A00, "advanced_crypto_group_keys_row", string, string2, null, false);
    }
}
