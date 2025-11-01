package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.94t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1923394t {
    public final View A00;
    public final int A01;
    public final int A02;
    public final Resources A03;
    public final InterfaceC21881Ac0 A04;

    public C1923394t(Resources resources, View view, InterfaceC21881Ac0 interfaceC21881Ac0) {
        C24750yX.A0G(resources, 1);
        this.A03 = resources;
        this.A00 = view;
        this.A04 = interfaceC21881Ac0;
        this.A01 = resources.getDimensionPixelSize(2132344944);
        this.A02 = resources.getDimensionPixelSize(2132344944);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(C208169uS c208169uS) {
        float fA00;
        float fA002;
        float f;
        float f2;
        InterfaceC21881Ac0 interfaceC21881Ac0;
        float f3 = (float) (c208169uS.A07 ? c208169uS.A04 : c208169uS.A05).A09.A00;
        if (!c208169uS.A08) {
            if (c208169uS.A09) {
                fA00 = C7BV.A00(C0RG.A01);
                float fA003 = C7BV.A00(C0RG.A0N);
                fA002 = C7BV.A00(C0RG.A0C);
                f = f3 - fA00;
                f2 = fA003 - fA00;
            }
            int i = (int) (this.A02 * f3);
            int i2 = (int) (f3 * this.A01);
            View view = this.A00;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            interfaceC21881Ac0 = this.A04;
            if (interfaceC21881Ac0 != null) {
                C41681s6 c41681s6 = ((C94s) interfaceC21881Ac0).A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(new C52122Sr(AnonymousClass001.A1a(Integer.valueOf(i), i2), 0), "updateState:HotLikeStickerDraweeWrapperComponent.onUpdateDraweeDimensions");
                }
            }
            float fA01 = !c208169uS.A07 ? AbstractC165647oU.A01(c208169uS.A00, (float) c208169uS.A04.A09.A00) : ((float) c208169uS.A03.A09.A00) * 100.0f;
            view.setPivotX(i * 0.5f);
            view.setPivotY(i2 * 0.5f);
            view.setRotation(fA01);
            view.requestLayout();
        }
        float fA004 = C7BV.A00(C0RG.A00);
        fA002 = C7BV.A00(C0RG.A0N);
        fA00 = C7BV.A00(C0RG.A0C);
        f = f3 - fA004;
        f2 = fA002 - fA004;
        f3 = ((f / f2) * (fA002 - fA00)) + fA00;
        int i3 = (int) (this.A02 * f3);
        int i22 = (int) (f3 * this.A01);
        View view2 = this.A00;
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        layoutParams2.width = i3;
        layoutParams2.height = i22;
        interfaceC21881Ac0 = this.A04;
        if (interfaceC21881Ac0 != null) {
        }
        if (!c208169uS.A07) {
        }
        view2.setPivotX(i3 * 0.5f);
        view2.setPivotY(i22 * 0.5f);
        view2.setRotation(fA01);
        view2.requestLayout();
    }
}
