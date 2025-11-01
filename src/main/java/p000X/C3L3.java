package p000X;

import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3L3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3L3 {
    public static final AtomicInteger A03 = new AtomicInteger();
    public final int A00;
    public final EnumC60882pR A01;
    public final Set A02;

    public C3L3(EnumC60882pR enumC60882pR, Set set) {
        C18P.A1I(set, enumC60882pR);
        int andIncrement = A03.getAndIncrement();
        this.A02 = set;
        this.A01 = enumC60882pR;
        this.A00 = andIncrement;
    }
}
