package com.facebook.messaging.business.plugins.feedback.gutterfeedback;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC179258bk;
import p000X.AbstractC49322Fi;
import p000X.AbstractC93734aB;
import p000X.C0RG;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C196359Ne;
import p000X.C1GB;
import p000X.C21778AaF;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C61682qx;
import p000X.D8I;
import p000X.E4A;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class BusinessResponseFeedbackGutterDecoration {
    public static final C273418w A03 = C273518x.A00(147703);
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    public static final boolean A00(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 0);
        C24750yX.A0G(fbUserSession, 1);
        return AbstractC179258bk.A00(fbUserSession, c181488gO.A03) && c181488gO.A0e && C18N.A1X(C273418w.A09(A03), 36324694495876926L);
    }

    public final C26T A01(C1GB c1gb, C41681s6 c41681s6) {
        boolean zAreEqual;
        C24750yX.A0G(c1gb, 1);
        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C271918d c271918dA00 = C271918d.A00(83012);
        Message message = this.A02.A03;
        ThreadKey threadKey = message.A0V;
        String str = message.A1f;
        ParticipantInfo participantInfo = message.A0L;
        String str2 = participantInfo != null ? participantInfo.A0G.f3830id : null;
        if (threadKey == null || str == null) {
            zAreEqual = false;
        } else {
            Map mapA00 = D8I.A00((D8I) c271918dA00.get());
            zAreEqual = mapA00.containsKey(threadKey.toString()) ? C24750yX.areEqual(mapA00.get(threadKey.toString()), str) : false;
        }
        c26uA01.A2P(new C196359Ne(this.A00, AbstractC93734aB.A0m(this.A01), C21778AaF.A00, new E4A(threadKey, this, str, str2, 1), zAreEqual, false, true, false, false));
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c26uA01, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(60.0d)), C0RG.A0A, 0, AbstractC165617oR.A05()));
        return AbstractC165607oQ.A0X(c26uA0W, c26uA01.A00);
    }
}
