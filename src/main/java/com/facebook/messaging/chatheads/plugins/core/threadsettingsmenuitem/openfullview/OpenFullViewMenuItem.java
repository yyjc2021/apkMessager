package com.facebook.messaging.chatheads.plugins.core.threadsettingsmenuitem.openfullview;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.C122035or;
import p000X.C15450fI;
import p000X.C273418w;
import p000X.C32857FdU;
import p000X.C35707Gza;
import p000X.ECI;
import p000X.FND;
import p000X.GCL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class OpenFullViewMenuItem {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadSummary A04;

    public final GCL A00() {
        C273418w.A0G(((C32857FdU) C273418w.A0D(this.A03)).A01);
        return new GCL(FND.A1q, 2132025686);
    }

    public final void A01() {
        String strLocaleSafe;
        Uri uriA09;
        ThreadKey threadKeyA0O = ECI.A0O(this.A04);
        String string = null;
        if (threadKeyA0O == null) {
            C273418w.A0G(this.A02);
            strLocaleSafe = "fb-messenger://threads";
        } else {
            if (!ThreadKey.A0m(threadKeyA0O) && !ThreadKey.A0o(threadKeyA0O) && !ThreadKey.A0b(threadKeyA0O)) {
                boolean zA0q = ThreadKey.A0q(threadKeyA0O);
                C122035or c122035or = (C122035or) C273418w.A0D(this.A02);
                if (zA0q) {
                    uriA09 = c122035or.A0A(AbstractC93734aB.A15(threadKeyA0O));
                } else {
                    uriA09 = c122035or.A09(threadKeyA0O);
                    string = threadKeyA0O.toString();
                }
                C35707Gza c35707Gza = new C35707Gza();
                c35707Gza.A00 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                new C15450fI(c35707Gza).Bd4(this.A00, uriA09);
            }
            C273418w.A0G(this.A02);
            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(342), Long.toString(threadKeyA0O.A04));
        }
        uriA09 = AbstractC93734aB.A0H(strLocaleSafe);
        C35707Gza c35707Gza2 = new C35707Gza();
        c35707Gza2.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new C15450fI(c35707Gza2).Bd4(this.A00, uriA09);
    }
}
