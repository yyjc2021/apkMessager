package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.ANj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21455ANj implements InterfaceC22078AfE {
    public final List A00;

    @NeverInline
    public C21455ANj(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    @Override // p000X.InterfaceC22078AfE
    public boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        AbstractC93764aE.A13(view, c113955Wf, interfaceC1519178w);
        List list = this.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC22078AfE) it.next()).Buz(view, interfaceC1519178w, c113955Wf)) {
                    return true;
                }
            }
        }
        return false;
    }
}
