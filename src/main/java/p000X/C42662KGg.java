package p000X;

import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KGg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42662KGg implements InterfaceC44535KyH {
    public final List A00 = AnonymousClass001.A0t();

    @Override // p000X.InterfaceC44535KyH
    public synchronized void CbO(Matrix matrix) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44535KyH) it.next()).CbO(matrix);
        }
    }

    @Override // p000X.InterfaceC44535KyH
    public synchronized void CbP(Matrix matrix) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44535KyH) it.next()).CbP(matrix);
        }
    }

    @Override // p000X.InterfaceC44535KyH
    public synchronized void CbQ(Matrix matrix) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44535KyH) it.next()).CbQ(matrix);
        }
    }
}
