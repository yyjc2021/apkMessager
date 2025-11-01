package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Pxo */
/* loaded from: classes10.dex */
public abstract class AbstractC53011Pxo {
    public static final List A00(Iterable iterable, Function1 function1) {
        if (iterable == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(function1.invoke(it.next()));
        }
        return AbstractC12100Xa.A0m(arrayListA1R);
    }
}
