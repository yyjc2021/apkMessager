package p000X;

import android.widget.PopupWindow;

/* renamed from: X.GuJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35556GuJ implements HO4 {
    public final /* synthetic */ PopupWindow A00;
    public final /* synthetic */ C32677FVq A01;

    public C35556GuJ(PopupWindow popupWindow, C32677FVq c32677FVq) {
        this.A01 = c32677FVq;
        this.A00 = popupWindow;
    }

    @Override // p000X.HO4
    public void CEi(Integer num) {
        C24750yX.A0G(num, 0);
        this.A01.A00.CEi(num);
        this.A00.dismiss();
    }
}
