package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SO0 extends AbstractC57240SjS {
    public C30441Nv A00;
    public C30441Nv A01;
    public C59351Tmn A02;

    @NeverInline
    public SO0(C30441Nv c30441Nv, C30441Nv c30441Nv2, C59351Tmn c59351Tmn) {
        this.A02 = c59351Tmn;
        this.A01 = c30441Nv;
        this.A00 = c30441Nv2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
