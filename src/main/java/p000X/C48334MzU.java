package p000X;

import android.net.Uri;
import java.util.Map;
import java.util.Set;

/* renamed from: X.MzU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48334MzU {
    public final Map A00 = AnonymousClass001.A0w();
    public final Set A02 = AnonymousClass001.A0x();
    public final Set A01 = AnonymousClass001.A0x();

    public final void A00(String str) {
        String host;
        C24750yX.A0G(str, 0);
        Set set = this.A02;
        synchronized (set) {
            Uri uriA0D = AbstractC44812L6r.A0D(str);
            if (uriA0D != null && (host = uriA0D.getHost()) != null) {
                set.add(host);
            }
        }
    }
}
