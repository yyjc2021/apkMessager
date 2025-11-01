package p000X;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KEQ implements InterfaceC44455Kwx {
    public int A00;
    public L02 A01;
    public WeakReference A02;
    public Set A03;

    @Override // p000X.InterfaceC44455Kwx
    public void Bmf(C0L8 c0l8, List list) {
    }

    @Override // p000X.InterfaceC44455Kwx
    public void Bmg(Object obj) {
        C118825ig c118825ig = (C118825ig) this.A02.get();
        if (c118825ig == null || AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A00) == null) {
            return;
        }
        C36597Ha8 c36597Ha8 = AbstractC42032JuC.A01(c118825ig).A00;
        L02 l02 = this.A01;
        Object objA02 = c36597Ha8.A00.A03(c118825ig.A00, l02.BGX()).A02(AbstractC42032JuC.A04(c118825ig), l02, c118825ig);
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((InterfaceC44455Kwx) it.next()).Bmg(objA02);
        }
    }
}
