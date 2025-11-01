package p000X;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* renamed from: X.QaO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53755QaO {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public static final Pattern A0C = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern A0A = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern A09 = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern A0B = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public static int A00(String str, int i, int i2, boolean z) {
        char c;
        boolean z2;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < ' ') {
                z2 = cCharAt != '\t';
            } else {
                if (cCharAt < '\u007f') {
                    if (cCharAt >= '0') {
                        if (cCharAt > '9') {
                            if (cCharAt >= 'a') {
                                c = 'z';
                            } else if (cCharAt >= 'A') {
                                c = 'Z';
                            } else if (cCharAt == ':') {
                            }
                            if (cCharAt > c) {
                            }
                        }
                    }
                }
            }
            if (z2 == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C53755QaO)) {
            return false;
        }
        C53755QaO c53755QaO = (C53755QaO) obj;
        return c53755QaO.A02.equals(this.A02) && c53755QaO.A04.equals(this.A04) && c53755QaO.A01.equals(this.A01) && c53755QaO.A03.equals(this.A03) && c53755QaO.A00 == this.A00 && c53755QaO.A08 == this.A08 && c53755QaO.A06 == this.A06 && c53755QaO.A07 == this.A07 && c53755QaO.A05 == this.A05;
    }

    public int hashCode() {
        return ((((((AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, 527))))) + (!this.A08 ? 1 : 0)) * 31) + (!this.A06 ? 1 : 0)) * 31) + (!this.A07 ? 1 : 0)) * 31) + (!this.A05 ? 1 : 0);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append('=');
        sbA0k.append(this.A04);
        if (this.A07) {
            long j = this.A00;
            if (j == Long.MIN_VALUE) {
                str = "; max-age=0";
            } else {
                sbA0k.append("; expires=");
                str = ((DateFormat) QCZ.A00.get()).format(new Date(j));
            }
            sbA0k.append(str);
        }
        if (!this.A05) {
            sbA0k.append("; domain=");
            sbA0k.append(this.A01);
        }
        sbA0k.append("; path=");
        sbA0k.append(this.A03);
        if (this.A08) {
            sbA0k.append("; secure");
        }
        if (this.A06) {
            sbA0k.append("; httponly");
        }
        return sbA0k.toString();
    }
}
