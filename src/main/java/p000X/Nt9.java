package p000X;

import org.pytorch.executorch.EValue;

/* loaded from: classes9.dex */
public final class Nt9 implements OU1 {
    @Override // p000X.OU1
    public /* bridge */ /* synthetic */ Object DFY(C22571Anq c22571Anq, Object obj) {
        EValue[] eValueArr = (EValue[]) obj;
        C24750yX.A0G(eValueArr, 1);
        return eValueArr[0].toTensor().getDataAsFloatArray();
    }
}
