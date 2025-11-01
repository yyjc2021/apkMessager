package p000X;

import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;
import java.util.List;

/* loaded from: classes9.dex */
public final class O4X implements C4LW {
    public final /* synthetic */ C144346og A00;

    public O4X(C144346og c144346og) {
        this.A00 = c144346og;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int i;
        Number number;
        int iA01 = AnonymousClass001.A01(obj);
        C144346og c144346og = this.A00;
        c144346og.A00 = iA01;
        Integer[] numArr = new Integer[2];
        if (iA01 == 0) {
            numArr[0] = 2132022105;
            i = 2132022104;
        } else {
            numArr[0] = 2132021679;
            i = 2132021678;
        }
        numArr[1] = Integer.valueOf(i);
        List listA1H = AbstractC16250gj.A1H(numArr);
        E8I e8iA00 = C144346og.A00(c144346og);
        if (e8iA00 != null) {
            OverScrollActionBehavior overScrollActionBehavior = (OverScrollActionBehavior) e8iA00;
            overScrollActionBehavior.A0K = listA1H;
            if (overScrollActionBehavior.A0H == null || (number = (Number) listA1H.get(0)) == null) {
                return;
            }
            OverScrollActionBehavior.A04(overScrollActionBehavior, number.intValue());
        }
    }
}
