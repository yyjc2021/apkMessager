package p000X;

import android.view.View;

/* renamed from: X.0WK */
/* loaded from: classes.dex */
public abstract class C0WK {
    public final C07590Bm A00;

    public final boolean A01() {
        C07590Bm c07590Bm = this.A00;
        View view = c07590Bm.A00().mView;
        Integer numA01 = view != null ? AbstractC07630Bq.A00.A01(view) : null;
        Integer num = c07590Bm.A00;
        if (numA01 == num) {
            return true;
        }
        Integer num2 = C0RG.A01;
        return (numA01 == num2 || num == num2) ? false : true;
    }

    public C0WK(C07590Bm c07590Bm) {
        this.A00 = c07590Bm;
    }
}
