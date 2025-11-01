package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.exportchat;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes7.dex */
public final class ThreadSettingsExportChatRow {
    public static final C35533Gtw A00(Context context) {
        C24750yX.A0G(context, 0);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034360);
        gs9A00.A02 = FND.A12;
        GS9.A03(gs9A00, ThreadSettingsExportChatRow.class);
        GS9.A02(EnumC34141dR.A1L, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A2q, null, null);
        return new C35533Gtw(gs9A00);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKey;
        return C18N.A1X(C1CO.A0B(fbUserSession, 1), 36325072452999247L) && threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A12();
    }
}
