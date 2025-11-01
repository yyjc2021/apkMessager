package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Ta */
/* loaded from: classes2.dex */
public abstract class AbstractC52212Ta extends C4CK {
    public static final Function1 A01 = C75043cO.A00;
    public Function1 A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0kr] */
    @Override // p000X.C4CK
    public final void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(rect, 0);
        C18Q.A0W(view, recyclerView, c43651vw);
        C2IO.A02(null);
        Function1 function1 = this.A00;
        if (function1 == null) {
            function1 = A01;
            Function0 function0 = AbstractC82143rW.A06;
            C1HA c1ha = C1HA.A03;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1ha.compareTo(C1H9.A00()) >= 0) {
                Set set = C1H9.A00;
                if (!set.isEmpty()) {
                    ?? A0q = 0;
                    for (Object obj : set) {
                        String[] strArr = ((AnonymousClass493) obj).A00;
                        if (AbstractC061004r.A0I("Litho.DebugInfo", strArr) || AbstractC061004r.A0I("*", strArr)) {
                            A0q = C18O.A0q(A0q);
                            A0q.add(obj);
                        }
                    }
                    if (A0q == 0) {
                        A0q = C17700kr.A00;
                    }
                    if (!A0q.isEmpty()) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.put("name", "ItemDecorationWithNullMeasureFunction");
                        C81993rC c81993rC = new C81993rC(c1ha, "Litho.DebugInfo", (String) function0.invoke(), linkedHashMapA10, jCurrentTimeMillis);
                        Iterator it = A0q.iterator();
                        while (it.hasNext()) {
                            C18O.A1J(c81993rC, it);
                        }
                    }
                }
            }
        }
        A07(rect, view, c43651vw, recyclerView, function1);
    }

    public abstract void A07(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView, Function1 function1);
}
