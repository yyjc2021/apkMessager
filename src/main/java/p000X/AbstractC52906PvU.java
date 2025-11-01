package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.PvU */
/* loaded from: classes10.dex */
public abstract class AbstractC52906PvU {
    public static final List A00(Map map, Function1 function1) {
        C24750yX.A0G(map, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C52863Puj c52863Puj = (C52863Puj) entryA13.getValue();
            Boolean boolValueOf = c52863Puj != null ? Boolean.valueOf(c52863Puj.A03) : null;
            C24750yX.A0F(boolValueOf);
            if (!boolValueOf.booleanValue() && !c52863Puj.A02) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        Set setKeySet = linkedHashMapA10.keySet();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : setKeySet) {
            if (AnonymousClass001.A1U(function1.invoke(obj))) {
                arrayListA0t.add(obj);
            }
        }
        return arrayListA0t;
    }
}
