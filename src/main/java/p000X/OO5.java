package p000X;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OO5 extends C0RQ implements Function0 {
    public static final OO5 A00 = new OO5();

    public OO5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1BN.A0A();
        C061204t c061204t = C48123MuB.A04;
        C061204t c061204t2 = AbstractC061304u.A0j;
        Set set = AbstractC16210gf.A03;
        AbstractC44810L6p.A1K(C1CO.A08(), 36314107401543791L);
        C18P.A1I(c061204t2, set);
        C48123MuB c48123MuB = new C48123MuB();
        c48123MuB.A00 = c061204t2;
        c48123MuB.A01 = set;
        c48123MuB.A02 = C50368OOe.A01(c48123MuB, 17);
        c48123MuB.A03 = C50368OOe.A01(c48123MuB, 18);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48123MuB;
    }
}
