package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Z4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Z4 extends C0JW implements InterfaceC89574Fu {
    public final Integer A00;
    public final String A01;

    @NeverInline
    public C2Z4(String str, Integer num) {
        C24750yX.A0G(num, 2);
        this.A01 = str;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2Z4) {
                C2Z4 c2z4 = (C2Z4) obj;
                if (!C24750yX.areEqual(this.A01, c2z4.A01) || this.A00 != c2z4.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC89574Fu
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A01;
    }

    public int hashCode() {
        int iHashCode = this.A01.hashCode() * 31;
        int iIntValue = this.A00.intValue();
        return iHashCode + (1 != iIntValue ? "AUDIO" : "VIDEO").hashCode() + iIntValue;
    }
}
