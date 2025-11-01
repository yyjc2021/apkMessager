package p000X;

import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.964, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass964 extends AbstractC64162vT {

    @Comparable(type = 13)
    public Uri A00;

    @Comparable(type = 13)
    public TriState A01;

    @Comparable(type = 13)
    public C95Y A02;

    @Comparable(type = 13)
    public C142326lE A03;

    @Comparable(type = 3)
    public boolean A04;

    @Comparable(type = 3)
    public boolean A05;

    @Comparable(type = 3)
    public boolean A06;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object obj2;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i != 0) {
            if (i != 1) {
                switch (i) {
                    case Integer.MIN_VALUE:
                        this.A04 = AbstractC165617oR.A1b(objArr, 0);
                        break;
                    case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                        this.A00 = (Uri) objArr[0];
                        break;
                    case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                        obj2 = objArr[0];
                        break;
                    case -2147483645:
                        obj = objArr[0];
                        break;
                    case -2147483644:
                        this.A06 = AbstractC165617oR.A1b(objArr, 0);
                        break;
                }
                return;
            }
            obj2 = (Boolean) objArr[0];
            this.A05 = AnonymousClass001.A1U(obj2);
            return;
        }
        obj = (TriState) objArr[0];
        this.A01 = (TriState) obj;
    }
}
