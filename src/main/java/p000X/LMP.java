package p000X;

import androidx.webkit.WebViewCompat;

/* loaded from: classes9.dex */
public final class LMP extends LMT {
    public LMP() {
        super("MULTI_PROFILE", "MULTI_PROFILE");
    }

    @Override // p000X.AbstractC48915NdH
    public boolean A01() {
        if (!super.A01() || !NC9.A00("MULTI_PROCESS")) {
            return false;
        }
        if (NC9.A0W.A01()) {
            return WebViewCompat.A02().BFU().isMultiProcessEnabled();
        }
        throw AnonymousClass001.A0q(AnonymousClass000.A00(53));
    }
}
