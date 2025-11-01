package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function2;

/* renamed from: X.6G8, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C6G8 extends C0L1 implements Function2 {
    public static final C6G8 A00 = new C6G8();

    public C6G8() {
        super(2, C6G9.class, "setCornerRadius", AbstractC22351AkC.A00(735), 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C6G9 c6g9 = (C6G9) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        C24750yX.A0G(c6g9, 0);
        float f = (int) (fFloatValue + 0.5f);
        if (c6g9.A00 != f) {
            c6g9.A04 = true;
            c6g9.A00 = f;
            Arrays.fill(c6g9.A08, f);
            c6g9.invalidateSelf();
        }
        return C0Es.A00;
    }
}
