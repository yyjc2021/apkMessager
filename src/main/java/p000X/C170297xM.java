package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.7xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170297xM implements InterfaceC22048Aek {
    public final List A00;

    public C170297xM(InterfaceC22237AiH... interfaceC22237AiHArr) {
        this.A00 = AbstractC061004r.A0C(interfaceC22237AiHArr);
    }

    @Override // p000X.InterfaceC22048Aek
    public InterfaceC22237AiH B2t(InterfaceC21908AcS interfaceC21908AcS) {
        Object next;
        Iterator it = this.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC22237AiH) next).BVO(interfaceC21908AcS)) {
                break;
            }
        }
        return (InterfaceC22237AiH) next;
    }
}
