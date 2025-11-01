package com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.blockmessagesmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165627oS;
import p000X.AbstractC29061Hl;
import p000X.AbstractC34394GLv;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0X0;
import p000X.C1072752b;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2MA;
import p000X.C2P5;
import p000X.C34420GQm;
import p000X.C34424GQq;
import p000X.EnumC34131dQ;
import p000X.FNA;
import p000X.GSZ;

/* loaded from: classes7.dex */
public final class BlockMessagesMenuItemImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C34420GQm A00(ThreadSummary threadSummary, User user) {
        String strA01;
        int i;
        String strA14;
        int i2;
        C24750yX.A0G(threadSummary, 0);
        C1072752b c1072752b = (C1072752b) AbstractC29061Hl.A06(this.A01, 49244);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey != null) {
            strA01 = c1072752b.A02.A01(c1072752b.A02(threadKey));
            if (strA01 == null) {
                strA01 = "";
            }
        }
        GSZ gsz = new GSZ();
        gsz.A00 = 10;
        gsz.A05(EnumC34131dQ.A16);
        Context context = this.A00;
        if (user != null) {
            i = user.A02() == C2MA.NOT_BLOCKED ? 2132025081 : 2132020758;
        }
        GSZ.A02(context, gsz, i);
        if (user != null) {
            boolean zA1X = AbstractC93744aC.A1X(user.A02(), C2MA.NOT_BLOCKED);
            boolean zA01 = AbstractC34394GLv.A01(user);
            if (zA1X) {
                if (!zA01) {
                    i2 = 2132034126;
                    if (user.A05) {
                        i2 = 2132034127;
                    }
                }
            } else if (!zA01) {
                i2 = 2132034107;
                if (user.A05) {
                    i2 = 2132034108;
                }
            }
            strA14 = C18O.A0f(context, strA01, i2);
            C24750yX.A0F(strA14);
        } else {
            strA14 = AbstractC165627oS.A14(context, strA01, 2132034107);
        }
        gsz.A07(strA14);
        return C34420GQm.A00(gsz, (user == null || user.A02() == C2MA.NOT_BLOCKED) ? AbstractC93724aA.A00(999) : "unblock messages");
    }

    public final void A01(C0X0 c0x0, ThreadSummary threadSummary, User user) throws NumberFormatException {
        ThreadParticipant threadParticipantA02;
        AbstractC93754aD.A1K(threadSummary, c0x0);
        if (user != null) {
            ((C34424GQq) C273418w.A0D(this.A02)).A07(c0x0, this.A01, threadSummary, FNA.A0I, user);
            return;
        }
        if (!threadSummary.A0i.A1O() || (threadParticipantA02 = C2P5.A02(threadSummary)) == null) {
            return;
        }
        ParticipantInfo participantInfo = threadParticipantA02.A05;
        String str = participantInfo.A0A.A00;
        if (str == null) {
            str = "";
        }
        UserKey userKey = participantInfo.A0G;
        C24750yX.A0B(userKey);
        ((C34424GQq) C273418w.A0D(this.A02)).A04(c0x0, this.A01, new BlockUnblockParams(userKey, str, str), threadSummary, FNA.A0I);
    }
}
