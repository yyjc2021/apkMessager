package com.facebook.messaging.capability.thread.plugins.core.disablecontextbanner;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC272018e;
import p000X.C182528iT;
import p000X.C182538iU;
import p000X.C182548iV;
import p000X.C18P;
import p000X.C1C7;
import p000X.C272118f;
import p000X.C34331dm;
import p000X.C34441dx;

/* loaded from: classes5.dex */
public abstract class DisableContextBannerCapabilityComputation {
    public static final void A00(FbUserSession fbUserSession, C34441dx c34441dx) {
        C18P.A1I(c34441dx, fbUserSession);
        AbstractC272018e.A05(68495);
        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 46)) {
            c34441dx.A00(47);
            C182528iT c182528iT = (C182528iT) C1C7.A05(fbUserSession, 67224);
            C182538iU c182538iU = c182528iT.A01;
            if (c182538iU != null) {
                c182538iU.A00();
            }
            C182548iV c182548iV = c182528iT.A00;
            if (c182548iV != null) {
                c182548iV.A01();
            }
        }
    }
}
