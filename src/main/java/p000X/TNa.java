package p000X;

import androidx.compose.runtime.Recomposer;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TNa {
    public static C59919Tzs A00(C59919Tzs c59919Tzs, Object obj, Object obj2, Object obj3) {
        TBZ tbz = new TBZ();
        tbz.A01 = obj;
        tbz.A00 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59919Tzs.A04(obj3, tbz);
    }

    public static final void A01(T9n t9n) {
        C0WC c0wc;
        UE1 ue1;
        U09 u09;
        do {
            c0wc = Recomposer.A0Q;
            ue1 = (UE1) c0wc.getValue();
            u09 = (U09) ue1;
            C59919Tzs c59919Tzs = u09.A00;
            if (!c59919Tzs.containsKey(t9n)) {
                if (u09.isEmpty()) {
                    u09 = new U09(c59919Tzs.A04(t9n, new TBZ()), t9n, t9n);
                } else {
                    Object obj = u09.A02;
                    Object obj2 = c59919Tzs.get(obj);
                    C24750yX.A0F(obj2);
                    u09 = new U09(A00(A00(c59919Tzs, ((TBZ) obj2).A01, t9n, obj), obj, C58478TIi.A00, t9n), u09.A01, t9n);
                }
            }
            if (ue1 == u09) {
                return;
            }
        } while (!c0wc.AH4(ue1, u09));
    }

    public static final void A02(T9n t9n) {
        C0WC c0wc;
        UE1 ue1;
        U09 u09;
        do {
            c0wc = Recomposer.A0Q;
            ue1 = (UE1) c0wc.getValue();
            u09 = (U09) ue1;
            C59919Tzs c59919TzsA00 = u09.A00;
            TBZ tbz = (TBZ) c59919TzsA00.get(t9n);
            if (tbz != null) {
                TW8 tw8 = c59919TzsA00.A00;
                TW8 tw8A0J = tw8.A0J(t9n, AnonymousClass001.A03(t9n), 0);
                if (tw8 != tw8A0J) {
                    if (tw8A0J == null) {
                        c59919TzsA00 = C59919Tzs.A02;
                        C24750yX.A0K(c59919TzsA00, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
                    } else {
                        c59919TzsA00 = new C59919Tzs(tw8A0J, c59919TzsA00.size() - 1);
                    }
                }
                Object obj = tbz.A01;
                C58478TIi c58478TIi = C58478TIi.A00;
                boolean zA1X = AbstractC93744aC.A1X(obj, c58478TIi);
                if (zA1X) {
                    Object obj2 = c59919TzsA00.get(obj);
                    C24750yX.A0F(obj2);
                    c59919TzsA00 = A00(c59919TzsA00, ((TBZ) obj2).A01, tbz.A00, obj);
                }
                Object obj3 = tbz.A00;
                boolean z = false;
                if (obj3 != c58478TIi) {
                    z = true;
                    Object obj4 = c59919TzsA00.get(obj3);
                    C24750yX.A0F(obj4);
                    c59919TzsA00 = A00(c59919TzsA00, tbz.A01, ((TBZ) obj4).A00, obj3);
                }
                u09 = new U09(c59919TzsA00, !zA1X ? tbz.A00 : u09.A01, !z ? tbz.A01 : u09.A02);
            }
            if (ue1 == u09) {
                return;
            }
        } while (!c0wc.AH4(ue1, u09));
    }
}
