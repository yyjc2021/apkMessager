package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63752ui implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f245$t;
    public final Object A00;

    public C63752ui(Function1 function1, int i) {
        this.f245$t = i;
        this.A00 = function1;
    }

    @Override // p000X.InterfaceC878647k
    public final /* synthetic */ ListenableFuture A8o(Object obj) {
        return (ListenableFuture) ((Function1) this.A00).invoke(obj);
    }
}
