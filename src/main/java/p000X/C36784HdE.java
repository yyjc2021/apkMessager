package p000X;

import android.graphics.Rect;

/* renamed from: X.HdE */
/* loaded from: classes8.dex */
public class C36784HdE implements InterfaceC75923eB {
    public C36773Hd3 A00;
    public C2IB A01;
    public boolean A02;
    public final AbstractC65272xU A03;
    public final C42131sw A04;

    public C36784HdE(AbstractC65272xU abstractC65272xU) {
        this.A03 = abstractC65272xU;
        this.A04 = new C42131sw(null, abstractC65272xU, AbstractC40851qU.A01);
    }

    @Override // p000X.InterfaceC75923eB
    public void Bmq() {
        C42131sw c42131sw = this instanceof C36785HdF ? ((C36785HdF) this).A00 : this.A04;
        AbstractC65272xU abstractC65272xU = this.A03;
        C24750yX.A0G(abstractC65272xU, 1);
        C20Z c20z = c42131sw.A01;
        if (c20z != null) {
            Rect rect = new Rect();
            abstractC65272xU.getLocalVisibleRect(rect);
            c20z.A04(rect);
        }
    }
}
