package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Kbt */
/* loaded from: classes8.dex */
public final class C43264Kbt implements Rp9 {
    public final String A00;

    public C43264Kbt(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        int length = str.length();
        if (length <= 0) {
            throw AnonymousClass001.A0L("Empty string is not allowed");
        }
        if (JI6.A00(str.charAt(0))) {
            throw C18O.A0S("String '", str, "' starts with a digit");
        }
        if (JI6.A00(str.charAt(length - 1))) {
            throw C18O.A0S("String '", str, "' ends with a digit");
        }
    }

    @Override // p000X.Rp9
    public Object AHy(CharSequence charSequence, Object obj, int i) {
        Function0 c43381KeT;
        String str = this.A00;
        int length = str.length();
        int i2 = length + i;
        if (i2 <= charSequence.length()) {
            for (int i3 = 0; i3 < length; i3++) {
                if (charSequence.charAt(i + i3) != str.charAt(i3)) {
                    c43381KeT = new C43381KeT(this, i, charSequence, i3, 4);
                }
            }
            return Integer.valueOf(i2);
        }
        c43381KeT = new HZH(this, 32);
        return new QIC(c43381KeT, i);
    }

    public String toString() {
        return AbstractC10760Rg.A0O(this.A00, '\'', '\'');
    }
}
