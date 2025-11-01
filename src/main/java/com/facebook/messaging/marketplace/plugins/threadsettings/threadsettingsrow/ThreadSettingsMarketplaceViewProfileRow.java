package com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AbstractC48459N5z;
import p000X.AnonymousClass001;
import p000X.C08O;
import p000X.C273418w;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC34481GaB;

/* loaded from: classes7.dex */
public final class ThreadSettingsMarketplaceViewProfileRow {
    public static final long A04;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadSummary A03;

    static {
        Map map = C08O.A03;
        A04 = AbstractC069208n.A01(ThreadSettingsMarketplaceViewProfileRow.class) != null ? r0.hashCode() : 0;
    }

    public final C35533Gtw A00() {
        String strA00 = AbstractC48459N5z.A00(this.A01, this.A03);
        if (strA00 == null) {
            throw AnonymousClass001.A0O();
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, 2132034411);
        gs9A00.A02 = FND.A1a;
        gs9A00.A00 = A04;
        GS9.A02(EnumC34141dR.A1e, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A3o, null, null);
        return C35533Gtw.A00(new ViewOnClickListenerC34481GaB(strA00, this, 3), gs9A00);
    }
}
