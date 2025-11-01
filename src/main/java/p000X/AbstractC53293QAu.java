package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.QAu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53293QAu {
    public static final C55391Rh7 A00(Function1 function1) {
        QMo qMo = new QMo();
        RZ4 rz4 = new RZ4();
        rz4.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(rz4);
        C55394RhA c55394RhAA00 = RZH.A00(rz4);
        C55391Rh7 c55391Rh7 = new C55391Rh7();
        c55391Rh7.A00 = c55394RhAA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55391Rh7;
    }
}
