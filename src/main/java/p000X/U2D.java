package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U2D extends C0RQ implements Function1 {
    public static final U2D A00 = new U2D();

    public U2D() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        U2C u2c = U2C.A00;
        U3P u3pA00 = U3P.A00(obj, 3);
        TYT tyt = new TYT();
        tyt.A01 = u2c;
        tyt.A00 = u3pA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyt;
    }
}
