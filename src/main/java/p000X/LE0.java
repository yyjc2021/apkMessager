package p000X;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class LE0 implements OYW {
    public static final LE0 A00 = new LE0();

    @Override // p000X.OYW
    public boolean Ads() {
        return true;
    }

    @Override // p000X.OYW
    public boolean Aq3() {
        return true;
    }

    @Override // p000X.OYW
    public boolean BP5() {
        return false;
    }

    @Override // p000X.OYW
    public Bundle DF0() {
        return null;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof LE0);
    }

    @Override // p000X.OYW
    public String getName() {
        return "full_screen";
    }

    public int hashCode() {
        return -385439243;
    }

    public String toString() {
        return "FullScreenLayoutConfig";
    }
}
