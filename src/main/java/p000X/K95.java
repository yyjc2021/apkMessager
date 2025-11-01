package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class K95 implements InterfaceC163537kc {
    public int A00;
    public Context A01;

    @Override // p000X.InterfaceC163537kc
    public Drawable AK8(C4LQ c4lq) {
        if (!(c4lq instanceof C2D5)) {
            return null;
        }
        HZi hZi = new HZi(this.A01.getResources(), ((C2D5) c4lq).A04);
        hZi.setAlpha(this.A00);
        return hZi;
    }

    @Override // p000X.InterfaceC163537kc
    public boolean DEH(C4LQ c4lq) {
        return true;
    }
}
