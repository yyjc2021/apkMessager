package p000X;

import android.view.View;

/* renamed from: X.NeF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48968NeF implements InterfaceC44504Kxm {
    public final /* synthetic */ View A00;
    public final /* synthetic */ LJS A01;

    public C48968NeF(View view, LJS ljs) {
        this.A01 = ljs;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC44504Kxm
    public void CV8() {
        AbstractC48478N6v.A00(this.A01, 0.0f);
    }

    @Override // p000X.InterfaceC44504Kxm
    public void CV9(int i) {
        int height = this.A00.getHeight();
        if (height > 0) {
            AbstractC48478N6v.A00(this.A01, (i * 1.0f) / height);
        }
    }

    @Override // p000X.InterfaceC44504Kxm
    public void CVA(int i) {
        int height = this.A00.getHeight();
        if (height > 0) {
            AbstractC48478N6v.A00(this.A01, (i * 1.0f) / height);
        }
    }
}
