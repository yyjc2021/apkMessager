package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.regularpowerup.RegularPowerUpSuggestedRow;

/* renamed from: X.Tg1, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58974Tg1 implements InterfaceC30119E9f {
    public final /* synthetic */ RegularPowerUpSuggestedRow A00;

    public C58974Tg1(RegularPowerUpSuggestedRow regularPowerUpSuggestedRow) {
        this.A00 = regularPowerUpSuggestedRow;
    }

    @Override // p000X.InterfaceC30119E9f
    public /* synthetic */ void CLV(C200949g7 c200949g7, int i) {
    }

    @Override // p000X.InterfaceC30119E9f
    public void CTM(C200949g7 c200949g7, String str) {
        C24750yX.A0I(str, c200949g7);
        RegularPowerUpSuggestedRow regularPowerUpSuggestedRow = this.A00;
        C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(regularPowerUpSuggestedRow.A06);
        FbUserSession fbUserSession = regularPowerUpSuggestedRow.A01;
        EnumC113145Sj enumC113145SjA00 = c200949g7.A00();
        String strValueOf = String.valueOf(enumC113145SjA00.ordinal());
        C24750yX.A0G(fbUserSession, 0);
        if (!C41620Jka.A01(c41620Jka)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(495));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", c41620Jka.A03);
                c62112rgA0A.A5q(CO5.A0N, "send_source");
                c62112rgA0A.A7f("item_id", strValueOf);
                c62112rgA0A.A7f(AbstractC93724aA.A00(158), "");
                c62112rgA0A.Beo();
            }
        }
        ThreadKey threadKey = regularPowerUpSuggestedRow.A08;
        if (threadKey != null) {
            Message messageA0G = ((A6P) C273418w.A0D(regularPowerUpSuggestedRow.A05)).A0G(regularPowerUpSuggestedRow.A01, threadKey, null, enumC113145SjA00, str);
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(regularPowerUpSuggestedRow.A04);
            String str2 = messageA0G.A1q;
            if (str2 == null) {
                throw AnonymousClass001.A0O();
            }
            messagingPerformanceLogger.A0d(threadKey, str2, "text", AbstractC147366u7.A00(C0RG.A02), 0, messageA0G.A02, 0L, false);
            regularPowerUpSuggestedRow.A0A.A00(messageA0G);
        }
    }
}
