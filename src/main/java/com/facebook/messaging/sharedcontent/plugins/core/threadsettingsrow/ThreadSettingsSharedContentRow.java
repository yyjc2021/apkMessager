package com.facebook.messaging.sharedcontent.plugins.core.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC26515Ceo;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27418Cui;
import p000X.C2P5;
import p000X.C34781ei;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;
import p000X.ViewOnClickListenerC27926DEz;

/* loaded from: classes7.dex */
public abstract class ThreadSettingsSharedContentRow {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC30127E9n interfaceC30127E9n, User user) {
        int i;
        int iA0A = AbstractC165627oS.A0A(context, interfaceC30127E9n, 0);
        C24750yX.A0G(fbUserSession, 4);
        C27418Cui c27418Cui = (C27418Cui) AbstractC272018e.A05(83172);
        GS9 gs9A00 = GS9.A00();
        ArrayList arrayListA00 = c27418Cui.A00(fbUserSession, threadSummary, false);
        C24750yX.A0G(arrayListA00, 0);
        int iIntValue = AbstractC26515Ceo.A00(arrayListA00).intValue();
        if (iIntValue == 0) {
            i = 2132033068;
        } else if (iIntValue == 1) {
            i = 2132033065;
        } else if (iIntValue != 4) {
            i = 2132033067;
            if (iIntValue != 2) {
                i = 2132033066;
            }
        }
        GS9.A01(context, gs9A00, i);
        AbstractC272018e.A05(147485);
        gs9A00.A02 = (C18N.A1X(C1CO.A08(), 36315627820033945L) && C18N.A1X(C1CO.A08(), 36315627819902872L)) ? FND.A2r : FND.A2v;
        gs9A00.A00 = -1328957581L;
        gs9A00.A0G = true;
        GS9.A02(EnumC34141dR.A2i, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A5e, null, null);
        return C35533Gtw.A00(new ViewOnClickListenerC27926DEz(iA0A, context, fbUserSession, user, threadSummary, interfaceC30127E9n), gs9A00);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0J(capabilities, fbUserSession);
        AbstractC272018e.A05(148164);
        if (threadSummary != null) {
            ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
            ThreadKey threadKey = threadSummary.A0i;
            if (!threadKey.A1F() || threadParticipantA02 == null || !threadParticipantA02.A05.A0I.A00(64)) {
                if (threadKey.A13()) {
                    C272118f.A01(67762);
                    return C24750yX.areEqual(C18O.A0g(threadKey), C34781ei.A0E(fbUserSession));
                }
                if (threadKey.A19()) {
                    return capabilities.A00(96);
                }
                if (!C2P5.A0G(threadSummary)) {
                    return true;
                }
                C1C7.A02(null, fbUserSession, 68377);
                if (!C18N.A1X(C1CO.A08(), 2342155145226031568L)) {
                    return true;
                }
            }
        }
        return false;
    }
}
