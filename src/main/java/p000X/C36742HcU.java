package p000X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.HcU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36742HcU implements InterfaceC44428KwW {
    public final CopyOnWriteArrayList A00 = new CopyOnWriteArrayList();

    @Override // p000X.InterfaceC44428KwW
    public void C8s(C111815Ly c111815Ly, Integer num) {
        C24750yX.A0I(c111815Ly, num);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44428KwW) it.next()).C8s(c111815Ly, num);
        }
    }

    @Override // p000X.InterfaceC44428KwW
    public void C90(C111815Ly c111815Ly, Integer num) {
        C24750yX.A0I(c111815Ly, num);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44428KwW) it.next()).C90(c111815Ly, num);
        }
    }
}
