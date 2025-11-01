package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.4Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91154Ni implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f366$t;
    public final Object A00;

    @NeverInline
    public C91154Ni(Object obj, int i) {
        this.f366$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        switch (this.f366$t) {
            case 0:
            case 1:
                return new C1FJ(AnonymousClass001.A0K());
            default:
                return (ListenableFuture) ((Function1) this.A00).invoke(obj);
        }
    }
}
