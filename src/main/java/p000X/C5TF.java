package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5TF */
/* loaded from: classes4.dex */
public final class C5TF {
    public static final Map A01 = C05A.A0D(new C03R(EnumC84593wU.A0M, 36), new C03R(EnumC84593wU.A0J, 42), new C03R(EnumC84593wU.A0O, 18), new C03R(EnumC84593wU.A0I, 43), new C03R(EnumC84593wU.A05, 14), new C03R(EnumC84593wU.A0C, 7), new C03R(EnumC84593wU.A0Q, 3), new C03R(EnumC84593wU.A07, 1), new C03R(EnumC84593wU.A0D, 31), new C03R(EnumC84593wU.A0N, 59), new C03R(EnumC84593wU.A0B, 4), new C03R(EnumC84593wU.A0H, 2), new C03R(EnumC84593wU.A0P, 95), new C03R(EnumC84593wU.A0E, 80), new C03R(EnumC84593wU.A04, 111), new C03R(EnumC84593wU.A09, 112), new C03R(EnumC84593wU.A08, 115), new C03R(EnumC84593wU.A0A, 121), new C03R(EnumC84593wU.A0Y, 106), new C03R(EnumC84593wU.A0K, 172), new C03R(EnumC84593wU.A0R, 196));
    public final C273418w A00 = C273318u.A00(98641);

    public static final Capabilities A00(ImmutableSet immutableSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            Object obj = A01.get(it.next());
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        int[] iArrA18 = AbstractC12100Xa.A18(arrayList);
        C1DG c1dg = Capabilities.A01;
        Capabilities capabilities = AbstractC84663wf.A02;
        Capabilities capabilitiesA02 = c1dg.A02(Arrays.copyOf(iArrA18, iArrA18.length));
        C24750yX.A0G(capabilities, 0);
        C24750yX.A0G(capabilitiesA02, 1);
        BitSet bitSet = new BitSet();
        bitSet.or(capabilities.A00);
        bitSet.andNot(capabilitiesA02.A00);
        return new Capabilities(bitSet);
    }
}
