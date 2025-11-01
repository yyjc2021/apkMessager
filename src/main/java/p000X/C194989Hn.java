package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.9Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194989Hn extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final Integer A07;

    public C194989Hn(Integer num, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.A06 = i;
        this.A02 = i2;
        this.A03 = i3;
        this.A05 = i4;
        this.A04 = i5;
        this.A00 = i6;
        this.A01 = i7;
        this.A07 = num;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TOP_LEFT";
            case 2:
                return "TOP_RIGHT";
            case 3:
                return "BOTTOM_LEFT";
            case 4:
                return "BOTTOM_RIGHT";
            default:
                return "ABSOLUTE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C194989Hn) {
                C194989Hn c194989Hn = (C194989Hn) obj;
                if (this.A06 != c194989Hn.A06 || this.A02 != c194989Hn.A02 || this.A03 != c194989Hn.A03 || this.A05 != c194989Hn.A05 || this.A04 != c194989Hn.A04 || this.A00 != c194989Hn.A00 || this.A01 != c194989Hn.A01 || this.A07 != c194989Hn.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((((((((((((this.A06 * 31) + this.A02) * 31) + this.A03) * 31) + this.A05) * 31) + this.A04) * 31) + this.A00) * 31) + this.A01) * 31;
        Integer num = this.A07;
        return i + (num == null ? 0 : C18Q.A03(num, A00(num)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FloatingViewState(width=");
        sbA0k.append(this.A06);
        sbA0k.append(", height=");
        sbA0k.append(this.A02);
        sbA0k.append(", leftMargin=");
        sbA0k.append(this.A03);
        sbA0k.append(", topMargin=");
        sbA0k.append(this.A05);
        sbA0k.append(", rightMargin=");
        sbA0k.append(this.A04);
        sbA0k.append(", bottomMargin=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(11));
        sbA0k.append(this.A01);
        sbA0k.append(", corner=");
        Integer num = this.A07;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        return C18P.A0o(sbA0k);
    }

    public C194989Hn() {
        this.A06 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A05 = 0;
        this.A04 = 0;
        this.A00 = 0;
        this.A01 = 0;
        this.A07 = null;
    }
}
