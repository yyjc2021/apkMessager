package p000X;

import android.os.Handler;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bz0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25586Bz0 extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public Handler A01;

    @Comparable(type = 13)
    public C57162hE A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 3)
    public boolean A04;

    @Comparable(type = 3)
    public boolean A05;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A00 = AnonymousClass001.A01(objArr[0]);
        } else if (i == 1) {
            this.A03 = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == 2) {
            this.A04 = AbstractC165617oR.A1b(objArr, 0);
        }
    }
}
