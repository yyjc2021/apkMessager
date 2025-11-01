package p000X;

import java.lang.ref.WeakReference;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ha7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36596Ha7 implements InterfaceC44485KxR {
    public final C36738HcQ A00;

    public C36596Ha7(C36738HcQ c36738HcQ) {
        this.A00 = c36738HcQ;
    }

    public static final Object A00(C36624HaZ c36624HaZ, String str, Map map) {
        String str2;
        Object obj = map.get(str);
        if ((obj instanceof String) && (str2 = (String) obj) != null) {
            Object objA00 = AbstractC36681HbU.A00(c36624HaZ, C44871L9k.A01, new HY9(null, str2, c36624HaZ.A0D, -1));
            if (objA00 != null) {
                return objA00;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC44485KxR
    public C36619HaU BEX(HYP hyp) {
        RunnableC36607HaI runnableC36607HaIA00;
        C36547HYa c36547HYa;
        C24750yX.A0G(hyp, 1);
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(hyp);
        C36738HcQ c36738HcQ = this.A00;
        C36733HcL c36733HcL = new C36733HcL(weakReferenceA1C, 2);
        synchronized (c36738HcQ.A0A) {
            runnableC36607HaIA00 = c36738HcQ.A07.A00(c36733HcL);
            c36547HYa = new C36547HYa(c36738HcQ.A00);
            C24750yX.A0G(runnableC36607HaIA00, 2);
        }
        return new C36619HaU(runnableC36607HaIA00, c36547HYa);
    }

    @Override // p000X.InterfaceC44485KxR
    public /* bridge */ /* synthetic */ C36691Hbe D73(C36624HaZ c36624HaZ, Object obj, Map map) {
        C39366Inn c39366InnA00;
        C36547HYa c36547HYa = (C36547HYa) obj;
        HYT hyt = c36547HYa != null ? c36547HYa.A00 : null;
        boolean zA0U = C24750yX.A0U(c36624HaZ, map);
        String str = (String) A00(c36624HaZ, "app_id", map);
        if (str == null) {
            throw AnonymousClass001.A0L("AsyncComponentQuery data manifest entry must specify a non-null appId.");
        }
        Number number = (Number) A00(c36624HaZ, "cache_ttl", map);
        if (number == null) {
            throw AnonymousClass001.A0L("AsyncComponentQuery data manifest entry must specify a non-null cache TTL.");
        }
        long jLongValue = number.longValue();
        Map mapA0E = (Map) A00(c36624HaZ, "params", map);
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        Map mapA0E2 = (Map) A00(c36624HaZ, "client_params", map);
        if (mapA0E2 == null) {
            mapA0E2 = C05A.A0E();
        }
        C36738HcQ c36738HcQ = this.A00;
        C36878Hen c36878Hen = new C36878Hen(jLongValue);
        C36876Hel c36876Hel = new C36876Hel(LEF.A02, c36878Hen, str, mapA0E);
        synchronized (c36738HcQ.A09) {
            c39366InnA00 = C36738HcQ.A00(c36738HcQ, c36876Hel, hyt, zA0U);
        }
        Object obj2 = map.get(C18M.A00(553));
        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj2;
        C24750yX.A0G(str2, 2);
        KK1 kk1 = new KK1();
        kk1.A01 = c39366InnA00;
        kk1.A04 = str2;
        kk1.A03 = str;
        kk1.A02 = c36878Hen;
        kk1.A07 = mapA0E;
        kk1.A05 = mapA0E2;
        kk1.A00 = c36738HcQ;
        kk1.A06 = c39366InnA00 != null ? KK1.A00(c39366InnA00.A00, kk1, C0RG.A00) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C36691Hbe(kk1, hyt != null ? new C36547HYa(hyt) : null);
    }
}
