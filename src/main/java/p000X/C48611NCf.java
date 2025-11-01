package p000X;

import android.os.Bundle;

/* renamed from: X.NCf */
/* loaded from: classes9.dex */
public final class C48611NCf {
    public static final NEH A01 = new NEH();
    public final Bundle A00;

    public C48611NCf(String str, String str2) {
        C24750yX.A0G(str2, 2);
        Bundle bundleA0G = C18N.A0G();
        this.A00 = bundleA0G;
        bundleA0G.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", 20121101);
        bundleA0G.putString("com.facebook.platform.status.ERROR_TYPE", str);
        bundleA0G.putString("com.facebook.platform.status.ERROR_DESCRIPTION", str2);
    }
}
