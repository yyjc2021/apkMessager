package p000X;

import android.os.Bundle;

/* renamed from: X.5Hy, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Hy extends C4NE {
    @Override // p000X.C4NE
    public final void A00(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            A02(null);
        } else {
            A01(new C4SS("Invalid response to one way request"));
        }
    }

    @Override // p000X.C4NE
    public final boolean A03() {
        return true;
    }
}
