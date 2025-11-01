package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4NM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NM implements Function {

    /* renamed from: $t */
    public final int f363$t = 1;
    public final Object A00;

    public C4NM(Function1 function1) {
        C24750yX.A0G(function1, 1);
        this.A00 = function1;
    }

    @Override // com.google.common.base.Function
    public final /* synthetic */ Object apply(Object obj) {
        if (this.f363$t == 0) {
            return ((Function1) this.A00).invoke(obj);
        }
        Function function = (Function) ((ImmutableMap) this.A00).get(obj);
        if (function == null) {
            function = C275219w.A03;
        }
        return function.apply(obj);
    }

    public C4NM(ImmutableMap immutableMap) {
        this.A00 = immutableMap;
    }
}
