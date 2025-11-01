package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.Iterator;

/* renamed from: X.6UU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UU implements InterfaceC21991Ado {
    public final InterfaceC1519378y A00;

    public C6UU(InterfaceC1519378y interfaceC1519378y) {
        this.A00 = interfaceC1519378y;
    }

    @Override // p000X.InterfaceC21991Ado
    public InterfaceC22329Ajq Aue(Message message) {
        Object next;
        Iterator<E> it = this.A00.BBL().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC163767kz) next).B38() == message) {
                break;
            }
        }
        return (InterfaceC22329Ajq) next;
    }
}
