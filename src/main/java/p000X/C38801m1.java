package p000X;

import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.1m1 */
/* loaded from: classes2.dex */
public final class C38801m1 implements Serializable {
    public static final C38801m1 A01 = new C38801m1();
    public static final long serialVersionUID = 1;
    public transient TimeZone A00;
    public final C38821m3 _features;
    public final Boolean _lenient;
    public final Locale _locale;
    public final String _pattern;
    public final EnumC38811m2 _shape;
    public final String _timezoneStr;

    public C38801m1(C38821m3 c38821m3, EnumC38811m2 enumC38811m2, Boolean bool, String str, String str2, Locale locale, TimeZone timeZone) {
        this._pattern = str == null ? "" : str;
        this._shape = enumC38811m2 == null ? EnumC38811m2.ANY : enumC38811m2;
        this._locale = locale;
        this.A00 = timeZone;
        this._timezoneStr = str2;
        this._features = c38821m3 == null ? C38821m3.A02 : c38821m3;
        this._lenient = bool;
    }

    public final C38801m1 A00(C38801m1 c38801m1) {
        TimeZone timeZone;
        C38801m1 c38801m12 = A01;
        if (c38801m1 == c38801m12 || c38801m1 == this) {
            return this;
        }
        if (this == c38801m12) {
            return c38801m1;
        }
        String str = c38801m1._pattern;
        if (str == null || str.isEmpty()) {
            str = this._pattern;
        }
        EnumC38811m2 enumC38811m2 = c38801m1._shape;
        if (enumC38811m2 == EnumC38811m2.ANY) {
            enumC38811m2 = this._shape;
        }
        Locale locale = c38801m1._locale;
        if (locale == null) {
            locale = this._locale;
        }
        C38821m3 c38821m3 = this._features;
        if (c38821m3 == null) {
            c38821m3 = c38801m1._features;
        } else {
            C38821m3 c38821m32 = c38801m1._features;
            if (c38821m32 != null) {
                int i = c38821m32.A00;
                int i2 = c38821m32.A01;
                if (i != 0 || i2 != 0) {
                    int i3 = c38821m3.A01;
                    if (i3 == 0 && c38821m3.A00 == 0) {
                        c38821m3 = c38821m32;
                    } else {
                        int i4 = ((i ^ (-1)) & i3) | i2;
                        int i5 = c38821m3.A00;
                        int i6 = i | ((i2 ^ (-1)) & i5);
                        if (i4 != i3 || i6 != i5) {
                            c38821m32 = new C38821m3(i4, i6);
                            c38821m3 = c38821m32;
                        }
                    }
                }
            }
        }
        Boolean bool = c38801m1._lenient;
        if (bool == null) {
            bool = this._lenient;
        }
        String str2 = c38801m1._timezoneStr;
        if (str2 == null || str2.isEmpty()) {
            str2 = this._timezoneStr;
            timeZone = this.A00;
        } else {
            timeZone = c38801m1.A00;
        }
        return new C38801m1(c38821m3, enumC38811m2, bool, str, str2, locale, timeZone);
    }

    public Boolean A01(AnonymousClass588 anonymousClass588) {
        C38821m3 c38821m3 = this._features;
        int iOrdinal = 1 << anonymousClass588.ordinal();
        if ((c38821m3.A00 & iOrdinal) != 0) {
            return Boolean.FALSE;
        }
        if ((iOrdinal & c38821m3.A01) != 0) {
            return Boolean.TRUE;
        }
        return null;
    }

    public TimeZone A02() {
        TimeZone timeZone = this.A00;
        if (timeZone != null) {
            return timeZone;
        }
        String str = this._timezoneStr;
        if (str == null) {
            return null;
        }
        TimeZone timeZone2 = TimeZone.getTimeZone(str);
        this.A00 = timeZone2;
        return timeZone2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C38801m1 c38801m1 = (C38801m1) obj;
                if (this._shape == c38801m1._shape && this._features.equals(c38801m1._features)) {
                    Boolean bool = this._lenient;
                    Boolean bool2 = c38801m1._lenient;
                    if (bool != null ? !(bool2 == null || !bool.equals(bool2)) : bool2 == null) {
                        String str = this._timezoneStr;
                        String str2 = c38801m1._timezoneStr;
                        if (str != null ? !(str2 == null || !str.equals(str2)) : str2 == null) {
                            String str3 = this._pattern;
                            String str4 = c38801m1._pattern;
                            if (str3 != null ? !(str4 == null || !str3.equals(str4)) : str4 == null) {
                                TimeZone timeZone = this.A00;
                                TimeZone timeZone2 = c38801m1.A00;
                                if (timeZone != null ? !(timeZone2 == null || !timeZone.equals(timeZone2)) : timeZone2 == null) {
                                    Locale locale = this._locale;
                                    Locale locale2 = c38801m1._locale;
                                    if (locale == null) {
                                        if (locale2 == null) {
                                        }
                                    } else if (locale2 != null && locale.equals(locale2)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this._timezoneStr;
        int iHashCode = str == null ? 1 : str.hashCode();
        String str2 = this._pattern;
        if (str2 != null) {
            iHashCode ^= str2.hashCode();
        }
        int iA07 = C18N.A07(this._shape, iHashCode);
        Boolean bool = this._lenient;
        if (bool != null) {
            iA07 ^= bool.hashCode();
        }
        Locale locale = this._locale;
        if (locale != null) {
            iA07 = C18N.A07(locale, iA07);
        }
        return iA07 ^ this._features.hashCode();
    }

    public String toString() {
        return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)", this._pattern, this._shape, this._lenient, this._locale, this._timezoneStr, this._features);
    }

    public C38801m1() {
        Locale locale;
        String str;
        EnumC38811m2 enumC38811m2 = EnumC38811m2.ANY;
        C38821m3 c38821m3 = C38821m3.A02;
        if ("".length() != 0) {
            locale = new Locale("");
            str = "";
        } else {
            locale = null;
            str = null;
        }
        this(c38821m3, enumC38811m2, null, "", str, locale, null);
    }
}
