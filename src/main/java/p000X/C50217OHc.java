package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;

/* renamed from: X.OHc */
/* loaded from: classes9.dex */
public final class C50217OHc implements BiConsumer {

    /* renamed from: $t */
    public final int f3024$t;
    public final Object A00;

    @NeverInline
    public C50217OHc(Object obj, int i) {
        this.f3024$t = i;
        this.A00 = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        if (this.f3024$t != 0) {
            ((Function2) this.A00).invoke(obj, obj2);
        } else {
            ((LV2) this.A00).A08((LVK) obj);
        }
    }
}
