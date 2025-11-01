package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3cf */
/* loaded from: classes2.dex */
public final class C75213cf extends C0RQ implements Function2 {
    public static final C75213cf A00 = new C75213cf();

    public C75213cf() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 function0;
        ((Number) obj).intValue();
        C120975n0 c120975n0 = (C120975n0) obj2;
        C24750yX.A0G(c120975n0, 1);
        C1GB c1gb = c120975n0.A02;
        if (c1gb == null && ((function0 = c120975n0.A05) == null || (c1gb = (C1GB) function0.invoke()) == null)) {
            return C2Q6.A02.A00();
        }
        C2Q5 c2q5 = new C2Q5();
        c2q5.A02(c120975n0.A07);
        c2q5.A01(Boolean.valueOf(c120975n0.A06), "is_full_span");
        Integer num = c120975n0.A03;
        if (num != null) {
            c2q5.A00(num.intValue());
        }
        c2q5.A01(c120975n0.A04, "id");
        float f = c120975n0.A01;
        if (0.0f <= f && f <= 100.0f) {
            c2q5.A01(Float.valueOf(f), AbstractC76793hO.A00(205));
        }
        float f2 = c120975n0.A00;
        if (0.0f <= f2 && f2 <= 100.0f) {
            c2q5.A01(Float.valueOf(f2), AbstractC76793hO.A00(204));
        }
        c2q5.A00 = c1gb;
        return new C2Q6(c2q5);
    }
}
