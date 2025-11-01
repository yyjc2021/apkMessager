package p000X;

import android.graphics.PointF;
import java.util.Collections;
import java.util.List;

/* renamed from: X.5zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127715zy extends AbstractC50930OhC {
    public C50936OhI A00;
    public C50936OhI A01;
    public final PointF A02;
    public final PointF A03;
    public final AbstractC50930OhC A04;
    public final AbstractC50930OhC A05;

    public C127715zy(AbstractC50930OhC abstractC50930OhC, AbstractC50930OhC abstractC50930OhC2) {
        super(Collections.emptyList());
        this.A02 = new PointF();
        this.A03 = new PointF();
        this.A04 = abstractC50930OhC;
        this.A05 = abstractC50930OhC2;
        A0A(super.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PointF A00(float f) {
        Number number;
        Number number2 = null;
        if (this.A00 != null) {
            AbstractC50930OhC abstractC50930OhC = this.A04;
            C112065Mx c112065MxAhg = abstractC50930OhC.A06.Ahg();
            if (c112065MxAhg != null) {
                float fA04 = abstractC50930OhC.A04();
                Float f2 = c112065MxAhg.A06;
                C50936OhI c50936OhI = this.A00;
                float f3 = c112065MxAhg.A0A;
                number = (Number) c50936OhI.A01(c112065MxAhg.A0E, c112065MxAhg.A07, f3, f2 == null ? f3 : f2.floatValue(), f, f, fA04);
            } else {
                number = null;
            }
        }
        if (this.A01 != null) {
            AbstractC50930OhC abstractC50930OhC2 = this.A05;
            C112065Mx c112065MxAhg2 = abstractC50930OhC2.A06.Ahg();
            if (c112065MxAhg2 != null) {
                float fA042 = abstractC50930OhC2.A04();
                Float f4 = c112065MxAhg2.A06;
                C50936OhI c50936OhI2 = this.A01;
                float f5 = c112065MxAhg2.A0A;
                number2 = (Number) c50936OhI2.A01(c112065MxAhg2.A0E, c112065MxAhg2.A07, f5, f4 == null ? f5 : f4.floatValue(), f, f, fA042);
            }
        }
        PointF pointF = this.A03;
        pointF.set(number == null ? this.A02.x : number.floatValue(), 0.0f);
        pointF.set(pointF.x, number2 == null ? this.A02.y : number2.floatValue());
        return pointF;
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A06() {
        return A00(0.0f);
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        return A00(f);
    }

    @Override // p000X.AbstractC50930OhC
    public void A0A(float f) {
        AbstractC50930OhC abstractC50930OhC = this.A04;
        abstractC50930OhC.A0A(f);
        AbstractC50930OhC abstractC50930OhC2 = this.A05;
        abstractC50930OhC2.A0A(f);
        this.A02.set(((Number) abstractC50930OhC.A06()).floatValue(), ((Number) abstractC50930OhC2.A06()).floatValue());
        int i = 0;
        while (true) {
            List list = this.A07;
            if (i >= list.size()) {
                return;
            }
            ((InterfaceC55614Rlb) list.get(i)).CdE();
            i++;
        }
    }
}
