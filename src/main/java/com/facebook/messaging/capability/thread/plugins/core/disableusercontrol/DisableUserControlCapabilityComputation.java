package com.facebook.messaging.capability.thread.plugins.core.disableusercontrol;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C179818cm;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C2MA;
import p000X.C33901cz;
import p000X.C34331dm;
import p000X.C34441dx;

/* loaded from: classes11.dex */
public abstract class DisableUserControlCapabilityComputation {
    public static final void A00(FbUserSession fbUserSession, User user, C34441dx c34441dx, C33901cz c33901cz) {
        AbstractC93754aD.A1K(fbUserSession, c34441dx);
        C271918d c271918dA00 = C271918d.A00(68495);
        if (user != null && user.A0D() && !user.A1k && user.A0z != C0RG.A00 && user.A02() == C2MA.NOT_BLOCKED) {
            c271918dA00.get();
            if (!((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 47)) {
                if (c33901cz == null || c33901cz.A01(C179818cm.class) == null) {
                    return;
                }
                C24750yX.A0F(c33901cz.A01(C179818cm.class));
                return;
            }
        }
        c34441dx.A00(49);
    }
}
