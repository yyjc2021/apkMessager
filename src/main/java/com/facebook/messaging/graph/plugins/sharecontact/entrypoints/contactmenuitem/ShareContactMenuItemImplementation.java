package com.facebook.messaging.graph.plugins.sharecontact.entrypoints.contactmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import p000X.AbstractC165637oT;
import p000X.C0RG;
import p000X.C273318u;
import p000X.C273418w;
import p000X.GBI;
import p000X.GK1;

/* loaded from: classes7.dex */
public final class ShareContactMenuItemImplementation {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;
    public final GBI A03;
    public final User A04;

    public ShareContactMenuItemImplementation(Context context, FbUserSession fbUserSession, GBI gbi, User user) {
        AbstractC165637oT.A1P(context, user, fbUserSession);
        this.A01 = context;
        this.A04 = user;
        this.A03 = gbi;
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(98359);
    }

    public final void A00() {
        GBI gbi = this.A03;
        if (gbi != null) {
            gbi.A00(C0RG.A01);
        }
        ((GK1) C273418w.A0D(this.A00)).A01(this.A01, this.A02, this.A04, null);
    }
}
