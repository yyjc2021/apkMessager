package p000X;

import android.view.View;
import redex.C$StoreFenceHelper;

/* renamed from: X.K5v */
/* loaded from: classes8.dex */
public final class C42393K5v implements InterfaceC44231KtD {
    public int A00;
    public Boolean A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44231KtD
    public int B6c(View view, int i) {
        K61 k61;
        C24750yX.A0G(view, 0);
        Boolean boolValueOf = this.A01;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(C18O.A1U(view.getMeasuredHeight(), i - this.A00));
            this.A01 = boolValueOf;
        }
        C24750yX.A0F(boolValueOf);
        if (boolValueOf.booleanValue()) {
            C42396K5y c42396K5y = new C42396K5y();
            c42396K5y.A00 = 0.5625f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            k61 = c42396K5y;
        } else {
            k61 = K61.A00;
        }
        return k61.B6c(view, i);
    }
}
