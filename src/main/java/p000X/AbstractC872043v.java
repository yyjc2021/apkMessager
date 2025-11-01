package p000X;

import java.util.Collection;
import java.util.Iterator;
import kotlinx.serialization.encoding.Decoder;

/* renamed from: X.43v */
/* loaded from: classes3.dex */
public abstract class AbstractC872043v implements C47R {
    public int A01(Object obj) {
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 0);
        return collection.size();
    }

    public abstract Object A02(Object obj);

    public void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        C4F7 c4f7 = (C4F7) this;
        C24750yX.A0G(interfaceC56098Rvo, 0);
        c4f7.A08(obj, i, interfaceC56098Rvo.AN8(c4f7.A00, c4f7.getDescriptor(), i));
    }

    public abstract int A04(Object obj);

    public abstract Object A05();

    public abstract Object A06(Object obj);

    public Iterator A07(Object obj) {
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 0);
        return collection.iterator();
    }

    @Override // p000X.C4DL
    public Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        Object objA05 = A05();
        int iA04 = A04(objA05);
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(getDescriptor());
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(getDescriptor());
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(getDescriptor());
                return A06(objA05);
            }
            A03(objA05, interfaceC56098RvoABN, iAMp + iA04, true);
        }
    }
}
