package p000X;

import com.google.common.base.Predicate;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8u1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8u1 implements Predicate {

    /* renamed from: $t */
    public final int f560$t;
    public final Object A00;

    public C8u1(Object obj, int i) {
        this.f560$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Predicate
    public final /* synthetic */ boolean apply(Object obj) {
        switch (this.f560$t) {
            case 1:
                C201569hP c201569hP = (C201569hP) obj;
                return (c201569hP == null || c201569hP.A00 == null || c201569hP.A03 == null || c201569hP.A05 == null) ? false : true;
            case 2:
                Comparable comparable = (Comparable) obj;
                Object obj2 = this.A00;
                C24750yX.A0I(comparable, obj2);
                return comparable.compareTo(obj2) >= 0;
            default:
                return AbstractC165627oS.A1Z(obj, (Function1) this.A00);
        }
    }
}
