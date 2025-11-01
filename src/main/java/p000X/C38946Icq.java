package p000X;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.Icq */
/* loaded from: classes8.dex */
public final class C38946Icq extends AbstractC42615KEk {
    public int A00;
    public int A01;
    public JOA A02;
    public WeakReference A03;

    @Override // p000X.InterfaceC44312KuX
    public boolean Bmj(InterfaceC44590KzA interfaceC44590KzA) {
        C118825ig c118825ig = (C118825ig) this.A03.get();
        if (c118825ig == null || AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A01) == null || AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A00) == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(interfaceC44590KzA.ASi(AbstractC42032JuC.A01(c118825ig), this.A02));
        Iterator it = super.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44455Kwx) it.next()).Bmg(boolValueOf);
        }
        return true;
    }
}
