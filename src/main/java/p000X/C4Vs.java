package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.4Vs, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4Vs implements InterfaceC93244Yk {
    public int A00;
    public List A01;

    @Override // p000X.InterfaceC93244Yk
    public boolean BZF(long j) {
        int i = this.A00;
        Iterator it = this.A01.iterator();
        if (i == 2) {
            while (it.hasNext()) {
                if (((InterfaceC93244Yk) it.next()).BZF(j)) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (!((InterfaceC93244Yk) it.next()).BZF(j)) {
                return false;
            }
        }
        return true;
    }
}
