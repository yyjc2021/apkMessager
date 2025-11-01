package p000X;

import android.content.Context;

/* renamed from: X.Ha1 */
/* loaded from: classes8.dex */
public class C36590Ha1 extends AbstractC36581HZq {
    public final C36633Hai A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36590Ha1(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A00 = new C36633Hai(null, this, AbstractC40851qU.A01);
    }

    @Override // p000X.AbstractC36581HZq, p000X.L6O
    public void D40(C2IB c2ib) {
        Object obj = c2ib != null ? c2ib.A03 : null;
        boolean zA0A = HYL.A0A(obj instanceof C118825ig ? (C118825ig) obj : null);
        if (((AbstractC36581HZq) this).A00 != c2ib) {
            super.D40(c2ib);
        } else if (zA0A) {
            this.A00.A03 = true;
            requestLayout();
        }
    }
}
