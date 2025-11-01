package com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockoverflowmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC272018e;
import p000X.C0X0;
import p000X.C34424GQq;
import p000X.FNA;
import p000X.FND;
import p000X.GCL;

/* loaded from: classes7.dex */
public final class BlockOverflowMenuItemImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ThreadSummary A03;
    public User A04;

    public final GCL A00() {
        int iOrdinal;
        User user = this.A04;
        return new GCL(FND.A0U, (user == null || !((iOrdinal = user.A02().ordinal()) == 2 || iOrdinal == 1)) ? 2132020748 : 2132020758);
    }

    public final void A01() throws NumberFormatException {
        Context context;
        User user = this.A04;
        if (user == null || (context = this.A00) == null) {
            return;
        }
        ((C34424GQq) AbstractC272018e.A07(context, 99573)).A06(this.A01, this.A02, this.A03, FNA.A0e, null, user, false);
    }
}
