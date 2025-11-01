package p000X;

import com.facebook.wearable.mediastream.sessionx.data.events.DataEventType;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.ArS */
/* loaded from: classes6.dex */
public final class C22775ArS extends C0JW {

    /* renamed from: $t */
    public final int f1011$t;
    public long A00;
    public Object A01;
    public String A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22775ArS(int i) {
        this(ImmutableList.m410of(), (String) null, 0L);
        this.f1011$t = i;
        if (i != 0) {
            this.f1011$t = 2;
            return;
        }
        this.f1011$t = 0;
        C23962BSz c23962BSz = new C23962BSz("", 9);
        DataEventType.Unknown unknown = new DataEventType.Unknown();
        unknown.data = c23962BSz;
        this.f1011$t = 0;
        this.A00 = 0L;
        this.A02 = "";
        this.A01 = unknown;
    }

    public boolean equals(Object obj) {
        switch (this.f1011$t) {
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22775ArS)) {
                    return false;
                }
                C22775ArS c22775ArS = (C22775ArS) obj;
                return c22775ArS.f1011$t == 2 && C24750yX.areEqual(this.A01, c22775ArS.A01) && C24750yX.areEqual(this.A02, c22775ArS.A02) && this.A00 == c22775ArS.A00;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C22775ArS)) {
                    return false;
                }
                C22775ArS c22775ArS2 = (C22775ArS) obj;
                return c22775ArS2.f1011$t == 3 && C24750yX.areEqual(this.A02, c22775ArS2.A02) && this.A00 == c22775ArS2.A00 && C24750yX.areEqual(this.A01, c22775ArS2.A01);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA00;
        int iHashCode;
        switch (this.f1011$t) {
            case 2:
                iA00 = (C18N.A06(this.A01) + C18P.A05(this.A02)) * 31;
                iHashCode = C18O.A00(this.A00);
                break;
            case 3:
                iA00 = AbstractC22364AkP.A00(this.A00, C18P.A05(this.A02) * 31);
                iHashCode = this.A01.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iA00 + iHashCode;
    }

    public String toString() {
        if (3 - this.f1011$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AddressBookHash(hash=");
        sbA0k.append(this.A02);
        sbA0k.append(", timestamp=");
        sbA0k.append(this.A00);
        sbA0k.append(", countryCodes=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C22775ArS(String str, byte[] bArr, long j) {
        this.f1011$t = 4;
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A00 = j;
        this.A01 = bArr;
    }

    public C22775ArS(OV1 ov1, String str, long j) {
        this.f1011$t = 1;
        this.A00 = j;
        this.A02 = str;
        this.A01 = ov1;
    }

    public C22775ArS(ImmutableList immutableList, String str, long j) {
        this.f1011$t = 2;
        this.A01 = immutableList;
        this.A02 = str;
        this.A00 = j;
    }

    public C22775ArS(String str, List list, long j) {
        this.f1011$t = 3;
        this.A02 = str;
        this.A00 = j;
        this.A01 = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22775ArS() {
        this(ImmutableList.m410of(), (String) null, 0L);
        this.f1011$t = 2;
    }
}
