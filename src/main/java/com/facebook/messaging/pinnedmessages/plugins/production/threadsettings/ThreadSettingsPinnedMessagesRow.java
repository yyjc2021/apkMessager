package com.facebook.messaging.pinnedmessages.plugins.production.threadsettings;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C08O;
import p000X.C0RG;
import p000X.C113295Tf;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class ThreadSettingsPinnedMessagesRow {
    public static final long A00;

    static {
        Map map = C08O.A03;
        A00 = C18P.A06(AbstractC069208n.A01(ThreadSettingsPinnedMessagesRow.class));
    }

    public static final C35533Gtw A00(Context context, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n) {
        AbstractC93754aD.A1K(context, interfaceC30127E9n);
        if (threadSummary == null) {
            return null;
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034445);
        gs9A00.A02 = FND.A27;
        gs9A00.A00 = A00;
        GS9.A02(EnumC34141dR.A2t, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A60, null, null);
        return C35533Gtw.A01(gs9A00, interfaceC30127E9n, 113);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0J(capabilities, fbUserSession);
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (((C113295Tf) AbstractC272018e.A05(68055)).A00(threadKeyA0b) == C0RG.A0C || ThreadKey.A0b(threadKeyA0b)) {
            return false;
        }
        return capabilities.A00(106);
    }
}
