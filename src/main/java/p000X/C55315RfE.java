package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.RfE */
/* loaded from: classes10.dex */
public final class C55315RfE extends C0RQ implements Function0 {
    public static final C55315RfE A00 = new C55315RfE();

    public C55315RfE() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        RgL rgL = RgL.A00;
        C24750yX.A0G(rgL, 0);
        QMo qMo = new QMo();
        RZ3 rz3 = new RZ3();
        rz3.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rgL.invoke(rz3);
        C55394RhA c55394RhAA00 = RZH.A00(rz3);
        C55389Rh5 c55389Rh5 = new C55389Rh5();
        c55389Rh5.A00 = c55394RhAA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55389Rh5;
    }
}
