package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121135nG extends C0RQ implements Function1 {
    public static final C121135nG A00 = new C121135nG();

    public C121135nG() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        C120975n0 c120975n0 = (C120975n0) ((C2QO) obj).A01;
        C1GB c1gb = c120975n0.A02;
        if (c1gb == null && ((function0 = c120975n0.A05) == null || (c1gb = (C1GB) function0.invoke()) == null)) {
            return null;
        }
        C2Q5 c2q5 = new C2Q5();
        boolean z = c120975n0.A07;
        if (z) {
            c2q5.A02(z);
        }
        boolean z2 = c120975n0.A06;
        if (z2) {
            c2q5.A01(Boolean.valueOf(z2), C18M.A00(1444));
        }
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
