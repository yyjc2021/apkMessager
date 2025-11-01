package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class BR3 extends C0JW {
    public final Integer A00;
    public final String A01;
    public final Function1 A02;

    public BR3(Integer num, String str, Function1 function1) {
        C18Q.A0W(str, num, function1);
        this.A01 = str;
        this.A00 = num;
        this.A02 = function1;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR3) {
                BR3 br3 = (BR3) obj;
                if (!C24750yX.areEqual(this.A01, br3.A01) || this.A00 != br3.A00 || !C24750yX.areEqual(this.A02, br3.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A01);
        int iIntValue = this.A00.intValue();
        return C18N.A07(this.A02, AbstractC93754aD.A05(1 != iIntValue ? "Primary" : "Secondary", iIntValue, iA03));
    }
}
