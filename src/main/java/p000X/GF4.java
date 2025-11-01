package p000X;

import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class GF4 {
    public static final List A00(List list) {
        long jLongValue;
        C24750yX.A0G(list, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        long j = 1;
        while (it.hasNext()) {
            MemoryMessageContext memoryMessageContext = (MemoryMessageContext) it.next();
            Long lValueOf = Long.valueOf(memoryMessageContext.A00);
            Number number = (Number) linkedHashMapA10.get(lValueOf);
            if (number != null) {
                jLongValue = number.longValue();
            } else {
                jLongValue = j;
                j++;
            }
            linkedHashMapA10.put(lValueOf, Long.valueOf(jLongValue));
            arrayListA1R.add(new MemoryMessageContext(memoryMessageContext.A02, memoryMessageContext.A01, memoryMessageContext.A03, memoryMessageContext.A04, jLongValue));
        }
        return arrayListA1R;
    }

    public static final Map A01(MemoryMessageContext memoryMessageContext) {
        C24750yX.A0G(memoryMessageContext, 0);
        C03R c03rA17 = C18N.A17("message_text", memoryMessageContext.A02);
        C03R c03rA172 = C18N.A17("sender_id", Long.valueOf(memoryMessageContext.A00));
        Object obj = memoryMessageContext.A04;
        if (obj == null) {
            obj = C17700kr.A00;
        }
        return AbstractC165637oT.A0z("reactions", obj, c03rA17, c03rA172);
    }
}
