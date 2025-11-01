package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.TnO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59384TnO implements InterfaceC60118U8v {
    public List A00;

    @Override // p000X.InterfaceC60118U8v
    public final void DNa(C58387TCn c58387TCn) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC60118U8v) it.next()).DNa(c58387TCn);
        }
    }
}
