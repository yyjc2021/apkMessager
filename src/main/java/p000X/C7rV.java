package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7rV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7rV {
    public Map A00;
    public final Function0 A01;

    public C7rV(Function0 function0) {
        this.A01 = function0;
    }

    public final InterfaceC22167Agv A00(C9ZB c9zb) {
        Map linkedHashMap = this.A00;
        if (linkedHashMap == null) {
            Iterable iterable = (Iterable) this.A01.invoke();
            linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(iterable));
            for (Object obj : iterable) {
                linkedHashMap.put(((InterfaceC22167Agv) obj).BLS(), obj);
            }
        }
        if (this.A00 == null) {
            this.A00 = linkedHashMap;
        }
        return (InterfaceC22167Agv) linkedHashMap.get(c9zb);
    }

    public C7rV() {
        this(C21708AXv.A00);
    }
}
