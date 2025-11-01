package com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1CO;
import p000X.C273418w;
import p000X.C35533Gtw;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.HPU;
import p000X.ViewOnClickListenerC34509Gah;

/* loaded from: classes7.dex */
public final class IgnoreMessagesThreadSettingsRow {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public HPU A06;

    public static final boolean A00(ThreadSummary threadSummary, Capabilities capabilities) {
        String str;
        return (C18N.A1X(C1CO.A0B(capabilities, 1), 36325325856069902L) || !capabilities.A00(32) || threadSummary == null || (ThreadKey.A0k(threadSummary.A0i) && ((str = threadSummary.A1t) == null || str.length() == 0))) ? false : true;
    }

    public final C35533Gtw A01() {
        int i;
        GS9 gs9A00 = GS9.A00();
        Context context = this.A00;
        ThreadKey threadKey = this.A04;
        if (ECJ.A1K()) {
            i = 2132035559;
        } else {
            boolean zA1L = threadKey.A1L();
            i = 2132034396;
            if (zA1L) {
                i = 2132023686;
            }
        }
        gs9A00.A05(C18N.A0t(context, i));
        gs9A00.A02 = FND.A1N;
        gs9A00.A00 = 1285442930L;
        GS9.A02(EnumC34141dR.A2I, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A51, null, null);
        return C35533Gtw.A00(ViewOnClickListenerC34509Gah.A00(this, 22), gs9A00);
    }
}
