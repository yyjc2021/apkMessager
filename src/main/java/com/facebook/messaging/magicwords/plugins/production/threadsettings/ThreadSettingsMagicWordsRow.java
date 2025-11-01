package com.facebook.messaging.magicwords.plugins.production.threadsettings;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;
import p000X.A7l;
import p000X.AbstractC069208n;
import p000X.C08O;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes9.dex */
public final class ThreadSettingsMagicWordsRow {
    public final FbUserSession A00;
    public final C273418w A01;
    public final long A02;

    public ThreadSettingsMagicWordsRow(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = fbUserSession;
        Map map = C08O.A03;
        this.A02 = C18P.A06(AbstractC069208n.A01(ThreadSettingsMagicWordsRow.class));
        this.A01 = C273318u.A00(69163);
    }

    public final C35533Gtw A00(Context context, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 0);
        if (threadSummary == null) {
            throw C18N.A0j();
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034406);
        GS9 gs9A04 = gs9A00.A04(FND.A1W);
        gs9A04.A00 = this.A02;
        GS9.A02(EnumC34141dR.A29, null, gs9A04);
        gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A4r, null, null);
        return C35533Gtw.A00(new A7l(this, threadSummary, 8), gs9A04);
    }
}
