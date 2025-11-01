package androidx.lifecycle;

import kotlin.Deprecated;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;

/* loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements C4D0 {

    @DebugMetadata(m488c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", m489f = "Lifecycle.jvm.kt", i = {}, m490l = {88}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1 */
    public final class C00601 extends C0NU implements Function2 {
        public final /* synthetic */ Function2 $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00601(Function2 function2, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$block = function2;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return LifecycleCoroutineScope.this.new C00601(this.$block, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C00601) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                Function2 function2 = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, function2, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        }
    }

    public abstract Lifecycle getLifecycle$lifecycle_common();

    @Deprecated(message = "launchWhenStarted is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.STARTED.")
    public final InterfaceC880948m launchWhenStarted(Function2 function2) {
        return AbstractC42681u7.A02(null, null, new C00601(function2, null), this, 3);
    }
}
