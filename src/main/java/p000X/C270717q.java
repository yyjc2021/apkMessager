package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17q */
/* loaded from: classes.dex */
public final class C270717q implements Comparator {

    /* renamed from: $t */
    public final int f56$t;
    public final Object A00;

    @NeverInline
    public C270717q(Object obj, int i) {
        this.f56$t = i;
        this.A00 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f56$t) {
            case 0:
                Map map = (Map) this.A00;
                List list = C0q2.A05;
                return (int) (AnonymousClass001.A07(map.get(obj)) - AnonymousClass001.A07(map.get(obj2)));
            case 1:
                return ((C14R) obj2).A01 - ((C14R) obj).A01;
            default:
                for (Function1 function1 : (Function1[]) this.A00) {
                    int iA00 = C06B.A00((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (iA00 != 0) {
                        return iA00;
                    }
                }
                return 0;
        }
    }
}
