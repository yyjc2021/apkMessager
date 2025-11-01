package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.3ET */
/* loaded from: classes2.dex */
public abstract class C3ET {
    public static Object A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Map map) throws IOException {
        C37991kY c37991kY = (C37991kY) abstractC78133k5.A1k();
        InterfaceC89754Go interfaceC89754GoA1B = abstractC78133k5.A1B();
        Preconditions.checkNotNull(interfaceC89754GoA1B.AWA("type"));
        Preconditions.checkArgument(interfaceC89754GoA1B.AWA("type") instanceof C2R9);
        C2R9 c2r9 = (C2R9) interfaceC89754GoA1B.AWA("type");
        Preconditions.checkNotNull(c2r9);
        String str = c2r9._value;
        Preconditions.checkArgument(map.containsKey(str));
        InterfaceC89754Go interfaceC89754GoAWA = interfaceC89754GoA1B.AWA(str);
        Preconditions.checkNotNull(interfaceC89754GoAWA);
        try {
            return c37991kY.A0c(c4mv, Class.forName(AnonymousClass001.A0c(str, map))).A0P(c37991kY.A09().A05(interfaceC89754GoAWA.toString()), c4mv);
        } catch (ClassNotFoundException e) {
            throw AnonymousClass001.A0H(e.getMessage());
        }
    }
}
