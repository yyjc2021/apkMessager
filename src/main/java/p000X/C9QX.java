package p000X;

import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9QX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QX extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public InterfaceC22304AjR A01;

    @Comparable(type = 6)
    public ImmutableList A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        switch (c52122Sr.A00) {
            case Integer.MIN_VALUE:
                this.A03 = AbstractC165617oR.A1b(objArr, 0);
                break;
            case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                this.A00 = AnonymousClass001.A01(objArr[0]);
                break;
            case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                this.A02 = (ImmutableList) objArr[0];
                break;
            case -2147483645:
                this.A01 = (InterfaceC22304AjR) objArr[0];
                break;
        }
    }
}
