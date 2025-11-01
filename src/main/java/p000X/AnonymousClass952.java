package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Arrays;

/* renamed from: X.952, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass952 {
    public final C82h A00;

    public AnonymousClass952(C82h c82h) {
        this.A00 = c82h;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C82h c82h = this.A00;
                ThreadKey threadKey = c82h.A01.A0i;
                C82h c82h2 = ((AnonymousClass952) obj).A00;
                if (!C24750yX.areEqual(threadKey, c82h2.A01.A0i) || c82h.A00 != c82h2.A00 || c82h.A02 != c82h2.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        C82h c82h = this.A00;
        return Arrays.hashCode(new Object[]{c82h.A01.A0i, c82h.A00, c82h.A02});
    }
}
