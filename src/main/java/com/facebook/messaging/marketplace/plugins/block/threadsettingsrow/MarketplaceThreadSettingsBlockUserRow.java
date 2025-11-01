package com.facebook.messaging.marketplace.plugins.block.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C0X0;
import p000X.C18Q;
import p000X.C30262EFp;
import p000X.C35533Gtw;
import p000X.FND;
import p000X.GS9;
import p000X.ViewOnClickListenerC34486GaJ;

/* loaded from: classes7.dex */
public final class MarketplaceThreadSettingsBlockUserRow {
    public final C35533Gtw A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18Q.A0W(c0x0, context, fbUserSession);
        C30262EFp c30262EFp = new C30262EFp(5);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132020748);
        gs9A00.A02 = FND.A1H;
        gs9A00.A00 = 112833594L;
        return C35533Gtw.A00(new ViewOnClickListenerC34486GaJ(5, fbUserSession, c30262EFp, c0x0, threadSummary, this), gs9A00);
    }
}
