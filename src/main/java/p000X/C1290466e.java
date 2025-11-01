package p000X;

import android.net.Uri;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.66e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1290466e extends C0JW {
    public final Uri A00;
    public final Uri A01;
    public final Uri A02;
    public final C1291766s A03;
    public final C1291466p A04;
    public final Integer A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public C1290466e(Uri uri, Uri uri2, Uri uri3, C1291766s c1291766s, C1291466p c1291466p, Integer num, String str, boolean z) {
        C24750yX.A0G(num, 8);
        this.A04 = c1291466p;
        this.A03 = c1291766s;
        this.A01 = uri;
        this.A00 = uri2;
        this.A06 = str;
        this.A08 = z;
        this.A02 = uri3;
        this.A05 = num;
        this.A07 = uri2 != null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1290466e) {
                C1290466e c1290466e = (C1290466e) obj;
                if (!C24750yX.areEqual(this.A04, c1290466e.A04) || !C24750yX.areEqual(this.A03, c1290466e.A03) || !C24750yX.areEqual(this.A01, c1290466e.A01) || !C24750yX.areEqual(this.A00, c1290466e.A00) || !C24750yX.areEqual(this.A06, c1290466e.A06) || this.A08 != c1290466e.A08 || !C24750yX.areEqual(this.A02, c1290466e.A02) || this.A05 != c1290466e.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (AbstractC56782gY.A01(((((((((AnonymousClass001.A00(this.A04) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A06)) * 31, this.A08) + AbstractC93734aB.A02(this.A02)) * 31;
        Integer num = this.A05;
        return iA01 + C18Q.A03(num, C3DW.A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("encryptedPayload: ");
        sbA0k.append(this.A03);
        sbA0k.append(", persistentFilePath: ");
        sbA0k.append(this.A01);
        sbA0k.append(", e2eeDestinationUri: ");
        sbA0k.append(this.A00);
        sbA0k.append(", mimeType: ");
        sbA0k.append(this.A06);
        sbA0k.append(", isLegacyDocument: ");
        sbA0k.append(this.A08);
        sbA0k.append(", receiverFetchCdnUri: ");
        sbA0k.append(this.A02);
        sbA0k.append(", mediaRequestType: ");
        Integer num = this.A05;
        return AnonymousClass001.A0e(num != null ? C3DW.A00(num) : StrictModeDI.empty, sbA0k);
    }
}
