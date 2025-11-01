package p000X;

import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TKA {
    public static final C57155Sh8 A00;

    static {
        C59534Trq c59534Trq = new C59534Trq();
        C59529Trl.A00.AHV(c59534Trq);
        HashMap mapA12 = AbstractC50863Ofy.A12(c59534Trq.A01);
        HashMap mapA122 = AbstractC50863Ofy.A12(c59534Trq.A02);
        InterfaceC60205UDk interfaceC60205UDk = c59534Trq.A00;
        C57155Sh8 c57155Sh8 = new C57155Sh8();
        c57155Sh8.A01 = mapA12;
        c57155Sh8.A02 = mapA122;
        c57155Sh8.A00 = interfaceC60205UDk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c57155Sh8;
    }

    public TKA() {
        throw C0RU.createAndThrow();
    }
}
