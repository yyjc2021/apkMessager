package p000X;

import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: X.Fgn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32989Fgn {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public Drawable A07;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C32989Fgn)) {
            return false;
        }
        C32989Fgn c32989Fgn = (C32989Fgn) obj;
        return C24750yX.areEqual(this.A07, c32989Fgn.A07) && this.A02 == c32989Fgn.A02 && this.A03 == c32989Fgn.A03 && this.A00 == c32989Fgn.A00 && this.A04 == c32989Fgn.A04 && this.A06 == c32989Fgn.A06 && this.A05 == c32989Fgn.A05 && this.A01 == c32989Fgn.A01;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A07, Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A00), Integer.valueOf(this.A04), Integer.valueOf(this.A06), Integer.valueOf(this.A05), Integer.valueOf(this.A01)});
    }
}
