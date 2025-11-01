package com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsrow.blockuser;

import android.content.Context;
import com.facebook.user.model.User;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2MA;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.FND;

/* loaded from: classes7.dex */
public final class ThreadSettingsBlockUserRow {
    public final Context A00;
    public final User A01;

    public ThreadSettingsBlockUserRow(Context context, User user) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        if (user == null) {
            throw C18N.A0j();
        }
        this.A01 = user;
    }

    public final C31788EtO A00() {
        C2ZU c2zu = new C2ZU(EnumC34131dQ.A58);
        Context context = this.A00;
        C2MA c2maA02 = this.A01.A02();
        C2MA c2ma = C2MA.NOT_BLOCKED;
        return new C31788EtO(c2maA02 != c2ma ? FND.A2l : FND.A0W, c2zu, ECF.A12(), C0RG.A00, "block_row", C18N.A0t(context, c2maA02 != c2ma ? 2132020758 : 2132020748), null, null, false);
    }
}
