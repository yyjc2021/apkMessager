package p000X;

import java.security.GeneralSecurityException;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PPE extends POo {
    public static final PPE A00 = new PPE();

    public Class A00(Class wrapperClassObject) {
        try {
            Map map = ((QI0) C53736Qa2.A01.A00.get()).A01;
            if (map.containsKey(wrapperClassObject)) {
                return ((InterfaceC55884Rrf) map.get(wrapperClassObject)).AtH();
            }
            throw AbstractC50865Og0.A13(wrapperClassObject, "No input primitive class for ", AnonymousClass001.A0k());
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public Object A01(C52658Pr6 primitiveSet, Class clazz) throws GeneralSecurityException {
        Map map = ((QI0) C53736Qa2.A01.A00.get()).A01;
        if (!map.containsKey(clazz)) {
            throw AbstractC50865Og0.A14(clazz, "No wrapper found for ", AnonymousClass001.A0k());
        }
        InterfaceC55884Rrf interfaceC55884Rrf = (InterfaceC55884Rrf) map.get(clazz);
        Class cls = primitiveSet.A02;
        Class clsAtH = interfaceC55884Rrf.AtH();
        if (cls.equals(clsAtH) && clsAtH.equals(cls)) {
            return interfaceC55884Rrf.DLy(primitiveSet);
        }
        throw AbstractC44810L6p.A0w("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }
}
