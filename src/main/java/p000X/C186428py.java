package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8py */
/* loaded from: classes5.dex */
public final class C186428py extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f422$t;
    public final String A00;
    public final String A01;

    @NeverInline
    public C186428py(String str, String str2, int i) {
        this.f422$t = i;
        if (i != 0) {
            this.A01 = str;
            this.A00 = str2;
        } else {
            this.A00 = str;
            this.A01 = str2;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (this.f422$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186428py)) {
                return false;
            }
            C186428py c186428py = (C186428py) obj;
            if (c186428py.f422$t != 1 || !C24750yX.areEqual(this.A01, c186428py.A01)) {
                return false;
            }
            str = this.A00;
            str2 = c186428py.A00;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186428py)) {
                return false;
            }
            C186428py c186428py2 = (C186428py) obj;
            if (c186428py2.f422$t != 0 || !C24750yX.areEqual(this.A00, c186428py2.A00)) {
                return false;
            }
            str = this.A01;
            str2 = c186428py2.A01;
        }
        return C24750yX.areEqual(str, str2);
    }

    public int hashCode() {
        int iA05;
        String str;
        if (this.f422$t != 0) {
            iA05 = C18P.A05(this.A01) * 31;
            str = this.A00;
        } else {
            iA05 = C18P.A05(this.A00) * 31;
            str = this.A01;
        }
        return iA05 + AbstractC93734aB.A04(str);
    }

    public String toString() {
        return this.f422$t != 0 ? super.toString() : AbstractC10760Rg.A0y("TranslatedMessageMetadata(translatedText=", this.A00, ", translatedTextDialect=", this.A01, ')');
    }
}
