package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.groupmemberaddmode;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C0RG;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GCM;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class ThreadSettingsGroupMemberAddModeRow {
    public Context A00;
    public ThreadSummary A01;
    public InterfaceC30127E9n A02;

    public final C35533Gtw A00() {
        GCM gcm = new GCM(EnumC34141dR.A1f, null);
        GS9 gs9A00 = GS9.A00();
        Context context = this.A00;
        GS9.A01(context, gs9A00, 2132034378);
        gs9A00.A02 = FND.A1J;
        gs9A00.A00 = -924771902L;
        gs9A00.A04 = gcm;
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A3p, null, null);
        ThreadSummary threadSummary = this.A01;
        gs9A00.A0D = context.getString((threadSummary != null ? threadSummary.A1P : null) == C0RG.A01 ? 2132034377 : 2132034376);
        return C35533Gtw.A01(gs9A00, this, 100);
    }
}
