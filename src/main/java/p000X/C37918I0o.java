package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.I0o, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37918I0o extends AbstractC37931I1b {
    public int A00;
    public InterfaceC44609KzT A01;
    public AnonymousClass273 A02;
    public ArrayList A03;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        InterfaceC44609KzT interfaceC44609KzT = this.A01;
        if (interfaceC44609KzT == null) {
            return null;
        }
        int iA01 = this.A05.A01(this.A00) + interfaceC44609KzT.AbJ(c40334JAd);
        AnonymousClass273 anonymousClass273 = this.A02;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        interfaceC44609KzT.Bi7(anonymousClass277, this.A00);
        anonymousClass273.A2O(interfaceC44609KzT.ACd(c40334JAd));
        Iterator it = this.A03.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            InterfaceC44609KzT interfaceC44609KzT2 = (InterfaceC44609KzT) next;
            interfaceC44609KzT2.Bi8(anonymousClass277, interfaceC44609KzT2.AbJ(c40334JAd) == -1 ? 0 : iA01 - interfaceC44609KzT2.AbJ(c40334JAd));
            anonymousClass273.A2O(interfaceC44609KzT2.ACd(c40334JAd));
        }
        return anonymousClass273;
    }
}
