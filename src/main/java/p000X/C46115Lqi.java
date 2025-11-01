package p000X;

import java.util.Arrays;

/* renamed from: X.Lqi */
/* loaded from: classes9.dex */
public final class C46115Lqi extends C0JW {

    /* renamed from: $t */
    public final int f2762$t = 1;
    public final long A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C46115Lqi(Object obj, String str, String str2, long j) {
        this(obj, str, str2, "", j);
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (this.f2762$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46115Lqi)) {
                return false;
            }
            C46115Lqi c46115Lqi = (C46115Lqi) obj;
            if (c46115Lqi.f2762$t != 1 || !C24750yX.areEqual(this.A04, c46115Lqi.A04) || this.A00 != c46115Lqi.A00 || !C24750yX.areEqual(this.A02, c46115Lqi.A02) || !C24750yX.areEqual(this.A03, c46115Lqi.A03)) {
                return false;
            }
            obj2 = this.A01;
            obj3 = c46115Lqi.A01;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46115Lqi)) {
                return false;
            }
            C46115Lqi c46115Lqi2 = (C46115Lqi) obj;
            if (c46115Lqi2.f2762$t != 0 || !C24750yX.areEqual(this.A04, c46115Lqi2.A04) || this.A00 != c46115Lqi2.A00 || !C24750yX.areEqual(this.A02, c46115Lqi2.A02) || !C24750yX.areEqual(this.A01, c46115Lqi2.A01)) {
                return false;
            }
            obj2 = this.A03;
            obj3 = c46115Lqi2.A03;
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA00;
        int iHashCode;
        int i = this.f2762$t;
        int iA04 = AnonymousClass001.A04(this.A02, AbstractC22364AkP.A00(this.A00, this.A04.hashCode() * 31));
        if (i != 0) {
            iA00 = AnonymousClass001.A04(this.A03, iA04);
            iHashCode = Arrays.hashCode((byte[]) this.A01);
        } else {
            iA00 = (iA04 + AnonymousClass001.A00(this.A01)) * 31;
            iHashCode = this.A03.hashCode();
        }
        return iA00 + iHashCode;
    }

    public C46115Lqi(long j, String str, String str2, byte[] bArr, String str3) {
        AbstractC93764aE.A0k(1, str, str2, str3);
        C24750yX.A0G(bArr, 5);
        this.A04 = str;
        this.A00 = j;
        this.A02 = str2;
        this.A03 = str3;
        this.A01 = bArr;
    }

    public C46115Lqi(Object obj, String str, String str2, String str3, long j) {
        C18P.A1J(str, str2);
        C24750yX.A0G(str3, 5);
        this.A04 = str;
        this.A00 = j;
        this.A02 = str2;
        this.A01 = obj;
        this.A03 = str3;
    }
}
