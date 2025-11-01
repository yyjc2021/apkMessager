package p000X;

import java.util.AbstractCollection;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.GQm */
/* loaded from: classes7.dex */
public final class C34420GQm {
    public static volatile EnumC34131dQ A08;
    public static volatile EnumC1083756x A09;
    public static volatile CharSequence A0A;
    public final int A00;
    public final G2C A01;
    public final String A02;
    public final String A03;
    public final EnumC34131dQ A04;
    public final EnumC1083756x A05;
    public final CharSequence A06;
    public final Set A07;

    /* JADX WARN: Removed duplicated region for block: B:28:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34420GQm(GSZ gsz) {
        boolean z;
        String str = gsz.A05;
        C2N6.A07(str, "analyticsName");
        this.A02 = str;
        String str2 = gsz.A06;
        C2N6.A07(str2, "description");
        this.A03 = str2;
        this.A04 = gsz.A01;
        this.A00 = gsz.A00;
        this.A01 = gsz.A02;
        this.A06 = gsz.A04;
        this.A05 = gsz.A03;
        this.A07 = Collections.unmodifiableSet(gsz.A07);
        CharSequence charSequenceA04 = A04();
        if (charSequenceA04 != null) {
            z = charSequenceA04.length() == 0;
        }
        String strA00 = AnonymousClass000.A00(4);
        if (z) {
            throw AnonymousClass001.A0L(strA00);
        }
        String str3 = this.A03;
        if (str3 == null || str3.length() == 0) {
            throw AnonymousClass001.A0L(strA00);
        }
        if (this.A02.length() == 0) {
            throw AnonymousClass001.A0L(strA00);
        }
    }

    public static C34420GQm A00(GSZ gsz, String str) {
        gsz.A05 = str;
        return new C34420GQm(gsz);
    }

    public static void A01(GSZ gsz, String str, AbstractCollection abstractCollection) {
        gsz.A05 = str;
        abstractCollection.add(new C34420GQm(gsz));
    }

    public EnumC34131dQ A02() {
        if (this.A07.contains("icon")) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC34131dQ.A4X;
                }
            }
        }
        return A08;
    }

    public EnumC1083756x A03() {
        if (this.A07.contains("titleStyle")) {
            return this.A05;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = EnumC1083756x.REGULAR;
                }
            }
        }
        return A09;
    }

    public CharSequence A04() {
        if (this.A07.contains("title")) {
            return this.A06;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = "";
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34420GQm) {
                C34420GQm c34420GQm = (C34420GQm) obj;
                if (!C24750yX.areEqual(this.A02, c34420GQm.A02) || !C24750yX.areEqual(this.A03, c34420GQm.A03) || A02() != c34420GQm.A02() || this.A00 != c34420GQm.A00 || !C24750yX.areEqual(this.A01, c34420GQm.A01) || !C24750yX.areEqual(A04(), c34420GQm.A04()) || A03() != c34420GQm.A03()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A03(this.A02));
        int iA042 = C2N6.A04(A04(), C2N6.A04(this.A01, (((iA04 * 31) + AbstractC165647oU.A08(A02())) * 31 * 31) + this.A00));
        return (iA042 * 31) + ECJ.A01(A03());
    }
}
