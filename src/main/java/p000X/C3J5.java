package p000X;

import com.facebook.quicklog.EventBuilder;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3J5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3J5 {
    public final C0M4 A00;

    public C3J5(C0M4 c0m4) {
        this.A00 = c0m4;
    }

    public final void A00(Collection collection) {
        C24750yX.A0G(collection, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        EventBuilder eventBuilderMarkEventBuilder = C18N.A0V(this.A00).markEventBuilder(50336152, "memory_leak");
        Iterator it = collection.iterator();
        C24750yX.A0C(it);
        int i = 0;
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                String strA0Y = AnonymousClass001.A0Y(obj);
                Number number = (Number) mapA0w.get(strA0Y);
                mapA0w.put(strA0Y, Integer.valueOf(number != null ? number.intValue() + 1 : 1));
                i++;
            }
        }
        eventBuilderMarkEventBuilder.annotate("MEMORY_LEAK_COUNT", i);
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Number number2 = (Number) entryA13.getValue();
            if (number2 != null) {
                eventBuilderMarkEventBuilder.annotate(strA0j, number2.intValue());
            }
        }
        eventBuilderMarkEventBuilder.report();
    }
}
