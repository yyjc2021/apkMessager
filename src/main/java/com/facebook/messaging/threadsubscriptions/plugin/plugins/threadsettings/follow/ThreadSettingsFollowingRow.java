package com.facebook.messaging.threadsubscriptions.plugin.plugins.threadsettings.follow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C08O;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class ThreadSettingsFollowingRow {
    public static final long A03 = new C08O(ThreadSettingsFollowingRow.class).hashCode();
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;

    public final C35533Gtw A00() {
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, 2132034462);
        GS9 gs9A04 = gs9A00.A04(FND.A15);
        gs9A04.A00 = A03;
        gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A3K, null, null);
        return C35533Gtw.A00(ViewOnClickListenerC48818NbV.A00(this, 107), gs9A04);
    }
}
