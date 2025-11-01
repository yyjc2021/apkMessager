package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S4K extends S4M {
    public final C58622TZv A00;

    public S4K(Function1 function1) {
        super(new C59815Ty7(8));
        C58622TZv c58622TZv = new C58622TZv();
        c58622TZv.A00 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58622TZv;
    }
}
