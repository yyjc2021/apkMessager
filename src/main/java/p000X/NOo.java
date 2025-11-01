package p000X;

import android.content.Context;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes9.dex */
public final class NOo {
    public final C273418w A00;

    public NOo(int i) {
    }

    public static InterfaceC90164Io A00() {
        return A01(C95914eP.A03());
    }

    public static final InterfaceC90164Io A01(NOo nOo) {
        return AbstractC93744aC.A0L(nOo.A00);
    }

    public static boolean A02() {
        return C95914eP.A03().A04();
    }

    public static boolean A03(Context context) {
        return ((MobileConfigUnsafeContext) A01(BlueFBPayGatingProvider.A00(context))).Ac4(36310512532717992L);
    }

    public boolean A04() {
        return C18N.A1X(AbstractC93744aC.A0L(this.A00), 36318097426101622L);
    }

    public NOo() {
        this.A00 = AbstractC93734aB.A0b();
    }
}
