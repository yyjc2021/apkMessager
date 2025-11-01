package p000X;

import android.os.Bundle;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209359xQ {
    public final Bundle A00;
    public final InterfaceC21882Ac1 A01;
    public final String A02;

    @NeverInline
    public C209359xQ(Bundle bundle, InterfaceC21882Ac1 interfaceC21882Ac1, String str) {
        this.A02 = str;
        Bundle bundleA0G = C18N.A0G();
        this.A00 = bundleA0G;
        if (bundle != null) {
            bundleA0G.putAll(bundle);
        }
        this.A01 = interfaceC21882Ac1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C209359xQ)) {
            return false;
        }
        return C24750yX.areEqual(((C209359xQ) obj).A02, this.A02);
    }

    public int hashCode() {
        return this.A02.hashCode();
    }
}
