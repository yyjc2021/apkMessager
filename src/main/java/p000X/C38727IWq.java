package p000X;

import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.IWq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38727IWq extends AbstractC64162vT {

    @Comparable(type = 13)
    public C104284ub A00;

    @Comparable(type = 13)
    public C118825ig A01;

    @Comparable(type = 13)
    public String A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        switch (c52122Sr.A00) {
            case Integer.MIN_VALUE:
                this.A01 = (C118825ig) objArr[0];
                break;
            case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                this.A00 = (C104284ub) objArr[0];
                break;
            case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                this.A02 = (String) objArr[0];
                break;
        }
    }
}
