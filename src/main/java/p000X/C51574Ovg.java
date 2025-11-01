package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: X.Ovg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51574Ovg extends AbstractC50929OhB {
    public AbstractC50930OhC A00;
    public AbstractC50930OhC A01;
    public final Paint A02;
    public final Path A03;
    public final C5NA A04;
    public final float[] A05;
    public final RectF A06;

    public C51574Ovg(C5MC c5mc, C5NA c5na) {
        super(c5mc, c5na);
        this.A06 = AbstractC36435HSq.A0a();
        C127655zs c127655zs = new C127655zs();
        this.A02 = c127655zs;
        this.A05 = new float[8];
        this.A03 = AbstractC36435HSq.A0W();
        this.A04 = c5na;
        c127655zs.setAlpha(0);
        c127655zs.setStyle(Paint.Style.FILL);
        c127655zs.setColor(c5na.A04);
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        super.A7t(c50936OhI, obj);
        if (obj == InterfaceC127285z9.A01) {
            if (c50936OhI == null) {
                this.A01 = null;
                return;
            } else {
                this.A01 = new AnonymousClass600(c50936OhI, null);
                return;
            }
        }
        if (obj == InterfaceC127285z9.A0a) {
            if (c50936OhI != null) {
                this.A00 = new AnonymousClass600(c50936OhI, null);
            } else {
                this.A00 = null;
                this.A02.setColor(this.A04.A04);
            }
        }
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        super.AcQ(matrix, rectF, z);
        RectF rectF2 = this.A06;
        C5NA c5na = this.A04;
        rectF2.set(0.0f, 0.0f, c5na.A06, c5na.A05);
        this.A08.mapRect(rectF2);
        rectF.set(rectF2);
    }
}
