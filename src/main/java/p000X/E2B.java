package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E2B extends C0RQ implements Function1 {
    public static final E2B A00 = new E2B();

    public E2B() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        State state = (State) c80023nd.A00(State.class);
        if (state != null) {
            int i = state.callState;
            z = Integer.valueOf(i) != null && (i == 4 || i == 0);
        }
        return Boolean.valueOf(z);
    }
}
