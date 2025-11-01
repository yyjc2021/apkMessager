package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class H7X implements Function {
    public static final H7X A00 = new H7X();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        GL4 gl4 = (GL4) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (gl4 != null) {
            byte[] bArrA05 = AbstractC29151Hw.A01.A05(gl4.A04);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Integer num = C0RG.A01;
            HashSet hashSetA0m = ECJ.A0m(num, "deviceEndpointType", hashSetA0x, hashSetA0x);
            C24750yX.A0F(bArrA05);
            String strA00 = AbstractC33410FpB.A00(bArrA05);
            C2N6.A07(strA00, "publicIdentityKey");
            builder.add((Object) new C34220GDd(num, gl4.A01, null, strA00, hashSetA0m, false));
        }
        return builder.build();
    }
}
