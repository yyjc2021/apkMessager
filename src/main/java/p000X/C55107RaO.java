package p000X;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.RaO */
/* loaded from: classes10.dex */
public final class C55107RaO implements InterfaceC55775RpB {
    public final Function1 A00;
    public final PdQ A01 = new PdQ();

    public C55107RaO(Function1 function1) {
        this.A00 = function1;
    }

    @Override // p000X.InterfaceC55775RpB
    public C47R AWV(InterfaceC09800Mt interfaceC09800Mt) {
        Object obj = this.A01.get(AbstractC069308o.A00(interfaceC09800Mt));
        C24750yX.A0C(obj);
        C53421QGm c53421QGm = (C53421QGm) obj;
        Object objInvoke = c53421QGm.reference.get();
        if (objInvoke == null) {
            C51175Ola c51175Ola = new C51175Ola(this, interfaceC09800Mt, 7);
            synchronized (c53421QGm) {
                objInvoke = c53421QGm.reference.get();
                if (objInvoke == null) {
                    objInvoke = c51175Ola.invoke();
                    c53421QGm.reference = new SoftReference(objInvoke);
                }
            }
        }
        return ((C52416Pmx) objInvoke).A00;
    }
}
