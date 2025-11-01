package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.PvN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52899PvN {
    public static void A00(Map map, Function1 function1, InterfaceC09800Mt interfaceC09800Mt) {
        if (map.containsKey(interfaceC09800Mt)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("A `initializer` with the same `clazz` has already been added: ", AbstractC069208n.A00(((C08O) interfaceC09800Mt).A00), '.'));
        }
        C52422Pn3 c52422Pn3 = new C52422Pn3();
        c52422Pn3.A01 = interfaceC09800Mt;
        c52422Pn3.A00 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(interfaceC09800Mt, c52422Pn3);
    }
}
