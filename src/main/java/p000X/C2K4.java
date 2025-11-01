package p000X;

import android.content.Context;

/* renamed from: X.2K4, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class C2K4 {
    public static C2K5 A00(C4E5 c4e5, int i) {
        if (i <= -1) {
            i = c4e5.Chd();
        }
        return new C2K5(c4e5.getClass(), i);
    }

    public static void A01(Context context, C4E5 c4e5, InterfaceC874245b interfaceC874245b, Object obj) {
        C2K3 c2k3A00;
        if (AbstractC28661Fr.A03 && (obj instanceof AbstractC65272xU)) {
            ((AbstractC65272xU) obj).A0T();
        }
        if (!c4e5.B6b().A01 || (c2k3A00 = C2Jy.A00(context, c4e5, interfaceC874245b, c4e5.Chd())) == null) {
            return;
        }
        c2k3A00.Cmm(obj);
    }
}
