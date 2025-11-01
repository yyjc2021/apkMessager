package p000X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Icp */
/* loaded from: classes8.dex */
public final class C38945Icp extends AbstractC42615KEk {
    public int A00;
    public int A01;
    public JOA A02;
    public WeakReference A03;

    @Override // p000X.InterfaceC44312KuX
    public boolean Bmj(InterfaceC44590KzA interfaceC44590KzA) {
        L02 l02A02;
        C118825ig c118825ig = (C118825ig) this.A03.get();
        if (c118825ig == null || (l02A02 = AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A01)) == null || AbstractC42032JuC.A03(c118825ig).A02(c118825ig, this.A00) == null) {
            return false;
        }
        Object objBMc = interfaceC44590KzA.BMc(AbstractC42032JuC.A01(c118825ig), this.A02);
        if (!(objBMc instanceof List)) {
            AbstractC41934Js0.A02(c118825ig, "Received non List value to for-each on.");
            return false;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : (List) objBMc) {
            if (!(obj instanceof Map)) {
                AbstractC41934Js0.A02(c118825ig, "Received a for-each item that is not a Map.");
                return false;
            }
            Object obj2 = ((Map) obj).get("__key");
            if (!(obj2 instanceof String)) {
                AbstractC41934Js0.A02(c118825ig, "Received a for-each item without '__key'.");
                return false;
            }
            arrayListA0t.add(obj2);
        }
        K2B k2b = new K2B(this, JOA.A00(l02A02.AwH(38)), interfaceC44590KzA, l02A02.B0l(36), l02A02, c118825ig);
        Iterator it = super.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44455Kwx) it.next()).Bmf(k2b, arrayListA0t);
        }
        return true;
    }
}
