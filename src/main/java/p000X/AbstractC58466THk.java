package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.THk */
/* loaded from: classes11.dex */
public abstract class AbstractC58466THk {
    public static final TNS A00(C59567Tsa c59567Tsa) {
        Function1 function1;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        TGV tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A08);
        if (tgvA00 == null || (function1 = (Function1) tgvA00.A01) == null || !AbstractC165627oS.A1Z(arrayListA0t, function1)) {
            return null;
        }
        return (TNS) arrayListA0t.get(0);
    }

    public static final String A01(int i) {
        if (i == 0) {
            return C18M.A00(158);
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return AbstractC93724aA.A00(947);
        }
        if (i == 5) {
            return C18M.A00(69);
        }
        if (i == 6) {
            return AbstractC36434HSp.A00(96);
        }
        if (i == 7) {
            return AbstractC36434HSp.A00(270);
        }
        return null;
    }
}
