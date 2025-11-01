package p000X;

import android.app.Activity;
import android.view.View;
import android.view.Window;

/* renamed from: X.LTf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45151LTf extends LLV {
    public Activity A00;

    @Override // p000X.AbstractC09160Jf
    public View A01(int i) {
        return this.A00.findViewById(i);
    }

    @Override // p000X.AbstractC09160Jf
    public boolean A02() {
        Window window = this.A00.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p000X.AbstractC11930Wj
    public /* bridge */ /* synthetic */ Object A04() {
        return this.A00;
    }
}
