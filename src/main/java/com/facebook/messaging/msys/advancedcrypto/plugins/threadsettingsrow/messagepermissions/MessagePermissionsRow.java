package com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsrow.messagepermissions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C113355Tl;
import p000X.C182648ig;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1CR;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2MA;
import p000X.C2P5;
import p000X.C35533Gtw;
import p000X.C5S5;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GE9;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;
import p000X.ViewOnClickListenerC27922DEv;

/* loaded from: classes7.dex */
public final class MessagePermissionsRow {
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n) {
        EnumC34141dR enumC34141dR;
        EnumC34131dQ enumC34131dQ;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, context, interfaceC30127E9n, threadKey);
        C273418w c273418wA00 = C273318u.A00(69325);
        if (((GE9) C1C7.A02(null, fbUserSession, 81932)).A06(threadKey)) {
            enumC34141dR = EnumC34141dR.A3H;
            enumC34131dQ = EnumC34131dQ.A6q;
        } else {
            enumC34141dR = EnumC34141dR.A3D;
            enumC34131dQ = EnumC34131dQ.A6m;
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132034423);
        gs9A00.A02 = FND.A1i;
        GS9.A03(gs9A00, MessagePermissionsRow.class);
        GS9.A02(enumC34141dR, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, enumC34131dQ, null, null);
        return C35533Gtw.A00(new ViewOnClickListenerC27922DEv(5, fbUserSession, c273418wA00, threadSummary, interfaceC30127E9n), gs9A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, Capabilities capabilities) {
        boolean zA15;
        C24750yX.A0G(context, 0);
        C18P.A1J(capabilities, fbUserSession);
        if (threadSummary != null && !ECJ.A1J()) {
            ThreadKey threadKey = threadSummary.A0i;
            if (!threadKey.A12() || user == null || !user.A07) {
                AbstractC272018e.A05(100071);
                C182648ig c182648ig = (C182648ig) AbstractC272018e.A05(67775);
                Capabilities capabilities2 = threadSummary.A13;
                if (capabilities2 == null || !capabilities2.A00(30)) {
                    boolean z = threadSummary.A01 != 80;
                    if (user != null) {
                        boolean z2 = user.A02() != C2MA.NOT_BLOCKED;
                        boolean zA01 = C5S5.A00.A01(threadSummary, user);
                        boolean zA012 = c182648ig.A01(threadSummary, user);
                        if (!z && ((zA15 = threadKey.A15()) || (threadKey.A1R() && !threadKey.A1W()))) {
                            if (zA15) {
                                if (!threadSummary.A2c) {
                                    ImmutableList immutableList = threadSummary.A1B;
                                    if (immutableList.size() == 1 && C24750yX.areEqual(((ThreadParticipant) immutableList.get(0)).A05.A0G.f3830id, threadSummary.A1r)) {
                                        return false;
                                    }
                                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                                        Iterator<E> it = immutableList.iterator();
                                        while (it.hasNext()) {
                                            ThreadParticipant threadParticipantA0O = ECH.A0O(it);
                                            C24750yX.A0G(threadParticipantA0O, 0);
                                            if (threadParticipantA0O.A05.A08 == C1CR.A09) {
                                                return false;
                                            }
                                        }
                                    }
                                    if (threadSummary.A17.size() != 0 || (user != null && user.A0D())) {
                                        return false;
                                    }
                                    if (z2 && !zA01 && !zA012 && !C2P5.A0G(threadSummary) && ((!threadKey.A1C() || ((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary)) && C18N.A1X(C1CO.A08(), 36325484769860129L))) {
                                        return true;
                                    }
                                }
                            } else if (capabilities.A00(267)) {
                                if (z2) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
