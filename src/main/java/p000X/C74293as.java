package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.3as */
/* loaded from: classes2.dex */
public final class C74293as implements C0RO, Function3 {

    /* renamed from: $t */
    public final int f334$t;
    public final Object A00;

    @NeverInline
    public C74293as(Object obj, int i) {
        this.f334$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        if (this.f334$t != 0) {
            Object obj4 = this.A00;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C42911uX.A01;
            return new C59841TyX(obj4, obj2, 2);
        }
        Function1 function1 = (Function1) this.A00;
        String str = C42811uK.__redex_internal_original_name;
        function1.invoke(obj);
        return C0Es.A00;
    }
}
