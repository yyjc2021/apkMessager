package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.LinkedList;

/* renamed from: X.28N */
/* loaded from: classes2.dex */
public final class C28N {
    public final C0M4 A00 = new C271818c(131160);
    public final LinkedList A01 = new LinkedList();

    public void A00(Object obj, Object obj2) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585367482L)) {
            LinkedList linkedList = this.A01;
            synchronized (linkedList) {
                while (linkedList.size() >= 250) {
                    linkedList.removeFirst();
                }
                ((InterfaceC17960lN) this.A00.get()).now();
                if (obj != null) {
                    obj.toString();
                }
                if (obj2 != null) {
                    obj2.toString();
                }
                linkedList.add(new C3F9());
            }
        }
    }
}
