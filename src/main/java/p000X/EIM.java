package p000X;

import kotlin.Deprecated;

@Deprecated(message = "")
/* loaded from: classes7.dex */
public final class EIM {
    public final int A00;
    public final int A01;
    public final int A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public EIM(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3) {
        this.A03 = str;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = str4;
        this.A07 = str5;
        this.A08 = str6;
        this.A02 = i3;
        if ((str2 == null || str2.length() == 0) && (str6 == null || str6.length() == 0)) {
            throw AnonymousClass001.A0L("Either imageUri or videoUri must be non-empty");
        }
        if (str3.length() == 0) {
            throw AnonymousClass001.A0L("mediaId must be non-empty");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EIM) {
                EIM eim = (EIM) obj;
                if (!C24750yX.areEqual(this.A03, eim.A03) || this.A00 != eim.A00 || this.A01 != eim.A01 || !C24750yX.areEqual(this.A04, eim.A04) || !C24750yX.areEqual(this.A05, eim.A05) || !C24750yX.areEqual(this.A06, eim.A06) || !C24750yX.areEqual(this.A07, eim.A07) || !C24750yX.areEqual(this.A08, eim.A08) || this.A02 != eim.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, (C2N6.A04(this.A04, (((C2N6.A03(this.A03) * 31 * 31 * 31 * 31) + this.A00) * 31 * 31) + this.A01) * 31) + 1237) * 31))) * 31) + this.A02;
    }
}
