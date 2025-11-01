package p000X;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class NvL implements InterfaceC50514OWg {

    /* renamed from: $t */
    public final int f2946$t;
    public final Object A00;

    public NvL(Object obj, int i) {
        this.f2946$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50514OWg
    public DialogInterface.OnClickListener AwM(Context context) {
        switch (this.f2946$t) {
            case 0:
                return ((NvN) this.A00).A00;
            case 1:
                return ((NvN) this.A00).A01;
            default:
                return ((NvO) this.A00).A00;
        }
    }

    @Override // p000X.InterfaceC50514OWg
    public String BIW(Context context) {
        switch (this.f2946$t) {
            case 0:
                return ((NvN) this.A00).A02;
            case 1:
                return ((NvN) this.A00).A03;
            default:
                return context.getResources().getString(2132021612);
        }
    }
}
