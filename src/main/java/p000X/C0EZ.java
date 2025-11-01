package p000X;

import java.util.Map;

/* renamed from: X.0EZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EZ extends C0JW {
    public final String A00;
    public final String A01;
    public final Map A02;
    public final boolean A03;
    public final boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0EZ) {
                C0EZ c0ez = (C0EZ) obj;
                if (!C24750yX.areEqual(this.A01, c0ez.A01) || !C24750yX.areEqual(this.A00, c0ez.A00) || this.A03 != c0ez.A03 || this.A04 != c0ez.A04 || !C24750yX.areEqual(this.A02, c0ez.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A00, this.A01.hashCode() * 31) + (this.A03 ? 1231 : 1237)) * 31) + (this.A04 ? 1231 : 1237)) * 31) + this.A02.hashCode();
    }

    public C0EZ(boolean z, Map map, String str, String str2, boolean z2) {
        this.A01 = str;
        this.A00 = str2;
        this.A03 = z;
        this.A04 = z2;
        this.A02 = map;
    }
}
