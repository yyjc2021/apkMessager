package androidx.compose.animation.core;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C18O;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", m489f = "InfiniteTransition.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InfiniteTransition$run$1$1$3 extends C0NU implements Function2 {
    public /* synthetic */ float F$0;
    public int label;

    public InfiniteTransition$run$1$1$3(InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        InfiniteTransition$run$1$1$3 infiniteTransition$run$1$1$3 = new InfiniteTransition$run$1$1$3(interfaceC09350Kg);
        infiniteTransition$run$1$1$3.F$0 = C18N.A00(obj);
        return infiniteTransition$run$1$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((InfiniteTransition$run$1$1$3) create(Float.valueOf(C18N.A00(obj)), (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        return Boolean.valueOf(C18O.A1T((this.F$0 > 0.0f ? 1 : (this.F$0 == 0.0f ? 0 : -1))));
    }
}
