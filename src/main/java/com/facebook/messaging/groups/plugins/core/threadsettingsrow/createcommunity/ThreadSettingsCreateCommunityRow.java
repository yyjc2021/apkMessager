package com.facebook.messaging.groups.plugins.core.threadsettingsrow.createcommunity;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC93764aE;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GCM;
import p000X.GL2;
import p000X.GS9;
import p000X.GaD;

/* loaded from: classes7.dex */
public final class ThreadSettingsCreateCommunityRow {
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC93764aE.A13(context, threadKey, fbUserSession);
        GCM gcm = new GCM(EnumC34141dR.A1n, null);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034329);
        gs9A00.A02 = FND.A0s;
        GS9.A03(gs9A00, ThreadSettingsCreateCommunityRow.class);
        gs9A00.A0D = context.getString(2132034330);
        gs9A00.A04 = gcm;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A47, null, null);
        return C35533Gtw.A00(new GaD(8, context, fbUserSession, threadKey), gs9A00);
    }

    public static final boolean A01(FbUserSession fbUserSession, Capabilities capabilities) {
        boolean zA0Q = C24750yX.A0Q(0, capabilities, fbUserSession);
        if (capabilities.A00(251)) {
            C272118f.A01(82554);
            if (C18N.A1X(C1CO.A08(), 36324179100521845L)) {
                return zA0Q;
            }
        }
        return false;
    }
}
