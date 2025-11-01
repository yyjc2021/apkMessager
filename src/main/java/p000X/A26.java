package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class A26 {
    public final EffectItem A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;

    @NeverInline
    public A26(C186998qy c186998qy) {
        this.A03 = null;
        this.A00 = c186998qy.A00;
        Integer num = c186998qy.A01;
        C2N6.A07(num, "effectTrigger");
        this.A01 = num;
        this.A02 = c186998qy.A02;
        this.A04 = c186998qy.A03;
    }

    public A26(EffectItem effectItem, Integer num, Integer num2, String str, String str2) {
        this.A03 = str;
        this.A00 = effectItem;
        C2N6.A07(num, "effectTrigger");
        this.A01 = num;
        this.A02 = num2;
        this.A04 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof A26) {
                A26 a26 = (A26) obj;
                if (!C24750yX.areEqual(this.A03, a26.A03) || !C24750yX.areEqual(this.A00, a26.A00) || this.A01 != a26.A01 || this.A02 != a26.A02 || !C24750yX.areEqual(this.A04, a26.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A00, C2N6.A03(this.A03)) * 31) + AbstractC165647oU.A09(this.A01);
        Integer num = this.A02;
        return C2N6.A04(this.A04, (iA04 * 31) + (num != null ? num.intValue() : -1));
    }
}
