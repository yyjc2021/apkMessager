package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169907wj implements InterfaceC22135AgL {
    public final List A00;
    public final List A01;

    public C169907wj(List list, List list2) {
        C24750yX.A0G(list, 1);
        this.A01 = list;
        this.A00 = list2;
    }

    @Override // p000X.InterfaceC22135AgL
    public InterfaceC22233AiB B7Q(InterfaceC21908AcS interfaceC21908AcS) {
        Object next;
        Iterator it = this.A01.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC22233AiB) next).BVO(interfaceC21908AcS)) {
                break;
            }
        }
        return (InterfaceC22233AiB) next;
    }

    @Override // p000X.InterfaceC22135AgL
    public InterfaceC22233AiB BEb(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS, Integer num) {
        Object next;
        C24750yX.A0G(num, 1);
        Iterator it = this.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC22233AiB interfaceC22233AiB = (InterfaceC22233AiB) next;
            if (interfaceC22233AiB.Av2() != num && interfaceC22233AiB.BVO(interfaceC21908AcS)) {
                break;
            }
        }
        return (InterfaceC22233AiB) next;
    }
}
