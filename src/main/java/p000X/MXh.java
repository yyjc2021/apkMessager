package p000X;

import android.app.KeyguardManager;
import android.content.Context;

/* loaded from: classes9.dex */
public final class MXh {
    public KeyguardManager A00;
    public Context A01;
    public C47872Mph A02;
    public Integer A03;

    public final boolean A00() {
        KeyguardManager keyguardManager = this.A00;
        if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
            return false;
        }
        C47872Mph c47872Mph = this.A02;
        Context context = this.A01;
        int iA00 = AbstractC47451MiL.A00(this.A03);
        C24750yX.A0G(context, 0);
        return ((C78243kI) c47872Mph.A00.invoke(context)).A04(iA00) == 0;
    }
}
