package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HaD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36602HaD implements InterfaceC44565Kyl, InterfaceC11400Ue {
    public final List A00 = AnonymousClass001.A0t();

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0I(view, c0a1);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC11400Ue) it.next()).BpV(view, c0a1);
        }
        return c0a1;
    }

    @Override // p000X.InterfaceC44565Kyl
    public void C2r(C0VV c0vv) {
        C24750yX.A0G(c0vv, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44565Kyl) it.next()).C2r(c0vv);
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CLg(C0VV c0vv) {
        C24750yX.A0G(c0vv, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44565Kyl) it.next()).CLg(c0vv);
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CMu(C0A1 c0a1, List list) {
        C24750yX.A0G(c0a1, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44565Kyl) it.next()).CMu(c0a1, list);
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CVm(C0VM c0vm, C0VV c0vv) {
        C24750yX.A0I(c0vv, c0vm);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44565Kyl) it.next()).CVm(c0vm, c0vv);
        }
    }
}
