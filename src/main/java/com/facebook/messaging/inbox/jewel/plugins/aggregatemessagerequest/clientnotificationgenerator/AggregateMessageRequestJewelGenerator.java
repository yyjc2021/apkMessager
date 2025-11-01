package com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC065506r;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C065606s;
import p000X.C06q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C2C2;
import p000X.C48c;
import p000X.C59011Tgi;
import p000X.HIY;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public final class AggregateMessageRequestJewelGenerator {
    public static final long A03 = C065606s.A04(AbstractC065506r.A02(C06q.A02, 1));
    public static final C28061Ce A04 = C1DM.A6u.A06("aggregate_message_request_jewel_last_checked_time_ms");
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A02 = C273318u.A00(99899);

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        HIY hiy;
        long jA0B;
        AggregateMessageRequestJewelGenerator aggregateMessageRequestJewelGenerator;
        FbUserSession fbUserSession2 = fbUserSession;
        if (HIY.A00(2, interfaceC09350Kg)) {
            hiy = (HIY) interfaceC09350Kg;
            int i = hiy.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiy.A00 = i - Integer.MIN_VALUE;
            } else {
                hiy = new HIY(this, interfaceC09350Kg, 2);
            }
        }
        Object obj = hiy.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = hiy.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            long jA00 = C273418w.A00(this.A00);
            long jAxM = C273418w.A0B(this.A01).AxM(AbstractC22356AkH.A0a(C28061Ce.A01, A04, fbUserSession2), jA00 - A03);
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A02);
            long jMax = Math.max(jAxM, jA00 - C065606s.A04(AbstractC065506r.A03(C06q.A02, C18N.A0B(AbstractC93734aB.A0o(fbUserSession2, 0), 72624044389697062L))));
            jA0B = jA00 - C18N.A0B(C1CO.A04(c0m4A0I), 72624044389762599L);
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession2, 82744);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59011Tgi(3, jA0B, jMax, mailboxFeature, mailboxFutureImplA04), false);
            hiy.A02 = this;
            hiy.A03 = fbUserSession2;
            hiy.A01 = jA0B;
            hiy.A00 = 1;
            if (C2C2.A00(mailboxFutureImplA04, hiy) == c0ay) {
                return c0ay;
            }
            aggregateMessageRequestJewelGenerator = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            jA0B = hiy.A01;
            fbUserSession2 = (FbUserSession) hiy.A03;
            aggregateMessageRequestJewelGenerator = (AggregateMessageRequestJewelGenerator) hiy.A02;
            C0AX.A01(obj);
        }
        C48c c48cA0A = C273418w.A0A(aggregateMessageRequestJewelGenerator.A01);
        c48cA0A.CkB(AbstractC22356AkH.A0a(C28061Ce.A01, A04, fbUserSession2), jA0B);
        c48cA0A.commit();
        return C0Es.A00;
    }
}
