package p000X;

import com.facebook.pushlite.model.PushInfraMetaData;

/* renamed from: X.5J5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5J5 extends C0JW {
    public final int A00;
    public final int A01;
    public final PushInfraMetaData A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public C5J5(PushInfraMetaData pushInfraMetaData, String str, String str2, String str3, String str4, int i, int i2) {
        C24750yX.A0G(str, 1);
        this.A06 = str;
        this.A02 = pushInfraMetaData;
        this.A05 = str2;
        this.A04 = str3;
        this.A03 = str4;
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5J5) {
                C5J5 c5j5 = (C5J5) obj;
                if (!C24750yX.areEqual(this.A06, c5j5.A06) || !C24750yX.areEqual(this.A02, c5j5.A02) || !C24750yX.areEqual(this.A05, c5j5.A05) || !C24750yX.areEqual(this.A04, c5j5.A04) || !C24750yX.areEqual(this.A03, c5j5.A03) || this.A01 != c5j5.A01 || this.A00 != c5j5.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((AbstractC93734aB.A03(this.A06) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03)) * 31) + this.A01) * 31) + this.A00;
    }
}
