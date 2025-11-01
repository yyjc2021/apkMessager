package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.An9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22530An9 extends C0RQ implements Function1 {
    public final /* synthetic */ int $originalThreadPriority;
    public final /* synthetic */ int $targetThreadPriority;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22530An9(int i, int i2) {
        super(1);
        this.$originalThreadPriority = i;
        this.$targetThreadPriority = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map mapA0y = AbstractC22355AkG.A0y(obj);
        mapA0y.put("event", "UnableToRaise");
        mapA0y.put("originalThreadPriority", String.valueOf(this.$originalThreadPriority));
        mapA0y.put("targetThreadPriority", String.valueOf(this.$targetThreadPriority));
        return C0Es.A00;
    }
}
