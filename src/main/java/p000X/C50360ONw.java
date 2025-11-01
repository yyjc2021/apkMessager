package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.ONw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50360ONw extends C0RQ implements Function0 {
    public static final C50360ONw A00 = new C50360ONw();

    public C50360ONw() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objA0u;
        try {
            Iterator itA10 = AbstractC22353AkE.A10(AbstractC47563MkT.A00.getValue());
            int i = 0;
            while (itA10.hasNext()) {
                i += Integer.parseInt(((MOZ) itA10.next()).A00);
            }
            objA0u = Float.valueOf(i / 1000000.0f);
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        Number number = (Number) objA0u;
        return Float.valueOf(number != null ? number.floatValue() : -1.0f);
    }
}
