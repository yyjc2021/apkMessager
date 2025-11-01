package p000X;

import android.view.View;

/* renamed from: X.KFd */
/* loaded from: classes8.dex */
public final class C42634KFd implements InterfaceC44328Kuo {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ JUP A02;

    public C42634KFd(View view, JUP jup, int i) {
        this.A01 = view;
        this.A02 = jup;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC44328Kuo
    public final void Bp5() {
        this.A01.postDelayed(this.A02.A07, this.A00);
    }
}
