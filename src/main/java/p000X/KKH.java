package p000X;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes8.dex */
public final class KKH implements InterfaceC50495OVi {
    public final /* synthetic */ JXA A00;

    public KKH(JXA jxa) {
        this.A00 = jxa;
    }

    @Override // p000X.InterfaceC50495OVi
    public void C0y(int i) {
        Context context = this.A00.A00;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
