package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2xo */
/* loaded from: classes2.dex */
public final class C65472xo extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $rethrowCaught;
    public final /* synthetic */ Function1 $unsafeTransformer;
    public final /* synthetic */ C479529d this$0;
    public final /* synthetic */ C479529d this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C65472xo(C479529d c479529d, C479529d c479529d2, Function1 function1, boolean z) {
        super(1);
        this.$unsafeTransformer = function1;
        this.this$0$inline_fun = c479529d;
        this.$rethrowCaught = z;
        this.this$0 = c479529d2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        try {
            this.this$0.A00.set(this.$unsafeTransformer.invoke(obj));
        } finally {
            if (z) {
            }
            return C0Es.A00;
        }
        return C0Es.A00;
    }
}
