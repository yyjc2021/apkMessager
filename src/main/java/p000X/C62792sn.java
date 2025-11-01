package p000X;

import com.google.common.base.Predicate;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62792sn implements Predicate {

    /* renamed from: $t */
    public final int f199$t;
    public final Object A00;

    @NeverInline
    public C62792sn(Object obj, int i) {
        this.f199$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        switch (this.f199$t) {
            case 0:
                return !((C1F2) this.A00).A01();
            case 1:
            case 2:
            default:
                Comparable comparable = (Comparable) obj;
                Object obj2 = this.A00;
                C24750yX.A0G(comparable, 0);
                return comparable.compareTo(obj2) >= 0;
            case 3:
                return AnonymousClass001.A1U(((Function1) this.A00).invoke(obj));
        }
    }
}
