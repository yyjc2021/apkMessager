package com.facebook.messaging.typingindicatorcontrol.plugins.core.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC77633j9;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2MA;
import p000X.C2NJ;
import p000X.C35533Gtw;
import p000X.C51682Qq;
import p000X.C5S5;
import p000X.DFH;
import p000X.ECG;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;

/* loaded from: classes7.dex */
public final class ThreadSettingsTypingIndicatorRow {
    public static final long A03 = AbstractC165607oQ.A06(ThreadSettingsTypingIndicatorRow.class);
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        boolean z;
        C24750yX.A0H(fbUserSession, 1, context);
        if (user != null) {
            z = user.A02() != C2MA.NOT_BLOCKED;
        }
        if (threadSummary == null) {
            return false;
        }
        boolean zA1P = AnonymousClass001.A1P(C5S5.A00.A01(threadSummary, user) ? 1 : 0, 1);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!threadKeyA0b.A15() && (!threadKeyA0b.A1R() || threadKeyA0b.A1W())) {
            return false;
        }
        AbstractC272018e.A05(100071);
        Capabilities capabilities = threadSummary.A13;
        if (capabilities != null && capabilities.A00(30)) {
            return false;
        }
        if (user != null && user.A0D() && ThreadKey.A0q(threadKeyA0b)) {
            AbstractC272018e.A05(99215);
            if (ECG.A1a(C1CO.A03(), 72342260175413785L)) {
                return false;
            }
        }
        C272118f.A01(68133);
        if (C51682Qq.A00(C18O.A0g(threadKeyA0b))) {
            return false;
        }
        return ((threadKeyA0b.A12() && ((C2NJ) AbstractC93734aB.A0L(fbUserSession, 16774).get()).A09(threadSummary).isEmpty()) || z || zA1P) ? false : true;
    }

    public final C35533Gtw A01() {
        GS9 gs9A00 = GS9.A00();
        Context context = this.A00;
        GS9.A01(context, gs9A00, 2132034481);
        gs9A00.A02 = FND.A2j;
        gs9A00.A00 = A03;
        gs9A00.A0D = AbstractC22353AkE.A0v(context, AbstractC77633j9.A00(this.A02) ? 2132034476 : 2132034477);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A7l, null, null);
        return C35533Gtw.A00(new DFH(this, 135), gs9A00);
    }
}
