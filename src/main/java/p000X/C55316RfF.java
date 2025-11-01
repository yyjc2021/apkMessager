package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.RfF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55316RfF extends C0RQ implements Function0 {
    public static final C55316RfF A00 = new C55316RfF();

    public C55316RfF() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        RgP rgP = RgP.A00;
        C24750yX.A0G(rgP, 0);
        QMo qMo = new QMo();
        RZ6 rz6 = new RZ6();
        rz6.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rgP.invoke(rz6);
        C55394RhA c55394RhAA00 = RZH.A00(rz6);
        C55390Rh6 c55390Rh6 = new C55390Rh6();
        c55390Rh6.A00 = c55394RhAA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55390Rh6;
    }
}
