package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.4kz */
/* loaded from: classes4.dex */
public final class C99604kz {
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public final C273418w A00 = C273518x.A00(65663);
    public final ConcurrentMap A02 = new ConcurrentHashMap();
    public final ConcurrentMap A01 = new ConcurrentHashMap();

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A05.A06("connection_manager/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A05 = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("history/");
        C24750yX.A0C(c4jcA062);
        A03 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("latency_history/");
        C24750yX.A0C(c4jcA063);
        A04 = (C28051Cd) c4jcA063;
    }

    @NeverInline
    public C99604kz() {
    }
}
