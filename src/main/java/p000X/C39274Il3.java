package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.Il3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39274Il3 extends C200949g7 {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final Uri A05;
    public final EnumC118355hZ A06;
    public final EnumC118355hZ A07;
    public final EnumC113145Sj A08;
    public final Long A09;
    public final Long A0A;
    public final String A0B;
    public final String A0C;

    public C39274Il3(Uri uri, Uri uri2, Uri uri3, Uri uri4, EnumC118355hZ enumC118355hZ, EnumC118355hZ enumC118355hZ2, EnumC113145Sj enumC113145Sj, Long l, Long l2, String str, String str2, int i, int i2) {
        C18O.A1N(uri, 3, enumC118355hZ);
        C18O.A1Q(uri3, 7, enumC118355hZ2);
        C24750yX.A0G(str2, 12);
        super.A00 = enumC113145Sj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = i;
        this.A08 = enumC113145Sj;
        this.A03 = uri;
        this.A02 = uri2;
        this.A06 = enumC118355hZ;
        this.A09 = l;
        this.A05 = uri3;
        this.A04 = uri4;
        this.A07 = enumC118355hZ2;
        this.A0A = l2;
        this.A0B = str;
        this.A0C = str2;
        this.A00 = i2;
    }

    @Override // p000X.C200949g7
    public EnumC113145Sj A00() {
        return this.A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39274Il3) {
                C39274Il3 c39274Il3 = (C39274Il3) obj;
                if (this.A01 != c39274Il3.A01 || this.A08 != c39274Il3.A08 || !C24750yX.areEqual(this.A03, c39274Il3.A03) || !C24750yX.areEqual(this.A02, c39274Il3.A02) || this.A06 != c39274Il3.A06 || !C24750yX.areEqual(this.A09, c39274Il3.A09) || !C24750yX.areEqual(this.A05, c39274Il3.A05) || !C24750yX.areEqual(this.A04, c39274Il3.A04) || this.A07 != c39274Il3.A07 || !C24750yX.areEqual(this.A0A, c39274Il3.A0A) || !C24750yX.areEqual(this.A0B, c39274Il3.A0B) || !C24750yX.areEqual(this.A0C, c39274Il3.A0C) || this.A00 != c39274Il3.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A0C, AnonymousClass001.A04(this.A0B, (AnonymousClass002.A03(this.A07, (AnonymousClass002.A03(this.A05, (AnonymousClass002.A03(this.A06, (AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A08, this.A01 * 31)) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A0A)) * 31)) + this.A00;
    }
}
