package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class BRE extends C0JW {
    public final int A00;
    public final EnumC34131dQ A01;
    public final String A02;
    public final String A03;
    public final Function0 A04;
    public final Function0 A05;

    public BRE(EnumC34131dQ enumC34131dQ, String str, String str2, Function0 function0, Function0 function02, int i) {
        C24750yX.A0G(str2, 3);
        this.A02 = str;
        this.A00 = i;
        this.A03 = str2;
        this.A01 = enumC34131dQ;
        this.A04 = function0;
        this.A05 = function02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRE) {
                BRE bre = (BRE) obj;
                if (!C24750yX.areEqual(this.A02, bre.A02) || this.A00 != bre.A00 || !C24750yX.areEqual(this.A03, bre.A03) || this.A01 != bre.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A04(this.A03, (AbstractC93734aB.A03(this.A02) + this.A00) * 31));
    }
}
