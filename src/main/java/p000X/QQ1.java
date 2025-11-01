package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class QQ1 {
    public static final Pattern A06 = Pattern.compile("^([1-9][0-9]*)-([a-z]+(?:_[A-Z]+)?)-([1-9][0-9]*)-([0-9a-f]+)\\.langpack$");
    public int A00;
    public long A01;
    public File A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                QQ1 qq1 = (QQ1) obj;
                if (this.A00 != qq1.A00 || this.A01 != qq1.A01 || !C24750yX.areEqual(this.A02, qq1.A02) || !C24750yX.areEqual(this.A04, qq1.A04) || !C24750yX.areEqual(this.A05, qq1.A05) || !C24750yX.areEqual(this.A03, qq1.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, Integer.valueOf(this.A00), this.A04, this.A05, this.A03, Long.valueOf(this.A01)});
    }
}
