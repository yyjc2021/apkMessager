package p000X;

import android.os.Build;
import android.view.WindowInsets;

/* renamed from: X.KIl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42713KIl implements InterfaceC44365KvT {
    public final /* synthetic */ AbstractC41920Jrl A00;

    public C42713KIl(AbstractC41920Jrl abstractC41920Jrl) {
        this.A00 = abstractC41920Jrl;
    }

    @Override // p000X.InterfaceC44365KvT
    public void CeA() {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC41920Jrl abstractC41920Jrl = this.A00;
            WindowInsets rootWindowInsets = abstractC41920Jrl.A0C.getRootWindowInsets();
            if (rootWindowInsets != null) {
                abstractC41920Jrl.A02 = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                AbstractC41920Jrl.A03(abstractC41920Jrl);
            }
        }
    }
}
