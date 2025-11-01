package p000X;

import android.view.View;

/* renamed from: X.K5w, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42394K5w implements InterfaceC44231KtD {
    public int A00;
    public InterfaceC44231KtD A01;

    @Override // p000X.InterfaceC44231KtD
    public int B6c(View view, int i) {
        C24750yX.A0G(view, 0);
        return Math.min(i - this.A00, this.A01.B6c(view, i));
    }
}
