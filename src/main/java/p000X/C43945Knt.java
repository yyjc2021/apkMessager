package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Knt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43945Knt extends C0RQ implements Function1 {
    public static final C43945Knt A00 = new C43945Knt();

    public C43945Knt() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list;
        J9T j9t = (J9T) obj;
        if (j9t == null || (list = j9t.A01) == null) {
            return null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC22356AkH.A1V(j9t, it.next(), arrayListA1R);
        }
        return arrayListA1R;
    }
}
