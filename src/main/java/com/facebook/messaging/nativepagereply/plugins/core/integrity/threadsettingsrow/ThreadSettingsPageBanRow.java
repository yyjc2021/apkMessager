package com.facebook.messaging.nativepagereply.plugins.core.integrity.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC272018e;
import p000X.AbstractC33212Flo;
import p000X.AbstractC93744aC;
import p000X.C0X0;
import p000X.C137956dC;
import p000X.C272118f;
import p000X.C2MA;
import p000X.C34424GQq;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC34488GaM;

/* loaded from: classes7.dex */
public final class ThreadSettingsPageBanRow {
    public final C34424GQq A00;
    public final C137956dC A01 = (C137956dC) AbstractC272018e.A05(49370);

    public ThreadSettingsPageBanRow(Context context) {
        this.A00 = (C34424GQq) AbstractC272018e.A07(context, 99573);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35533Gtw A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        int i;
        Object objA01 = C272118f.A01(100600);
        GS9 gs9A00 = GS9.A00();
        boolean zA1X = AbstractC93744aC.A1X(user.A02(), C2MA.NOT_BLOCKED);
        if (!AbstractC33212Flo.A00(threadSummary, user)) {
            i = zA1X ? 2132034485 : 2132034317;
        }
        GS9.A01(context, gs9A00, i);
        gs9A00.A02 = FND.A0S;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A16, null, null);
        gs9A00.A00 = -1859571845L;
        return C35533Gtw.A00(new ViewOnClickListenerC34488GaM(1, this, objA01, fbUserSession, threadSummary, c0x0, user), gs9A00);
    }
}
