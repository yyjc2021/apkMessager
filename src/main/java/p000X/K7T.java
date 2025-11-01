package p000X;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class K7T implements InterfaceC44428KwW {
    public Collection A00;

    @Override // p000X.InterfaceC44428KwW
    public void C8s(C111815Ly c111815Ly, Integer num) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44428KwW) it.next()).C8s(c111815Ly, num);
        }
    }

    @Override // p000X.InterfaceC44428KwW
    public void C90(C111815Ly c111815Ly, Integer num) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44428KwW) it.next()).C90(c111815Ly, num);
        }
    }
}
