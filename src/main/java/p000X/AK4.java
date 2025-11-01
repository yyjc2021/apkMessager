package p000X;

/* loaded from: classes5.dex */
public final class AK4 implements HOW {
    public final /* synthetic */ C9WU A00;

    public AK4(C9WU c9wu) {
        this.A00 = c9wu;
    }

    @Override // p000X.HOW
    public /* bridge */ /* synthetic */ void CHP(Object obj) {
        C112265Nr c112265Nr;
        C112255Nq c112255Nq = (C112255Nq) obj;
        C5O7 c5o7 = (c112255Nq == null || (c112265Nr = c112255Nq.A00) == null) ? null : (C5O7) c112265Nr.A04;
        C9WU c9wu = this.A00;
        AnonymousClass289 anonymousClass289 = C9WU.A0H;
        Object obj2 = c5o7 != null ? c5o7.A04 : null;
        Long l = null;
        if (obj2 != null) {
            ECS ecs = (ECS) obj2;
            if (C18N.A04(ecs) > 0) {
                long j = ecs.mResultSet.getLong(0, 7);
                Long nullableLong = ecs.mResultSet.getNullableLong(0, 66);
                if (nullableLong != null) {
                    long jLongValue = nullableLong.longValue();
                    Long lValueOf = Long.valueOf(j);
                    if (!C1289065j.A01(lValueOf, jLongValue) && ((C22937Au9) C273418w.A0D(c9wu.A03)).A03(c9wu.A01)) {
                        l = lValueOf;
                    }
                }
            }
        }
        c9wu.A0E = l;
        C9WU.A01(c9wu, l, true);
    }
}
