package p000X;

import androidx.core.app.NotificationCompat$MessagingStyle;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.63P */
/* loaded from: classes4.dex */
public final class C63P {
    public final C63O A00(NotificationCompat$MessagingStyle notificationCompat$MessagingStyle, String str) {
        Object next;
        List list = notificationCompat$MessagingStyle.A03;
        C24750yX.A0C(list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C63O c63o = (C63O) next;
            AbstractC93754aD.A1J(c63o);
            if (C24750yX.areEqual(c63o.A01.getString("msgId"), str)) {
                break;
            }
        }
        return (C63O) next;
    }
}
