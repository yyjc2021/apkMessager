package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4QK */
/* loaded from: classes3.dex */
public final class C4QK extends C0JW {
    public final String A00;
    public final String A01;

    @NeverInline
    public C4QK(String str, String str2) {
        C18P.A1I(str, str2);
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4QK) {
                C4QK c4qk = (C4QK) obj;
                if (!C24750yX.areEqual(this.A01, c4qk.A01) || !C24750yX.areEqual(this.A00, c4qk.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0y("LocalCallIdChangedState(originalLocalCallId=", this.A01, ", newLocalCallId=", this.A00, ')');
    }
}
