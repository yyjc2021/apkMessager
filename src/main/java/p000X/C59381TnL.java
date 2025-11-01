package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.TnL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59381TnL implements InterfaceC60116U8t {
    public List A00;

    @Override // p000X.InterfaceC60116U8t
    public final void DNZ(C57132Sfq c57132Sfq) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC60116U8t) it.next()).DNZ(c57132Sfq);
        }
    }
}
