package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public final class M1E extends AbstractC18500mL {
    @Override // p000X.AbstractC18500mL
    public boolean A01(Uri uri) {
        if (uri == null || uri.getHost() == null || uri.getPath() == null) {
            return false;
        }
        return AbstractC12100Xa.A15(AbstractC165617oR.A0y("http", "https"), uri.getScheme());
    }
}
