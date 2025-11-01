package p000X;

import android.graphics.Typeface;
import android.text.Layout;

/* renamed from: X.J8j */
/* loaded from: classes8.dex */
public final class C40288J8j {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public Typeface A04;
    public Layout.Alignment A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40288J8j) {
                C40288J8j c40288J8j = (C40288J8j) obj;
                if (!C0FU.A00(this.A04, c40288J8j.A04) || this.A03 != c40288J8j.A03 || this.A00 != c40288J8j.A00 || this.A05 != c40288J8j.A05 || this.A02 != c40288J8j.A02 || this.A01 != c40288J8j.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A01((((((this.A03 + 31) * 31) + this.A02) * 31) + this.A01) * 31, this.A00) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A05);
    }
}
