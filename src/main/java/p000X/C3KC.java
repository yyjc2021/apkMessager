package p000X;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;

/* renamed from: X.3KC, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3KC {
    public static final boolean A00(InterfaceC17960lN interfaceC17960lN, C22F c22f, AnonymousClass223 anonymousClass223) {
        Instant instantOfEpochMilli;
        C24750yX.A0I(c22f, anonymousClass223);
        C24750yX.A0G(interfaceC17960lN, 2);
        C28061Ce c28061CeA00 = AbstractC462821t.A00(c22f, C1DM.A5o);
        if (C22F.A03(c22f).BRj(c28061CeA00) && (instantOfEpochMilli = Instant.ofEpochMilli(C22F.A03(c22f).AxM(c28061CeA00, 0L))) != null) {
            Instant instantOfEpochMilli2 = Instant.ofEpochMilli(interfaceC17960lN.now());
            C24750yX.A0C(instantOfEpochMilli2);
            long jA0A = C18N.A0A(AbstractC62132rj.A03(), anonymousClass223.A06(), 36597201596452575L);
            Duration durationOfSeconds = Duration.ofSeconds(C065606s.A07(C06q.A08, jA0A >= 0 ? AbstractC065506r.A03(C06q.A06, jA0A) : 0L), C065606s.A01(r4));
            C24750yX.A0C(durationOfSeconds);
            if (instantOfEpochMilli2.minus((TemporalAmount) durationOfSeconds).compareTo(instantOfEpochMilli) >= 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A01(C22F c22f, AnonymousClass223 anonymousClass223) {
        boolean zA0Q = C24750yX.A0Q(0, c22f, anonymousClass223);
        if (C22F.A03(c22f).Atr(AbstractC462821t.A00(c22f, C1DM.A5p), 0) < C18N.A0A(AbstractC62132rj.A03(), anonymousClass223.A06(), 36597201596255965L)) {
            return zA0Q;
        }
        return false;
    }
}
