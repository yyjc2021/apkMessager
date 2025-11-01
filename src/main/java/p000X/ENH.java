package p000X;

import android.net.Uri;

/* loaded from: classes7.dex */
public final class ENH extends C0JW {
    public final int A00;
    public final Uri A01;
    public final IFG A02;
    public final String A03;
    public final boolean A04;

    public ENH(Uri uri, IFG ifg, String str, int i, boolean z) {
        this.A03 = str;
        this.A01 = uri;
        this.A02 = ifg;
        this.A00 = i;
        this.A04 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ENH) {
                ENH enh = (ENH) obj;
                if (!C24750yX.areEqual(this.A03, enh.A03) || !C24750yX.areEqual(this.A01, enh.A01) || !C24750yX.areEqual(this.A02, enh.A02) || this.A00 != enh.A00 || this.A04 != enh.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((C18P.A05(this.A03) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02)) * 31) + this.A00) * 31) + AbstractC56782gY.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FoldersMetaData(title=");
        sbA0k.append(this.A03);
        sbA0k.append(", profileUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", foldersBadgeInfo=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(211));
        sbA0k.append(this.A00);
        sbA0k.append(", isDisableRequested=");
        sbA0k.append(this.A04);
        return C18P.A0o(sbA0k);
    }
}
