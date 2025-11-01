package p000X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55106RaN implements InterfaceC55775RpB {
    public ConcurrentHashMap A00;
    public Function1 A01;

    @Override // p000X.InterfaceC55775RpB
    public C47R AWV(InterfaceC09800Mt interfaceC09800Mt) {
        ConcurrentHashMap concurrentHashMap = this.A00;
        Class clsA00 = AbstractC069308o.A00(interfaceC09800Mt);
        Object obj = concurrentHashMap.get(clsA00);
        Object obj2 = obj;
        if (obj == null) {
            C47R c47r = (C47R) this.A01.invoke(interfaceC09800Mt);
            C52416Pmx c52416Pmx = new C52416Pmx();
            c52416Pmx.A00 = c47r;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(clsA00, c52416Pmx);
            obj2 = c52416Pmx;
            if (objPutIfAbsent != null) {
                obj2 = objPutIfAbsent;
            }
        }
        return ((C52416Pmx) obj2).A00;
    }
}
