package p000X;

import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: X.9xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209429xY {
    public final int A00;
    public final Drawable A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C209429xY(Drawable drawable, String str, String str2, int i, boolean z, boolean z2) {
        this.A04 = z;
        this.A03 = str2;
        this.A01 = drawable;
        this.A00 = i;
        this.A05 = z2;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C209429xY)) {
            return false;
        }
        C209429xY c209429xY = (C209429xY) obj;
        return this.A04 == c209429xY.A04 && C24750yX.areEqual(this.A03, c209429xY.A03) && this.A01 == c209429xY.A01 && this.A00 == c209429xY.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A04), this.A03, this.A01, Integer.valueOf(this.A00)});
    }
}
