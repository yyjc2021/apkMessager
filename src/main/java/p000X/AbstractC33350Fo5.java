package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: X.Fo5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33350Fo5 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FLY A00(String str) {
        List listA0t;
        String[] strArrA1b;
        Object next;
        FLY fly;
        if (str != null) {
            List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
                if (strArrA1b.length >= 2) {
                }
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA04, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
                if (strArrA1b.length >= 2) {
                    String str2 = strArrA1b[1];
                    Iterator itA12 = AnonymousClass001.A12(C05A.A0D(C18N.A17("event", FLY.A02), C18N.A17("fundraiser", FLY.A03), C18N.A17("game", FLY.A04), C18N.A17("video", FLY.A0C), C18N.A17("bloks", FLY.A0A), C18N.A17("shorts", FLY.A09), C18N.A17("page", FLY.A08), C18N.A17("offer", FLY.A07), C18N.A17("music", FLY.A06), C18N.A17("group", FLY.A05)));
                    do {
                        next = null;
                        if (!itA12.hasNext()) {
                            break;
                        }
                        next = itA12.next();
                    } while (!AbstractC18130li.A0V(str2, (CharSequence) ((Map.Entry) next).getKey(), false));
                    Map.Entry entry = (Map.Entry) next;
                    if (entry != null && (fly = (FLY) entry.getValue()) != null) {
                        return fly;
                    }
                }
            }
        }
        return FLY.A0B;
    }
}
