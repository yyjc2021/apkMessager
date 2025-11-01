package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYT implements InterfaceC60042U5c {
    public Function1 A00;
    public Function1 A01;

    public TYT(Function1 function1, Function1 function12) {
        this.A01 = function1;
        this.A00 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
