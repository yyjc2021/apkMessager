package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Kbr */
/* loaded from: classes8.dex */
public final class C43262Kbr implements Rp9 {
    public String A00;
    public Function2 A01;
    public boolean A02;

    @Override // p000X.Rp9
    public Object AHy(CharSequence charSequence, Object obj, int i) {
        Function2 function2;
        boolean z = true;
        if (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt == '-') {
                function2 = this.A01;
            } else {
                if (cCharAt != '+' || !this.A02) {
                    return new QIC(new C43367KeF(cCharAt, 7, this), i);
                }
                function2 = this.A01;
                z = false;
            }
            AbstractC22354AkF.A1Y(obj, function2, z);
            i++;
        }
        return Integer.valueOf(i);
    }

    public String toString() {
        return this.A00;
    }
}
