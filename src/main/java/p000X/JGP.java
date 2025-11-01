package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGP {
    public static final C37158Hjc A00(InterfaceC881248q interfaceC881248q, Function1 function1) {
        C37158Hjc c37158Hjc = new C37158Hjc();
        c37158Hjc.A00 = interfaceC881248q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c37158Hjc);
        return c37158Hjc;
    }
}
