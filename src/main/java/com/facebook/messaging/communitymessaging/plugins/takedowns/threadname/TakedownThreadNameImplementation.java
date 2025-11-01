package com.facebook.messaging.communitymessaging.plugins.takedowns.threadname;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC68793Dc;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2TG;
import p000X.C2TH;
import p000X.C53022Yc;

/* loaded from: classes2.dex */
public final class TakedownThreadNameImplementation {
    public final Context A00;

    public TakedownThreadNameImplementation(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public final C53022Yc A00(ThreadSummary threadSummary) {
        Context context;
        int i;
        C24750yX.A0G(threadSummary, 0);
        C2TG c2tg = (C2TG) C2TG.A00.get(threadSummary.A1T);
        if (ThreadKey.A0a(threadSummary.A0i)) {
            if (c2tg == null) {
                return null;
            }
            AbstractC68793Dc abstractC68793Dc = AbstractC68793Dc.$redex_init_class;
            int iOrdinal = c2tg.ordinal();
            if (iOrdinal == 2) {
                context = this.A00;
                i = 2132019973;
            } else {
                if (iOrdinal != 0) {
                    return null;
                }
                context = this.A00;
                i = 2132020038;
            }
        } else {
            if (!C2TH.A04(threadSummary) || c2tg == null) {
                return null;
            }
            AbstractC68793Dc abstractC68793Dc2 = AbstractC68793Dc.$redex_init_class;
            int iOrdinal2 = c2tg.ordinal();
            if (iOrdinal2 == 2) {
                context = this.A00;
                i = 2132019865;
            } else {
                if (iOrdinal2 != 0) {
                    return null;
                }
                context = this.A00;
                i = 2132019937;
            }
        }
        return new C53022Yc(C18N.A0t(context, i));
    }
}
