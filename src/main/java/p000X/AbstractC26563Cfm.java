package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cfm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26563Cfm {
    public static final C2G2 A00(Function1 function1, int i, long j) {
        DVP dvp = new DVP();
        dvp.A00 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G2(dvp, new C49402Fq(AbstractC22353AkE.A0o(DV8.A00, 3, false), new C22397Akx(i, 13), j));
    }
}
