package com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockgroupmember;

import android.content.Context;
import p000X.AbstractC44811L6q;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.FND;

/* loaded from: classes9.dex */
public final class ThreadSettingsGroupBlockMemberRow {
    public final Context A00;

    public ThreadSettingsGroupBlockMemberRow(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public final C31788EtO A00() {
        C2ZU c2zuA0O = AbstractC44811L6q.A0O(EnumC34131dQ.A58);
        String strA0t = C18N.A0t(this.A00, 2132034318);
        return new C31788EtO(FND.A18, c2zuA0O, ECF.A12(), C0RG.A00, "group_block_member_row", strA0t, null, null, false);
    }
}
