package com.facebook.messaging.search.messages.plugins.core.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2TH;
import p000X.C35533Gtw;
import p000X.DFH;
import p000X.ECI;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes9.dex */
public final class ThreadSettingsSearchInConversationRow {
    public static final C35533Gtw A00(Context context, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 0);
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, C2TH.A04(threadSummary) ? 2132026044 : 2132026046);
        GS9 gs9A04 = gs9A00.A04(FND.A2J);
        GS9.A03(gs9A04, ThreadSettingsSearchInConversationRow.class);
        GS9.A02(EnumC34141dR.A2A, null, gs9A04);
        gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A4s, null, null);
        return C35533Gtw.A00(new DFH(threadSummary, 122), gs9A04);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0I(fbUserSession, capabilities);
        C24750yX.A0G(threadKey, 3);
        return (threadSummary == null || !capabilities.A00(34) || ECI.A0X(fbUserSession).A02(threadKey)) ? false : true;
    }
}
