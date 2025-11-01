package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ffl */
/* loaded from: classes7.dex */
public final class C32946Ffl {
    public Context A00;
    public C02P A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public InterfaceC76673fl A09;
    public C32967FgB A0A;

    /* JADX WARN: Removed duplicated region for block: B:105:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A00(Intent intent, FbUserSession fbUserSession) throws Exception {
        boolean z;
        Message messageA0g;
        C40991qj.A01(intent);
        C40991qj c40991qj = (C40991qj) C1C7.A03(this.A09, fbUserSession, 16694);
        ThreadKey threadKeyA00 = C40991qj.A00(intent);
        EnumC83273tb enumC83273tbA00 = AbstractC30191ECi.A00(intent);
        C02P c02p = C02P.A0Q;
        C02P c02p2 = this.A01;
        boolean zA1W = C18O.A1W(c02p, c02p2);
        this.A05.get();
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36322667271638293L)) {
            z = enumC83273tbA00 == EnumC83273tb.A3T;
        }
        if (threadKeyA00 == null) {
            C18960nH.A0G("LikeIntentHandler", AbstractC76793hO.A00(298));
            if (zA1W) {
                this.A02.get();
            }
            return new C1FJ(Boolean.FALSE);
        }
        AbstractC165617oR.A1T(ECF.A10(this.A07), 2132024686);
        if (ThreadKey.A0v(threadKeyA00)) {
            A6P a6p = (A6P) this.A06.get();
            C57152hC c57152hC = InterfaceC77103i2.A00;
            messageA0g = a6p.A0J(fbUserSession, threadKeyA00, C57152hC.A01);
        } else {
            String stringExtra = intent.getStringExtra("replied_message_id");
            A6P a6p2 = (A6P) this.A06.get();
            String strA03 = c40991qj.A03();
            String strA00 = AbstractC93724aA.A00(19);
            ThreadSummary threadSummaryA05 = ECH.A0I(fbUserSession).A05(threadKeyA00);
            String str = stringExtra != null ? stringExtra : null;
            if (threadSummaryA05 != null) {
                String str2 = threadSummaryA05.BIp().A02;
                if (stringExtra != null) {
                    str2 = "\u2764\ufe0f";
                }
                if (!AbstractC29281Ij.A0A(str2)) {
                    String str3 = threadKeyA00.A15() ? "none" : "small";
                    if (strA03 == null) {
                        throw AnonymousClass001.A0P(AbstractC165597oP.A00(61));
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("hot_emoji_size", str3);
                    C5QF c5qfA05 = A6P.A05(fbUserSession, threadKeyA00, a6p2, strA03, 0L);
                    C5QF.A00(c5qfA05, str2);
                    c5qfA05.A0J(mapA0w);
                    A6P.A0A(c5qfA05, str);
                    messageA0g = AbstractC93734aB.A0g(c5qfA05);
                } else {
                    if (strA03 == null) {
                        throw AnonymousClass001.A0P(AbstractC165597oP.A00(61));
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C5QF c5qfA0L = ECH.A0L(fbUserSession, threadKeyA00, a6p2, strA03);
                    c5qfA0L.A1w = strA00;
                    messageA0g = AbstractC93734aB.A0g(c5qfA0L);
                }
            }
        }
        String strA01 = this.A0A.A01(messageA0g);
        if (strA01 != null) {
            C5QF c5qfA0k = ECF.A0k(messageA0g);
            c5qfA0k.A1r = strA01;
            messageA0g = AbstractC93734aB.A0g(c5qfA0k);
        }
        if (z) {
            c40991qj.A05(intent, messageA0g);
        }
        C2AC c2acA02 = c40991qj.A02(C5QV.A1Q, messageA0g, c02p2 == C02P.A0X ? NavigationTrigger.A04("pages_manager_app:notification_direct_reply_like") : NavigationTrigger.A03(AbstractC93724aA.A00(1195)), zA1W, !z);
        C1E6.A0C(this.A08, new C35942H8g(intent, c40991qj, this, messageA0g, threadKeyA00, enumC83273tbA00, z, zA1W), c2acA02);
        if (z || !intent.hasExtra("notification_id") || !intent.hasExtra("notification_tag")) {
            return c2acA02;
        }
        ((AnonymousClass531) this.A04.get()).A09(intent.getStringExtra("notification_tag"), intent.getIntExtra("notification_id", -1));
        return c2acA02;
    }
}
