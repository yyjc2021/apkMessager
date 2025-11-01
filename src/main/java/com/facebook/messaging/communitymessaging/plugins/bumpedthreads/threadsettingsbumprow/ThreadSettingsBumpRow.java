package com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsettingsbumprow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC165607oQ;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2TH;
import p000X.C35533Gtw;
import p000X.C35701gQ;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes7.dex */
public final class ThreadSettingsBumpRow {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public ThreadSummary A06;

    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0I(context, fbUserSession);
        C24750yX.A0G(capabilities, 3);
        if (threadSummary == null || ECF.A1b(threadSummary) || !C2TH.A06(threadSummary) || !((C35701gQ) C272118f.A01(163937)).A02(fbUserSession)) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0g;
        if (!C24750yX.areEqual(threadKey != null ? AbstractC165607oQ.A12(threadKey) : null, ThreadKey.A09)) {
            return false;
        }
        ThreadKey threadKey2 = threadSummary.A0h;
        return (threadKey2 == null || AbstractC165607oQ.A12(threadKey2) == null) && capabilities.A00(131);
    }

    public final C35533Gtw A01() {
        int i;
        GS9 gs9A00 = GS9.A00();
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C24750yX.A0I(fbUserSession, context);
        if (ECG.A1U(fbUserSession)) {
            i = 2132034321;
            if (ECG.A1V(fbUserSession)) {
                i = 2132034322;
            }
        } else {
            i = 2132034320;
        }
        gs9A00.A05(C18N.A0t(context, i));
        gs9A00.A02 = FND.A0Z;
        GS9.A03(gs9A00, ThreadSettingsBumpRow.class);
        GS9.A02(((C35701gQ) C273418w.A0D(this.A05)).A03(fbUserSession) ? EnumC34141dR.A2G : EnumC34141dR.A2n, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, ((C35701gQ) C273418w.A0D(this.A05)).A03(fbUserSession) ? EnumC34131dQ.A50 : EnumC34131dQ.A5n, null, null);
        return C35533Gtw.A01(gs9A00, this, 17);
    }
}
