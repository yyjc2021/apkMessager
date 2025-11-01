package p000X;

import android.os.Bundle;

/* renamed from: X.MrA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47959MrA {
    public final Bundle A00;
    public final Integer A01;

    public C47959MrA(Bundle bundle, Integer num) {
        this.A01 = num;
        Bundle bundleA0G = C18N.A0G();
        this.A00 = bundleA0G;
        if (bundle != null) {
            bundleA0G.putAll(bundle);
        }
    }
}
