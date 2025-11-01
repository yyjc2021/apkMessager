package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Byd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25563Byd extends AbstractC64162vT {

    @Comparable(type = 13)
    public Integer A00;

    @Comparable(type = 13)
    public AtomicReference A01;

    @Comparable(type = 13)
    public AtomicReference A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (c52122Sr.A00 == 0) {
            this.A00 = Integer.valueOf(this.A00.intValue() + 1);
        }
    }
}
