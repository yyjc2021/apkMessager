package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.0kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C17480kU extends AbstractC09230Jo {
    public final Function2 A00;

    @Override // p000X.AbstractC09230Jo
    public Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) {
        Object objInvoke = this.A00.invoke(c4ky, interfaceC09350Kg);
        return objInvoke != C0AY.A02 ? C0Es.A00 : objInvoke;
    }

    @Override // p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return new C17480kU(num, interfaceC09530Lf, this.A00, i);
    }

    public C17480kU(Integer num, InterfaceC09530Lf interfaceC09530Lf, Function2 function2, int i) {
        super(num, interfaceC09530Lf, i);
        this.A00 = function2;
    }

    @Override // p000X.AbstractC09230Jo
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("block[");
        sbA0k.append(this.A00);
        sbA0k.append("] -> ");
        return AnonymousClass001.A0e(super.toString(), sbA0k);
    }
}
