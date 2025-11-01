package p000X;

import android.content.Context;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KHB implements InterfaceC44468KxA {
    public View.OnClickListener A00;
    public boolean A01;
    public boolean A02;
    public final Context A03;
    public final C188658uq A04;
    public final boolean A05;

    @NeverInline
    public KHB(Context context, C188658uq c188658uq, boolean z) {
        this.A03 = context;
        this.A05 = z;
        this.A04 = c188658uq;
    }

    @Override // p000X.InterfaceC44468KxA
    public AbstractC39108Igg ALe() {
        Context context = this.A03;
        C188658uq c188658uq = this.A04;
        C39101IgZ c39101IgZ = new C39101IgZ(context);
        c39101IgZ.A00 = context;
        c39101IgZ.A02 = c188658uq;
        c39101IgZ.A03 = AnonymousClass016.A00(C0RG.A0C, new C22462Am2(c39101IgZ, 38));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39101IgZ.A05 = this.A02;
        c39101IgZ.A04 = this.A01;
        c39101IgZ.A01 = this.A00;
        return c39101IgZ;
    }

    @Override // p000X.InterfaceC44468KxA
    public Class B6S() {
        return C39101IgZ.class;
    }
}
