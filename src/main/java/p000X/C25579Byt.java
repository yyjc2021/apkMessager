package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.Date;

/* renamed from: X.Byt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25579Byt extends AbstractC64162vT {

    @Comparable(type = 3)
    public long A00;

    @Comparable(type = 13)
    public C57162hE A01;

    @Comparable(type = 13)
    public Date A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A00 = AnonymousClass001.A07(objArr[0]);
        } else if (i == 1) {
            this.A03 = true;
        }
    }
}
