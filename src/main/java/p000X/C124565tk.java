package p000X;

import java.util.Map;

/* renamed from: X.5tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124565tk extends C0JW {
    public static final C124565tk A03 = new C124565tk(0, 0, C05A.A0E());
    public final int A00;
    public final Map A01;
    public final int A02;

    public C124565tk(int i, int i2, Map map) {
        this.A00 = i;
        this.A02 = i2;
        this.A01 = map;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C124565tk) {
                C124565tk c124565tk = (C124565tk) obj;
                if (this.A00 != c124565tk.A00 || this.A02 != c124565tk.A02 || !C24750yX.areEqual(this.A01, c124565tk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, ((this.A00 * 31) + this.A02) * 31);
    }
}
