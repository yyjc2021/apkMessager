package p000X;

import com.facebook.odin.model.Example;
import com.facebook.odin.model.ExampleContext;
import com.facebook.odin.model.FeatureData;
import com.facebook.odin.model.Type;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtZ implements OU5 {
    public NN2 A00;

    @Override // p000X.OU5
    public C46107LqW CiD(C5GU c5gu, String str) {
        C47R[] c47rArr = Example.A04;
        Type type = Type.A0D;
        C47R[] c47rArr2 = FeatureData.A0E;
        C17700kr c17700kr = C17700kr.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        AbstractC165617oR.A1V(c17700kr, 7, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 12);
        FeatureData featureData = new FeatureData();
        featureData.A03 = "";
        featureData.A02 = type;
        featureData.A01 = -1L;
        featureData.A00 = -1.0d;
        featureData.A04 = str;
        featureData.A0D = false;
        featureData.A07 = c17700kr;
        featureData.A06 = c17700kr;
        featureData.A08 = c17700kr;
        featureData.A05 = c17700kr;
        featureData.A0B = c08540FuA0E;
        featureData.A0A = c08540FuA0E;
        featureData.A0C = c08540FuA0E;
        featureData.A09 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Example example = new Example(ExampleContext.A05, ECI.A15("", featureData));
        NN2 nn2 = this.A00;
        if (nn2 == null) {
            throw AnonymousClass001.A0O();
        }
        C46107LqW c46107LqWA00 = NN2.A00(c5gu, nn2, C24750yX.A07(example));
        if (!c46107LqWA00.A02) {
            return AbstractC44811L6q.A0H(c46107LqWA00, Double.valueOf(0.0d), false);
        }
        List list = (List) c46107LqWA00.A00;
        C24750yX.A0G(list, 0);
        double dExp = Math.exp(((Number) list.get(1)).doubleValue());
        Iterator it = list.iterator();
        double dExp2 = 0.0d;
        while (it.hasNext()) {
            dExp2 += Math.exp(((Number) it.next()).doubleValue());
        }
        return AbstractC44810L6p.A0P(Double.valueOf(dExp / dExp2), null, true);
    }
}
