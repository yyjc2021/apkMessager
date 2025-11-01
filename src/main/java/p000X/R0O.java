package p000X;

import android.content.Context;
import android.view.WindowManager;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0O implements InterfaceC163407kP {
    public WindowManager A00;

    public static R0O A00(Context context) {
        WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(context);
        if (windowManagerA0X == null) {
            return null;
        }
        R0O r0o = new R0O();
        r0o.A00 = windowManagerA0X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r0o;
    }

    @Override // p000X.InterfaceC163407kP
    public void Cm2(InterfaceC161837hl interfaceC161837hl) {
        interfaceC161837hl.Bze(this.A00.getDefaultDisplay());
    }

    @Override // p000X.InterfaceC163407kP
    public void DGl() {
    }
}
