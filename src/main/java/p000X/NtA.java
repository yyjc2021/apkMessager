package p000X;

import java.util.Iterator;
import org.pytorch.executorch.EValue;

/* loaded from: classes9.dex */
public final class NtA implements OU1 {
    @Override // p000X.OU1
    public /* bridge */ /* synthetic */ Object DFY(C22571Anq c22571Anq, Object obj) {
        EValue[] eValueArr = (EValue[]) obj;
        C24750yX.A0G(eValueArr, 1);
        float[] dataAsFloatArray = eValueArr[0].toTensor().getDataAsFloatArray();
        C24750yX.A0F(dataAsFloatArray);
        Iterator it = new C0QV(new C10K(dataAsFloatArray, 1)).iterator();
        if (!it.hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object next = it.next();
        if (it.hasNext()) {
            float fA00 = C18N.A00(((C0BU) next).A01);
            do {
                Object next2 = it.next();
                float fA002 = C18N.A00(((C0BU) next2).A01);
                if (Float.compare(fA00, fA002) < 0) {
                    next = next2;
                    fA00 = fA002;
                }
            } while (it.hasNext());
        }
        return next;
    }
}
