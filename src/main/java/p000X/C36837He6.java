package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.He6 */
/* loaded from: classes8.dex */
public final class C36837He6 implements InterfaceC11400Ue {
    public final Set A00 = AbstractC165607oQ.A1B();

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0I(view, c0a1);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC11400Ue) it.next()).BpV(view, c0a1);
        }
        return c0a1;
    }
}
