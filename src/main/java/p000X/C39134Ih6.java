package p000X;

import java.util.Arrays;

/* renamed from: X.Ih6 */
/* loaded from: classes8.dex */
public final class C39134Ih6 extends C7c1 {
    public final EnumC39801Iv8 A00;

    public C39134Ih6(EnumC39801Iv8 enumC39801Iv8) {
        this.A00 = enumC39801Iv8;
    }

    public static void A00(EnumC39801Iv8 enumC39801Iv8, C6IC c6ic) {
        c6ic.A0A(new C39134Ih6(enumC39801Iv8));
    }

    @Override // p000X.C7c1
    public String toString() {
        return AbstractC93744aC.A0v("%s: %s", Arrays.copyOf(new Object[]{super.toString(), this.A00}, 2));
    }
}
