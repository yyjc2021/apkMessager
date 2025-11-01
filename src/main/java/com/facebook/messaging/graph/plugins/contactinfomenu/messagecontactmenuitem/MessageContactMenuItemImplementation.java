package com.facebook.messaging.graph.plugins.contactinfomenu.messagecontactmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import p000X.C1289265n;
import p000X.C273418w;
import p000X.C33758FvC;
import p000X.FfE;

/* loaded from: classes7.dex */
public final class MessageContactMenuItemImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C33758FvC A03;
    public User A04;

    public final void A00() {
        C33758FvC c33758FvC = this.A03;
        if (c33758FvC == null) {
            ((C1289265n) C273418w.A0D(this.A02)).A04(this.A01, this.A04, "all_connections_list");
            return;
        }
        User user = this.A04;
        FfE ffE = c33758FvC.A00;
        ffE.A00(user, ffE.A05);
    }
}
