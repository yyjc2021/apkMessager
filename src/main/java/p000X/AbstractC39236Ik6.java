package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ik6 */
/* loaded from: classes8.dex */
public abstract class AbstractC39236Ik6 extends HTS {
    public C6T7 A00;
    public InterfaceC162357ib A01;

    public AbstractC39236Ik6(Context context) {
        super(context);
        KBX kbx = new KBX(this, 2);
        this.A01 = kbx;
        this.A00 = new C6T7(kbx, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1887456416);
        super.onAttachedToWindow();
        this.A00.A00();
        C0DX.A0C(-35512578, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1367067242);
        super.onDetachedFromWindow();
        this.A00.A01();
        C0DX.A0C(1651526926, iA06);
    }
}
