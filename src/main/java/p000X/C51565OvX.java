package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* renamed from: X.OvX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51565OvX extends R1C {
    public AbstractC50930OhC A00;
    public AbstractC50929OhB A01;
    public String A02;
    public boolean A03;
    public AbstractC50930OhC A04;

    @Override // p000X.R1C, p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        super.A7t(c50936OhI, obj);
        if (obj == InterfaceC127285z9.A0d) {
            this.A00.A0C(c50936OhI);
            return;
        }
        if (obj == InterfaceC127285z9.A01) {
            AbstractC50930OhC abstractC50930OhC = this.A04;
            if (abstractC50930OhC != null) {
                this.A01.A0K.remove(abstractC50930OhC);
            }
            if (c50936OhI == null) {
                this.A04 = null;
                return;
            }
            AnonymousClass600 anonymousClass600 = new AnonymousClass600(c50936OhI, null);
            this.A04 = anonymousClass600;
            anonymousClass600.A0B(this);
            this.A01.A0A(this.A00);
        }
    }

    @Override // p000X.R1C, p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        if (this.A03) {
            return;
        }
        Paint paint = super.A04;
        C60B c60b = (C60B) this.A00;
        paint.setColor(C60B.A00(c60b, c60b.A06.Ahg(), c60b.A04()));
        AbstractC50864Ofz.A1L(paint, this.A04);
        super.APP(canvas, matrix, i);
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A02;
    }
}
