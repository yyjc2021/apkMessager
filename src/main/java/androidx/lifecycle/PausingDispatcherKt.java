package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.C22561Ang;
import p000X.C42651u4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public abstract class PausingDispatcherKt {
    @Deprecated(message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final Object whenStarted(Lifecycle lifecycle, Function2 function2, InterfaceC09350Kg interfaceC09350Kg) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        return AbstractC42681u7.A00(interfaceC09350Kg, ((C42651u4) AbstractC42631u1.A00).A01, new C22561Ang(lifecycle, state, function2, null, 5));
    }
}
