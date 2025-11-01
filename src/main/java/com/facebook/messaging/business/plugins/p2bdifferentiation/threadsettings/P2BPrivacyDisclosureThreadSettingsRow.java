package com.facebook.messaging.business.plugins.p2bdifferentiation.threadsettings;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import p000X.A8A;
import p000X.AbstractC119615kT;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.C35533Gtw;
import p000X.C51682Qq;
import p000X.C83383tz;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.FSU;
import p000X.GCM;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes7.dex */
public final class P2BPrivacyDisclosureThreadSettingsRow {
    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C35533Gtw A00(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        boolean z;
        String strA0v;
        EnumC34131dQ enumC34131dQ;
        boolean zA1a = AbstractC22361AkM.A1a(fbUserSession, context, c0x0);
        AbstractC272018e.A05(147700);
        String string = null;
        if (!C18N.A1X(C1CO.A08(), 36322624322620598L)) {
            z = false;
            if (AbstractC119615kT.A01(false)) {
                z = true;
                strA0v = AbstractC22353AkE.A0v(context, 2132019540);
                string = context.getString(2132019539);
                enumC34131dQ = EnumC34131dQ.A4P;
            } else {
                strA0v = C18N.A0t(context, 2132034270);
                enumC34131dQ = EnumC34131dQ.A6m;
            }
        }
        GCM gcm = new GCM(z ? EnumC34141dR.A1r : EnumC34141dR.A3D, null);
        C273418w c273418wA00 = C273318u.A00(67857);
        GS9 gs9A00 = GS9.A00();
        gs9A00.A05(strA0v);
        gs9A00.A02 = FND.A1y;
        GS9.A03(gs9A00, P2BPrivacyDisclosureThreadSettingsRow.class);
        gs9A00.A0D = string;
        gs9A00.A04 = gcm;
        gs9A00.A05 = new GL2(null, null, enumC34131dQ, null, null);
        gs9A00.A0G = zA1a;
        return C35533Gtw.A00(new A8A(0, context, c0x0, fbUserSession, c273418wA00), gs9A00);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, User user, C33901cz c33901cz) {
        AbstractC93764aE.A0j(1, c33901cz, threadKey, fbUserSession);
        if (user != null && user.A0D()) {
            C272118f.A01(68133);
            boolean zA01 = C51682Qq.A01(C18O.A0g(threadKey));
            C271918d c271918dA00 = C271918d.A00(100073);
            if (!zA01 || ((C83383tz) c271918dA00.get()).A02) {
                AbstractC272018e.A05(147700);
                if (AbstractC119615kT.A01(false)) {
                    return true;
                }
                FSU fsu = (FSU) c33901cz.A01(FSU.class);
                if (fsu != null && !fsu.A00) {
                    return C18N.A1X(C1CO.A08(), 36317702289502996L);
                }
            }
        }
        return false;
    }
}
