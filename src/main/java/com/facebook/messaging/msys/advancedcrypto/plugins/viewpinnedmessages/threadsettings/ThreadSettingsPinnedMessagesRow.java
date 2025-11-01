package com.facebook.messaging.msys.advancedcrypto.plugins.viewpinnedmessages.threadsettings;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AbstractC93764aE;
import p000X.C08O;
import p000X.C271918d;
import p000X.C35533Gtw;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.GaD;
import p000X.InterfaceC30126E9m;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class ThreadSettingsPinnedMessagesRow {
    public static final long A00;

    static {
        Map map = C08O.A03;
        A00 = AbstractC069208n.A01(ThreadSettingsPinnedMessagesRow.class) != null ? r0.hashCode() : 0;
    }

    public static final C35533Gtw A00(Context context, ThreadSummary threadSummary, InterfaceC30126E9m interfaceC30126E9m, InterfaceC30127E9n interfaceC30127E9n) {
        AbstractC93764aE.A0j(0, context, interfaceC30126E9m, interfaceC30127E9n);
        if (threadSummary == null) {
            return null;
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034446);
        gs9A00.A02 = FND.A27;
        gs9A00.A00 = A00;
        GS9.A02(EnumC34141dR.A2t, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A60, null, null);
        return C35533Gtw.A00(new GaD(11, interfaceC30127E9n, interfaceC30126E9m, threadSummary), gs9A00);
    }

    public static final boolean A01(ThreadSummary threadSummary, User user) {
        if (threadSummary != null && !ECJ.A1J()) {
            ThreadKey threadKey = threadSummary.A0i;
            if (!threadKey.A12() || user == null || !user.A07) {
                C271918d c271918dA00 = C271918d.A00(68055);
                if (threadKey.A15()) {
                    c271918dA00.get();
                    return true;
                }
            }
        }
        return false;
    }
}
