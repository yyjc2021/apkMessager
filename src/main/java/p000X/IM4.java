package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IM4 extends C1H4 {
    public C41691Jls A00;
    public List A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        int i = 0;
        for (Object obj : this.A01) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            c2h4A0V.A00(this.A00.A01(AbstractC22353AkE.A09(c2h4A0V), ((C41901JrM) obj).A00, this.A02, i, false, false, true));
            i = i2;
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
