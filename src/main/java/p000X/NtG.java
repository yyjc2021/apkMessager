package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.pytorch.executorch.Tensor;

/* loaded from: classes9.dex */
public final class NtG implements InterfaceC50839Of9 {
    public int A00;
    public long A01;

    @Override // p000X.OU3
    public /* bridge */ /* synthetic */ List DFd(C22571Anq c22571Anq) {
        C24750yX.A0G(c22571Anq, 0);
        List list = (List) c22571Anq.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA1R, ((C46105LqR) it.next()).A02);
        }
        int i = this.A00;
        long[] jArr = new long[i];
        int i2 = 0;
        while (i2 < i) {
            jArr[i2] = i2 < arrayListA1R.size() ? AnonymousClass001.A07(arrayListA1R.get(i2)) : this.A01;
            i2++;
        }
        long j = i;
        return AbstractC16250gj.A1H(Tensor.fromBlob(jArr, new long[]{j}), Tensor.fromBlob(new long[]{j}, new long[]{1}));
    }
}
