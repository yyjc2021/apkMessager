package p000X;

import java.util.ArrayList;

/* renamed from: X.ASd */
/* loaded from: classes5.dex */
public final class RunnableC21579ASd implements Runnable {
    public static final String __redex_internal_original_name = "ClientPkToUserKeyPresenceDataSource$threadObserver$1$1";
    public final /* synthetic */ AnonymousClass624 A00;
    public final /* synthetic */ C112255Nq A01;

    public RunnableC21579ASd(AnonymousClass624 anonymousClass624, C112255Nq c112255Nq) {
        this.A00 = anonymousClass624;
        this.A01 = c112255Nq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass624 anonymousClass624 = this.A00;
        C112255Nq c112255Nq = this.A01;
        AbstractC156327Us.A00();
        C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
        if (c5o7 == null) {
            AnonymousClass624.A00(anonymousClass624, C17700kr.A00);
            return;
        }
        Object obj = c5o7.A02;
        C24750yX.A0G(obj, 0);
        AbstractC156327Us.A00();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ECS ecs = (ECS) obj;
        int iA04 = C18N.A04(ecs);
        for (int i = 0; i < iA04; i++) {
            Integer nullableInteger = ecs.mResultSet.getNullableInteger(i, 8);
            if (nullableInteger != null && nullableInteger.intValue() == 0) {
                String strA16 = AbstractC93734aB.A16(ecs, i, 0);
                C24750yX.A0C(strA16);
                Long lA0g = AbstractC18180ln.A0g(strA16);
                if (lA0g != null) {
                    arrayListA0t.add(lA0g);
                }
            }
        }
        AnonymousClass624.A00(anonymousClass624, arrayListA0t);
        anonymousClass624.A09(anonymousClass624.A0C());
    }
}
