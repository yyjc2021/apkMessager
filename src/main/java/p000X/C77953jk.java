package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.3jk */
/* loaded from: classes3.dex */
public final class C77953jk {
    public static final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, C4YR.A00);
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    @NeverInline
    public C77953jk() {
    }

    @NeverInline
    public final int A00(int i) {
        Number number;
        return (!C18P.A1Z(A01) || ((number = (Number) this.A00.get(Integer.valueOf(i))) != null && number.shortValue() >= 2)) ? -1 : 1;
    }

    public final boolean A01(int i) {
        ConcurrentHashMap concurrentHashMap = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        Number number = (Number) concurrentHashMap.get(numValueOf);
        if (number != null && number.shortValue() >= 2) {
            return false;
        }
        concurrentHashMap.put(numValueOf, Short.valueOf(number != null ? (short) (number.shortValue() + 1) : (short) 1));
        return true;
    }
}
