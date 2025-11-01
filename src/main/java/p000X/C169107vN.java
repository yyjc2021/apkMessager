package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169107vN extends AbstractC64162vT {

    @Comparable(type = 13)
    public Integer A00;

    @Comparable(type = 13)
    public AtomicReference A01;

    @Comparable(type = 13)
    public AtomicReference A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (c52122Sr.A00 == 0) {
            Integer num = this.A00;
            this.A00 = Integer.valueOf((num != null ? num.intValue() : 0) + 1);
        }
    }
}
