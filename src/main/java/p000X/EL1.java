package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EL1 implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f1680$t;
    public final Object A00;

    public EL1(InterfaceC36347HOy interfaceC36347HOy) {
        this.f1680$t = 5;
        this.A00 = interfaceC36347HOy;
    }

    @Override // p000X.InterfaceC878647k
    public final /* synthetic */ ListenableFuture A8o(Object obj) {
        if (5 - this.f1680$t != 0) {
            return (ListenableFuture) ((Function1) this.A00).invoke(obj);
        }
        return C1E6.A09(obj == null ? ImmutableList.m410of() : ((InterfaceC36347HOy) this.A00).BMW(obj));
    }

    public EL1(Function1 function1, int i) {
        this.f1680$t = i;
        if (i == 0) {
            C24750yX.A0G(function1, 1);
        }
        this.A00 = function1;
    }
}
