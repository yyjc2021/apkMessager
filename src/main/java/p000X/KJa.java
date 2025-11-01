package p000X;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KJa implements InterfaceC44368KvW {
    public int A00;
    public SparseArray A01;
    public C41676Jlb A02;
    public JWX A03;

    @Override // p000X.InterfaceC44368KvW
    public boolean DL1(int i, Object obj) {
        if (AbstractC41105JcE.A01(obj, this.A00, i)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = ((List) obj).iterator();
            boolean z = false;
            while (it.hasNext()) {
                L02 l02A14 = AbstractC36435HSq.A14(it);
                L02 l02A00 = KK2.A00(this.A02, this.A03, l02A14);
                arrayListA0t.add(l02A00);
                if (l02A14 != l02A00) {
                    z = true;
                }
            }
            if (z) {
                this.A01.put(i, arrayListA0t);
            }
        }
        return false;
    }
}
