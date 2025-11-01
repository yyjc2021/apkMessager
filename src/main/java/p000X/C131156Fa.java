package p000X;

import android.os.Build;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6Fa */
/* loaded from: classes4.dex */
public final class C131156Fa {
    public final C273418w A00 = C273518x.A00(131091);

    public static final InterfaceC90164Io A00(C131156Fa c131156Fa) {
        return (InterfaceC90164Io) c131156Fa.A00.A00.get();
    }

    public boolean A01() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36323045228564264L) || ((MobileConfigUnsafeContext) A00(this)).Ac4(36323045230464828L);
    }

    public boolean A02() {
        return Build.VERSION.SDK_INT >= 33 && C18N.A1X(A00(this), 36323045229350705L) && !C18N.A1X(A00(this), 36325175532214462L);
    }
}
