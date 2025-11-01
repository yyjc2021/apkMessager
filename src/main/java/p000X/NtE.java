package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class NtE implements InterfaceC50839Of9 {
    public int A00;

    @Override // p000X.OU3
    public /* bridge */ /* synthetic */ List DFd(C22571Anq c22571Anq) {
        C24750yX.A0G(c22571Anq, 0);
        List list = (List) c22571Anq.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA1R, ((C46105LqR) it.next()).A02);
        }
        long[] jArrA19 = AbstractC12100Xa.A19(arrayListA1R);
        long j = this.A00;
        return C24750yX.A07(Tensor.fromBlob(jArrA19, new long[]{j, list.size() / j}));
    }
}
