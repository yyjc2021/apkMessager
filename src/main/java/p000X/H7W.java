package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class H7W implements Function {
    public static final H7W A00 = new H7W();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        C24750yX.A0F(abstractCollection);
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            GL4 gl4 = (GL4) it.next();
            byte[] bArrA05 = AbstractC29151Hw.A01.A05(gl4.A04);
            Integer num = "65539".equals(gl4.A02) ? C0RG.A01 : C0RG.A00;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            HashSet hashSetA0m = ECJ.A0m(num, "deviceEndpointType", hashSetA0x, hashSetA0x);
            C24750yX.A0F(bArrA05);
            String strA00 = AbstractC33410FpB.A00(bArrA05);
            C2N6.A07(strA00, "publicIdentityKey");
            Long l = gl4.A01;
            String str = gl4.A03;
            Boolean bool = gl4.A00;
            C24750yX.A0C(bool);
            builder.add((Object) new C34220GDd(num, l, str, strA00, hashSetA0m, bool.booleanValue()));
        }
        return builder.build();
    }
}
