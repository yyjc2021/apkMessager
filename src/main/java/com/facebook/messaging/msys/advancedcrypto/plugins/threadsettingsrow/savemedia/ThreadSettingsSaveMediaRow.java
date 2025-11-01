package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.savemedia;

import android.content.Context;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.limitsharing.LimitSharingMetadata;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2PF;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.K09;

/* loaded from: classes7.dex */
public final class ThreadSettingsSaveMediaRow {
    public static final C35533Gtw A00(Context context, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 1);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034463);
        gs9A00.A02 = FND.A2I;
        GS9.A03(gs9A00, ThreadSettingsSaveMediaRow.class);
        GS9.A02(EnumC34141dR.A1L, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A2q, null, null);
        return C35533Gtw.A00(new K09(threadSummary, MinidumpReader.MODULE_FULL_SIZE), gs9A00);
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        AbstractC93754aD.A1K(context, fbUserSession);
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (!threadKey.A15()) {
            return false;
        }
        if (threadKey.A11()) {
            C272118f.A01(100108);
            if (!C2PF.A00(fbUserSession, threadSummary)) {
                return false;
            }
        }
        LimitSharingMetadata limitSharingMetadata = (LimitSharingMetadata) threadSummary.B06().A00(LimitSharingMetadata.A01);
        return (limitSharingMetadata != null && limitSharingMetadata.A00 && C18N.A1X(C1CO.A08(), 36325484770384419L)) ? false : true;
    }
}
