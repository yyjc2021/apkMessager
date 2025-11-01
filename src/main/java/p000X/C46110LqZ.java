package p000X;

import java.util.List;

/* renamed from: X.LqZ */
/* loaded from: classes9.dex */
public final class C46110LqZ extends C0JW {

    /* renamed from: $t */
    public final int f2760$t = 1;
    public String A00;
    public String A01;
    public String A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C46110LqZ(String str) {
        C24750yX.A0G(str, 1);
        this.A05 = str;
        this.A03 = AnonymousClass001.A0x();
        this.A04 = AnonymousClass001.A0x();
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (this.f2760$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46110LqZ)) {
                return false;
            }
            C46110LqZ c46110LqZ = (C46110LqZ) obj;
            if (c46110LqZ.f2760$t != 1) {
                return false;
            }
            str = this.A05;
            str2 = c46110LqZ.A05;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46110LqZ)) {
                return false;
            }
            C46110LqZ c46110LqZ2 = (C46110LqZ) obj;
            if (c46110LqZ2.f2760$t != 0 || !C24750yX.areEqual(this.A05, c46110LqZ2.A05) || !C24750yX.areEqual(this.A00, c46110LqZ2.A00) || !C24750yX.areEqual(this.A01, c46110LqZ2.A01) || !C24750yX.areEqual(this.A04, c46110LqZ2.A04) || !C24750yX.areEqual(this.A03, c46110LqZ2.A03)) {
                return false;
            }
            str = this.A02;
            str2 = c46110LqZ2.A02;
        }
        return C24750yX.areEqual(str, str2);
    }

    public int hashCode() {
        int i = this.f2760$t;
        String str = this.A05;
        if (i != 0) {
            return str.hashCode();
        }
        return AbstractC93734aB.A05(this.A02, (AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(str)))) + AnonymousClass001.A00(this.A03)) * 31);
    }

    public C46110LqZ(String str, String str2, String str3, String str4, List list, List list2) {
        this.A05 = str;
        this.A00 = str2;
        this.A01 = str3;
        this.A04 = list;
        this.A03 = list2;
        this.A02 = str4;
    }
}
