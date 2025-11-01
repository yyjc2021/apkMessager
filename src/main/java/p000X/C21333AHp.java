package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;

/* renamed from: X.AHp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21333AHp implements InterfaceC22127AgD {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        int iA04 = AbstractC93754aD.A04(c41681s6, interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C1299469t c1299469t = C1299469t.A00;
        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(c1299469t);
        C142746ly c142746ly = (C142746ly) c131016Ek.A01.A01.A00(C142746ly.A01);
        String strA00 = AbstractC204059mQ.A00(interfaceC164647mX);
        String strA01 = C2J9.A01(interfaceC164647mX);
        A0Z a0z = (A0Z) AbstractC272018e.A05(69311);
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A01;
        String str2 = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
        String str3 = botResponseMetadata != null ? botResponseMetadata.A0E : null;
        AbstractC93754aD.A1N(fbUserSession, threadKey, iA04);
        A0Z.A00(threadKey, a0z, "ai_feedback_positive", str2, str3, "long_tap", strA00, strA01, 2L);
        if (botResponseMetadata == null || botResponseMetadata.A0E == null) {
            return;
        }
        C147216tr c147216tr = new C147216tr(fbUserSession, C41681s6.A00(c41681s6));
        BotResponseMetadata botResponseMetadata2 = (BotResponseMetadata) interfaceC164647mX.B09(c1299469t);
        if (botResponseMetadata2 == null || (str = botResponseMetadata2.A0E) == null) {
            return;
        }
        c147216tr.A01(threadKey, new AiBotFeedbackParams(str, null, str2), C24750yX.areEqual(c142746ly != null ? c142746ly.A00 : null, interfaceC164647mX));
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
