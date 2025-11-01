package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.7wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169967wp implements InterfaceC22049Ael {
    public final List A00;

    public C169967wp(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC22049Ael
    public InterfaceC22220Ahx Azj(InterfaceC21908AcS interfaceC21908AcS) {
        Object next;
        Iterator it = this.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC22220Ahx) next).BVO(interfaceC21908AcS)) {
                break;
            }
        }
        return (InterfaceC22220Ahx) next;
    }
}
