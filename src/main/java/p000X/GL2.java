package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* loaded from: classes7.dex */
public final class GL2 {
    public final Drawable A00;
    public final Uri A01;
    public final EnumC34131dQ A02;
    public final EnumC45781zm A03;
    public final Boolean A04;

    public GL2(G3U g3u) {
        this.A04 = g3u.A03;
        this.A00 = g3u.A00;
        this.A03 = null;
        this.A01 = g3u.A01;
        this.A02 = g3u.A02;
    }

    public GL2(Drawable drawable, Uri uri, EnumC34131dQ enumC34131dQ, EnumC45781zm enumC45781zm, Boolean bool) {
        this.A04 = bool;
        this.A00 = drawable;
        this.A03 = enumC45781zm;
        this.A01 = uri;
        this.A02 = enumC34131dQ;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GL2) {
                GL2 gl2 = (GL2) obj;
                if (!C24750yX.areEqual(this.A04, gl2.A04) || !C24750yX.areEqual(this.A00, gl2.A00) || this.A03 != gl2.A03 || !C24750yX.areEqual(this.A01, gl2.A01) || this.A02 != gl2.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, (C2N6.A04(this.A00, C2N6.A03(this.A04)) * 31) + AbstractC165647oU.A08(this.A03));
        return (iA04 * 31) + ECJ.A01(this.A02);
    }
}
