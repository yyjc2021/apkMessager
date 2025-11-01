package com.facebook.messaging.montage.plugins.core.montagereplydecorationsupplier;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93764aE;
import p000X.C0RG;
import p000X.C181248fy;
import p000X.C181278g2;
import p000X.C181298g4;
import p000X.C181488gO;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C197449Rs;
import p000X.C199579bx;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2M9;
import p000X.C2NJ;
import p000X.C2NL;
import p000X.C51442Pk;
import p000X.C8YH;
import p000X.C8ZE;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class MontageReplyDecorationSupplier {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C197449Rs A00(FbUserSession fbUserSession, Message message, C181248fy c181248fy, C181298g4 c181298g4, InterfaceC22329Ajq interfaceC22329Ajq) {
        String strA0E;
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, message, c181248fy, c181298g4);
        C199579bx c199579bx = (C199579bx) C1C7.A02(null, fbUserSession, 66802);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66539);
        C51442Pk c51442Pk = (C51442Pk) C1C7.A02(null, fbUserSession, 65743);
        String str = message.A1k;
        MontageCard montageCard = null;
        if (str != null) {
            try {
                ImmutableList immutableListA04 = c51442Pk.A04(new SingletonImmutableSet(C18O.A0c(str)));
                if (!immutableListA04.isEmpty()) {
                    montageCard = (MontageCard) C18N.A0p(immutableListA04);
                }
            } catch (NumberFormatException e) {
                C18960nH.A0Q("MontageReplyDecorationSupplier", e, "Montage ID is not a number");
                montageCard = null;
            }
        }
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo == null) {
            return null;
        }
        ThreadSummary threadSummary = c181248fy.A03;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        User user = c181298g4.A0A;
        C273418w c273418wA022 = AbstractC29061Hl.A02(c199579bx.A00, 66796);
        if (threadKey.A1L()) {
            strA0E = C8YH.A00(participantInfo, threadSummary, (C8YH) C273418w.A0D(c273418wA022));
        } else if (user == null) {
            strA0E = null;
        } else {
            C8YH c8yh = (C8YH) C273418w.A0D(c273418wA022);
            strA0E = ((C2NJ) C273418w.A0D(c8yh.A01)).A0E(threadSummary, user.A0n.f3830id);
            if (strA0E == null) {
                strA0E = ((C2NL) C273418w.A0D(c8yh.A02)).A02(user, c8yh.A03);
            }
        }
        if (interfaceC22329Ajq instanceof C181488gO) {
            z = C8ZE.A01(((C181488gO) interfaceC22329Ajq).A0F);
        }
        boolean zA00 = ((C181278g2) C273418w.A0D(c273418wA02)).A00(message);
        GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
        Integer num = (groupThreadDataAqk == null || threadKey.A06 != C2M9.A0D) ? C0RG.A0C : groupThreadDataAqk.A01() ? C0RG.A01 : C0RG.A00;
        C24750yX.A0G(num, 7);
        C197449Rs c197449Rs = new C197449Rs();
        c197449Rs.A04 = strA0E;
        c197449Rs.A02 = montageCard;
        c197449Rs.A01 = message;
        c197449Rs.A05 = z;
        c197449Rs.A06 = zA00;
        c197449Rs.A03 = num;
        c197449Rs.A00 = AbstractC165607oQ.A06(c197449Rs);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197449Rs;
    }
}
