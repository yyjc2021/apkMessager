package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.readreceipt;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import p000X.AbstractC18140lj;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2M9;
import p000X.C2MA;
import p000X.C2NJ;
import p000X.C35533Gtw;
import p000X.C51682Qq;
import p000X.C5S5;
import p000X.ECG;
import p000X.ECI;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC27922DEv;

/* loaded from: classes7.dex */
public final class ThreadSettingsReadReceiptRow {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        int i;
        AbstractC93754aD.A1L(context, fbUserSession);
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034456);
        gs9A00.A02 = FND.A2C;
        GS9.A03(gs9A00, ThreadSettingsReadReceiptRow.class);
        if (threadSummary != null) {
            i = 1 != threadSummary.A02 ? 2132030878 : 2132030877;
        }
        gs9A00.A0D = AbstractC22353AkE.A0v(context, i);
        GS9.A02(EnumC34141dR.A1N, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A30, null, null);
        return C35533Gtw.A00(new ViewOnClickListenerC27922DEv(6, context, fbUserSession, threadSummary, user), gs9A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        boolean z;
        boolean z2;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        C2M9 c2m9;
        Object next;
        Capabilities capabilities;
        C24750yX.A0H(context, 1, fbUserSession);
        AbstractC272018e.A05(100071);
        boolean zA00 = (threadSummary == null || (capabilities = threadSummary.A13) == null) ? false : capabilities.A00(30);
        if (user != null) {
            z = user.A02() != C2MA.NOT_BLOCKED;
        }
        if (threadSummary != null) {
            z2 = C5S5.A00.A01(threadSummary, user);
        }
        if (threadSummary != null) {
            C1C7.A02(null, fbUserSession, 16774);
            ImmutableList immutableListA06 = C2NJ.A06(threadSummary.A1B, false);
            C24750yX.A0C(immutableListA06);
            if (immutableListA06.size() == 1) {
                User userA0Y = C18P.A0Y();
                Iterator<E> it = immutableListA06.iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (AbstractC18140lj.A0c(((ParticipantInfo) next).A0G.f3830id, userA0Y.A0l.getId(), false));
                if (immutableListA06.size() != 1 || next != null || threadSummary.A0i.A1C()) {
                    if (!zA00) {
                        if (user != null && user.A0D() && ThreadKey.A0q(ECI.A0O(threadSummary))) {
                            AbstractC272018e.A05(99215);
                            if (!ECG.A1a(C1CO.A03(), 72342260175413785L)) {
                            }
                        } else if (threadSummary != null && (((threadKey = threadSummary.A0g) == null || threadKey.A04 != -18) && (c2m9 = (threadKey2 = threadSummary.A0i).A06) != null)) {
                            switch (c2m9.ordinal()) {
                                case 0:
                                case 1:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 23:
                                    EnumC28011By enumC28011By = threadSummary.A0c;
                                    if ((enumC28011By == EnumC28011By.A0M || enumC28011By == EnumC28011By.A0O) && !z && !z2) {
                                        C272118f.A01(68133);
                                        if (!C51682Qq.A00(C18O.A0g(threadKey2)) && C18N.A1X(C1CO.A08(), 36320837615240074L)) {
                                            return true;
                                        }
                                    }
                                    break;
                                default:
                                    return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
