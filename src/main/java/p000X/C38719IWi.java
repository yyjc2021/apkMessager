package p000X;

import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import java.util.Timer;

/* renamed from: X.IWi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38719IWi extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public Timer A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        switch (c52122Sr.A00) {
            case Integer.MIN_VALUE:
                this.A02 = AbstractC165617oR.A1b(objArr, 0);
                break;
            case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                this.A00 = AbstractC36437HSs.A0N(objArr, 0);
                break;
            case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                this.A01 = (Timer) objArr[0];
                break;
        }
    }
}
