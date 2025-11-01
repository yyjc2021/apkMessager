package p000X;

import android.app.Activity;
import android.content.Context;

/* renamed from: X.HeS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36857HeS implements InterfaceC44385Kvo {

    /* renamed from: $t */
    public final int f2181$t;
    public final Object A00;

    public C36857HeS(Object obj, int i) {
        this.f2181$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44385Kvo
    public final void onCancel() {
        switch (this.f2181$t) {
            case 0:
                LDX ldx = (LDX) this.A00;
                LDX.A03(ldx);
                ldx.A00 = 6;
                break;
            case 1:
                Context context = ((C41681Jlg) this.A00).A00;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                    break;
                }
                break;
            case 2:
            default:
                AbstractC22352AkD.A1R(this.A00);
                break;
            case 3:
                ((C2JG) this.A00).A02();
                break;
        }
    }
}
