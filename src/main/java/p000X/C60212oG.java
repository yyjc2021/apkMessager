package p000X;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.2oG */
/* loaded from: classes2.dex */
public final class C60212oG extends AbstractC63452u2 {
    public Map A00;
    public final C0M4 A01;

    public C60212oG() {
        super((C2EJ) C272118f.A01(131227));
        this.A01 = new C271818c(98396);
        this.A00 = Collections.synchronizedMap(new WeakHashMap());
    }

    public static boolean A00(C60212oG c60212oG) {
        C28441Es c28441Es = (C28441Es) c60212oG.A01.get();
        if (c28441Es.A00 == null) {
            C28441Es.A00(c28441Es);
        }
        return c28441Es.A00 == C0RG.A0C;
    }

    public void A08(String str) {
        if (A00(this)) {
            A06("total_request", 1L);
            Map map = this.A00;
            Number numberA0m = C18N.A0m(str, map);
            if (numberA0m != null) {
                C18N.A1N(str, map, numberA0m.intValue() + 1);
            } else {
                C18N.A1N(str, map, 1);
                A06("unique_request", 1L);
            }
        }
    }
}
