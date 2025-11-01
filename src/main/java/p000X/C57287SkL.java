package p000X;

import java.util.Arrays;

/* renamed from: X.SkL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57287SkL {
    public int A00;
    public CharSequence A01;

    public boolean equals(Object obj) {
        if (obj instanceof C57287SkL) {
            C57287SkL c57287SkL = (C57287SkL) obj;
            if (this.A00 == c57287SkL.A00) {
                CharSequence charSequence = c57287SkL.A01;
                CharSequence charSequence2 = this.A01;
                String string = charSequence2 != null ? charSequence2.toString() : null;
                String string2 = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    if (string2 == null) {
                        return true;
                    }
                } else if (string.equals(string2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer numValueOf = Integer.valueOf(this.A00);
        CharSequence charSequence = this.A01;
        return Arrays.hashCode(new Object[]{numValueOf, charSequence != null ? charSequence.toString() : null});
    }
}
