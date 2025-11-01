package p000X;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.Ico, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38944Ico extends AbstractC42615KEk {
    public JOA A00;
    public WeakReference A01;

    @Override // p000X.InterfaceC44312KuX
    public boolean Bmj(InterfaceC44590KzA interfaceC44590KzA) {
        C36598Ha9 c36598Ha9 = (C36598Ha9) this.A01.get();
        if (c36598Ha9 == null) {
            return false;
        }
        Object objBMc = interfaceC44590KzA.BMc(c36598Ha9, this.A00);
        Iterator it = super.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44455Kwx) it.next()).Bmg(objBMc);
        }
        return true;
    }
}
