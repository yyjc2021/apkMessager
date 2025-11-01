package p000X;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: X.KBd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42531KBd implements InterfaceC44272Ktt {
    public WeakReference A00;

    @Override // p000X.InterfaceC44272Ktt
    public void C44() {
        View viewA0h = AbstractC36435HSq.A0h(this.A00);
        if (viewA0h != null) {
            viewA0h.setFocusableInTouchMode(true);
            viewA0h.setFocusable(true);
            viewA0h.requestFocus();
            AbstractC1072652a.A02(viewA0h);
        }
    }
}
