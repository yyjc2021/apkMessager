package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class GCN {
    public final Drawable A00;
    public final Uri A01;

    public GCN(Drawable drawable, Uri uri) {
        C2N6.A07(drawable, "placeholderDrawable");
        this.A00 = drawable;
        this.A01 = uri;
        if (uri == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCN) {
                GCN gcn = (GCN) obj;
                if (!C24750yX.areEqual(this.A00, gcn.A00) || !C24750yX.areEqual(this.A01, gcn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
