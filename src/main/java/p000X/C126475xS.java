package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.5xS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126475xS {
    public long A00;
    public final LinkedList A01 = new LinkedList();

    public final void A00(Message message) {
        LinkedList linkedList = this.A01;
        Iterator itA0z = C18N.A0z(linkedList);
        while (itA0z.hasNext()) {
            Message message2 = (Message) C18N.A0o(itA0z);
            String str = message2.A1f;
            if (str != null && str.equals(message.A1f)) {
                linkedList.remove(message2);
                return;
            }
        }
    }

    public final void A01(Message message) {
        String str;
        LinkedList linkedList = this.A01;
        Iterator it = linkedList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Message messageA0h = AbstractC93734aB.A0h(it);
            if (AbstractC18140lj.A0c(messageA0h.A1f, message.A1f, false) || ((str = messageA0h.A1q) != null && str.equals(message.A1q))) {
                if (i != -1) {
                    linkedList.set(i, message);
                    return;
                }
                return;
            }
            i++;
        }
    }
}
