package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S7B extends AbstractC58693Tb5 {
    public static final S7B A00 = new S7B();

    public S7B() {
        this.A00 = "Undefined intrinsics block and it is required";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC60140UAg
    public InterfaceC60141UAh Bjs(UCG ucg, List list, long j) {
        int iA03;
        int iA02;
        Function1 function1A00;
        int i;
        TUX tux;
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                ?? A0r = C18O.A0r(list);
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    TUX tuxBju = ((UCI) list.get(i2)).Bju(j);
                    iMax = Math.max(tuxBju.A01, iMax);
                    iMax2 = Math.max(tuxBju.A00, iMax2);
                    A0r.add(tuxBju);
                }
                iA03 = TVn.A02(j, iMax);
                iA02 = TVn.A01(j, iMax2);
                i = 21;
                tux = A0r;
            } else {
                TUX tuxBju2 = ((UCI) list.get(0)).Bju(j);
                iA03 = TVn.A02(j, tuxBju2.A01);
                iA02 = TVn.A01(j, tuxBju2.A00);
                i = 20;
                tux = tuxBju2;
            }
            function1A00 = U3P.A00(tux, i);
        } else {
            iA03 = Constraints.A03(j);
            iA02 = Constraints.A02(j);
            function1A00 = U2K.A00;
        }
        return UCG.A00(ucg, function1A00, iA03, iA02);
    }
}
