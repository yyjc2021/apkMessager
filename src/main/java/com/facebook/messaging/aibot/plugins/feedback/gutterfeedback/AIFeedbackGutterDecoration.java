package com.facebook.messaging.aibot.plugins.feedback.gutterfeedback;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import p000X.A0Z;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC182408iA;
import p000X.AbstractC49322Fi;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C196359Ne;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C21773AaA;
import p000X.C21841AbG;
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
import p000X.D4R;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class AIFeedbackGutterDecoration {
    public static final C273418w A03 = C273518x.A00(67762);
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    public static final void A00(ThreadKey threadKey, C181488gO c181488gO, String str, boolean z) {
        ImmutableList immutableList;
        C271918d c271918dA00 = C271918d.A00(69311);
        ThreadSummary threadSummary = c181488gO.A05;
        Integer numValueOf = (threadSummary == null || (immutableList = threadSummary.A1B) == null) ? null : Integer.valueOf(immutableList.size());
        ParticipantInfo participantInfo = c181488gO.A03.A0L;
        String str2 = participantInfo != null ? participantInfo.A0G.f3830id : null;
        if (numValueOf == null || str2 == null) {
            return;
        }
        A0Z.A00(threadKey, (A0Z) c271918dA00.get(), z ? "ai_feedback_positive" : "ai_feedback_negative", str2, str, "message_action_shortcuts", "text", null, numValueOf.intValue());
    }

    public static final boolean A01(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 0);
        C24750yX.A0G(fbUserSession, 1);
        C0M4 c0m4 = A03.A00;
        c0m4.get();
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324380963460626L) && c181488gO.A04.A02("ai_bot_feedback_upsell_eligibility") && !AbstractC182408iA.A06(c181488gO.A03) && C18N.A1X(C1CO.A09(c0m4), 36321052364784716L);
    }

    public final C26T A02(C1GB c1gb, C41681s6 c41681s6) {
        String str;
        C24750yX.A0G(c1gb, 1);
        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        Message message = this.A02.A03;
        BotResponseMetadata botResponseMetadata = message.A0o;
        if (botResponseMetadata == null || (str = botResponseMetadata.A0E) == null) {
            throw C18N.A0j();
        }
        C271918d c271918dA00 = C271918d.A00(82911);
        ThreadKey threadKey = message.A0V;
        c26uA01.A2P(new C196359Ne(this.A00, AbstractC93734aB.A0m(this.A01), C21773AaA.A00, new C21841AbG(c41681s6, this, threadKey, str), threadKey != null ? ((D4R) c271918dA00.get()).A01(threadKey, str) : false, false, true, false, true));
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c26uA01, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(60.0d)), C0RG.A0A, 0, AbstractC165617oR.A05()));
        return AbstractC165607oQ.A0X(c26uA0W, c26uA01.A00);
    }
}
