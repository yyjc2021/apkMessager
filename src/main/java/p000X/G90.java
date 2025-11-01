package p000X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class G90 {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public final Object A00(Class cls, Function0 function0) {
        C03b c03bA01;
        ConcurrentHashMap concurrentHashMap = this.A00;
        Object objPutIfAbsent = concurrentHashMap.get(cls);
        if (objPutIfAbsent == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, (c03bA01 = AnonymousClass016.A01(new C43748KkW(function0, 35))))) == null) {
            objPutIfAbsent = c03bA01;
        }
        return ((C0K4) objPutIfAbsent).getValue();
    }
}
