package p000X;

import java.util.ArrayList;
import org.pytorch.executorch.EValue;

/* loaded from: classes9.dex */
public final class Nt8 implements OU1 {
    @Override // p000X.OU1
    public /* bridge */ /* synthetic */ Object DFY(C22571Anq c22571Anq, Object obj) {
        EValue[] eValueArr = (EValue[]) obj;
        C24750yX.A0G(eValueArr, 1);
        ArrayList arrayListA0u = AnonymousClass001.A0u(eValueArr.length);
        for (EValue eValue : eValueArr) {
            arrayListA0u.add(eValue.toTensor().getDataAsFloatArray());
        }
        return arrayListA0u;
    }
}
