package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C61742r3;
import p000X.InterfaceC09350Kg;

/* loaded from: classes2.dex */
public abstract class RepeatOnLifecycleKt {
    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, Function2 function2, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00;
        if (state != Lifecycle.State.INITIALIZED) {
            return (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED || (objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C61742r3(lifecycle, state, function2, null, 1))) != C0AY.A02) ? C0Es.A00 : objA00;
        }
        throw AnonymousClass001.A0L("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function2 function2, InterfaceC09350Kg interfaceC09350Kg) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, function2, interfaceC09350Kg);
        if (objRepeatOnLifecycle != C0AY.A02) {
            return C0Es.A00;
        }
        return objRepeatOnLifecycle;
    }
}
