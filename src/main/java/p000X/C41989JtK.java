package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JtK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41989JtK {
    public static final C41989JtK A00 = new C41989JtK();

    public static final int A00(EnumC40026Iyq enumC40026Iyq, List list) {
        Integer numAIh;
        C24750yX.A0G(list, 0);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                numAIh = C42398K6a.A00.AIh(enumC40026Iyq);
                break;
            }
            numAIh = AbstractC36438HSt.A0c(it).AIh(enumC40026Iyq);
            if (numAIh != null) {
                break;
            }
        }
        return numAIh.intValue();
    }

    public static final C2I2 A01(EnumC39850Ivv enumC39850Ivv, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2I2 c2i2DGE = AbstractC36438HSt.A0c(it).DGE(enumC39850Ivv);
            if (c2i2DGE != null) {
                return c2i2DGE;
            }
        }
        return C42398K6a.A00.DGE(enumC39850Ivv);
    }

    public static final ArrayList A02(C41989JtK c41989JtK, EnumC84963xC enumC84963xC) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (enumC84963xC != EnumC84963xC.A0R) {
            arrayListA0t.add(enumC84963xC);
            arrayListA0t.addAll(A02(c41989JtK, C41829JpK.A00(enumC84963xC).B4X()));
        }
        return arrayListA0t;
    }
}
