package com.facebook.messaging.graph.plugins.contactinfomenu.viewprofilecontactmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C273418w;
import p000X.C8VI;
import p000X.GBI;

/* loaded from: classes7.dex */
public final class ViewProfileContactMenuItemImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public GBI A04;
    public User A05;

    public final void A00() {
        ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "contact_management_bottom_sheet_view_profile", "button", true);
        GBI gbi = this.A04;
        if (gbi != null) {
            gbi.A00(C0RG.A00);
        }
        C8VI c8vi = (C8VI) C273418w.A0D(this.A03);
        FbUserSession fbUserSession = this.A02;
        c8vi.A03(this.A00, this.A01, fbUserSession, null, this.A05, contextualProfileLoggingData);
    }
}
