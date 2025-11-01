package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.IEz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38289IEz extends C0JW {
    public int A00;
    public long A01;
    public Bitmap A02;
    public Uri A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38289IEz) {
                C38289IEz c38289IEz = (C38289IEz) obj;
                if (this.A00 != c38289IEz.A00 || this.A01 != c38289IEz.A01 || !C24750yX.areEqual(this.A06, c38289IEz.A06) || this.A04 != c38289IEz.A04 || !C24750yX.areEqual(this.A03, c38289IEz.A03) || !C24750yX.areEqual(this.A02, c38289IEz.A02) || !C24750yX.areEqual(this.A05, c38289IEz.A05) || !C24750yX.areEqual(this.A07, c38289IEz.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A06, AbstractC22364AkP.A00(this.A01, this.A00 * 31));
        Integer num = this.A04;
        return ((((((AbstractC36440HSv.A0A(num, AbstractC41111JcK.A01(num), iA04) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A04(this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LmsMirrorViewItem(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", rtssNetworkId=");
        sbA0k.append(this.A01);
        sbA0k.append(", ownerId=");
        sbA0k.append(this.A06);
        sbA0k.append(", type=");
        Integer num = this.A04;
        sbA0k.append(num != null ? AbstractC41111JcK.A01(num) : StrictModeDI.empty);
        sbA0k.append(", uri=");
        sbA0k.append(this.A03);
        sbA0k.append(", bitmap=");
        sbA0k.append(this.A02);
        sbA0k.append(", displayName=");
        sbA0k.append(this.A05);
        sbA0k.append(", profilePictureUrl=");
        return AbstractC22360AkL.A0t(this.A07, sbA0k);
    }
}
