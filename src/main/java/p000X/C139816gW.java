package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6gW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139816gW extends C0JW {
    public final Uri A00;
    public final C6SD A01;
    public final Integer A02;
    public final String A03;
    public final String A04;

    @NeverInline
    public C139816gW(Uri uri, C6SD c6sd, Integer num, String str, String str2) {
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(num, 4);
        this.A04 = str;
        this.A03 = str2;
        this.A00 = uri;
        this.A02 = num;
        this.A01 = c6sd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139816gW) {
                C139816gW c139816gW = (C139816gW) obj;
                if (!C24750yX.areEqual(this.A04, c139816gW.A04) || !C24750yX.areEqual(this.A03, c139816gW.A03) || !C24750yX.areEqual(this.A00, c139816gW.A00) || this.A02 != c139816gW.A02 || this.A01 != c139816gW.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iHashCode = ((this.A04.hashCode() * 31) + this.A03.hashCode()) * 31;
        Uri uri = this.A00;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "NOT_VERIFIED";
                break;
            case 2:
                str = "VERIFIED";
                break;
            case 3:
                str = "VERIFIED_FOOTER";
                break;
            default:
                str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                break;
        }
        return ((iHashCode2 + str.hashCode() + iIntValue) * 31) + this.A01.hashCode();
    }

    public C139816gW() {
        this(null, C6SD.A04, C0RG.A00, "", "");
    }
}
