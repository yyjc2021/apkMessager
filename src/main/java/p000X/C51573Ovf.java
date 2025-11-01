package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: X.Ovf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51573Ovf extends AbstractC50929OhB {
    public AbstractC50930OhC A00;
    public AbstractC50930OhC A01;
    public final Paint A02;
    public final Rect A03;
    public final Rect A04;
    public final C7Z2 A05;

    public C51573Ovf(C5MC c5mc, C5NA c5na) {
        super(c5mc, c5na);
        this.A02 = new C127655zs(3);
        this.A04 = AbstractC36435HSq.A0Y();
        this.A03 = AbstractC36435HSq.A0Y();
        String str = c5na.A0K;
        C111875Me c111875Me = c5mc.A0D;
        this.A05 = c111875Me == null ? null : (C7Z2) c111875Me.A01().get(str);
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        super.A7t(c50936OhI, obj);
        if (obj != InterfaceC127285z9.A01) {
            if (obj == InterfaceC127285z9.A00) {
                this.A01 = c50936OhI != null ? new AnonymousClass600(c50936OhI, null) : null;
            }
        } else if (c50936OhI == null) {
            this.A00 = null;
        } else {
            this.A00 = new AnonymousClass600(c50936OhI, null);
        }
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        super.AcQ(matrix, rectF, z);
        if (this.A05 != null) {
            float fA00 = AbstractC111935Mk.A00();
            rectF.set(0.0f, 0.0f, r1.A01 * fA00, r1.A00 * fA00);
            this.A08.mapRect(rectF);
        }
    }
}
