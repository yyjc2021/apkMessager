package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.8EJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8EJ {
    public long A00;
    public final LinkedList A01 = new LinkedList();

    public synchronized String A00() {
        String string;
        LinkedList linkedList = this.A01;
        if (linkedList.isEmpty()) {
            string = null;
        } else {
            long j = this.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sbA0k.append(AnonymousClass001.A0h(it));
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(j);
            string = sbA0k.toString();
            linkedList.clear();
            this.A00 = 0L;
        }
        return string;
    }

    public synchronized void A01(String str) {
        this.A00 = System.nanoTime();
        LinkedList linkedList = this.A01;
        linkedList.addLast(str);
        if (linkedList.size() > 40) {
            linkedList.removeFirst();
        }
    }
}
