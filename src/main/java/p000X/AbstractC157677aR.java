package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.7aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157677aR {
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public static final void A00(C22I c22i, BTS bts, C1290166a c1290166a, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, long j) {
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerAnnotate((int) j, "eb_enabled", bts != null ? C18O.A1Y(bts.A00, true) : false);
        }
        if (bts == null || !C18O.A1Y(bts.A00, true)) {
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint((int) j, "metadata_eb_query_fail");
            }
            c22i.A03();
            return;
        }
        C1290766h c1290766h = new C1290766h(c4kv);
        Long lValueOf = Long.valueOf(c1291466p.A05);
        Long lValueOf2 = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(c1291466p.A03);
        boolean z = c1290166a.A0B;
        Integer numValueOf2 = z ? Integer.valueOf(c1291466p.A02) : null;
        Long lValueOf3 = Long.valueOf(c1291466p.A04);
        boolean z2 = z;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1290766h);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DTO(1, c1290766h, lValueOf2, lValueOf, mailboxFutureImplA04, numValueOf2, lValueOf3, numValueOf, z2));
        mailboxFutureImplA04.addResultCallback(new C59118TiV(10, j, c22i, interfaceC164947n1));
    }
}
