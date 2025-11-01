package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75173cb extends C0RQ implements Function1 {
    public static final C75173cb A00 = new C75173cb();

    public C75173cb() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        C80023nd c80023nd = (C80023nd) obj;
        C24750yX.A0G(c80023nd, 0);
        State state = (State) c80023nd.A00(State.class);
        boolean z = true;
        if (state != null && (i = state.callState) != 4 && i != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
