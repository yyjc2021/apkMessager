package p000X;

import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* renamed from: X.18C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18C implements Function {

    /* renamed from: $t */
    public final int f78$t;
    public final Object A00;

    public C18C(Function1 function1, int i) {
        this.f78$t = i;
        this.A00 = function1;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return ((Function1) this.A00).invoke(obj);
    }
}
