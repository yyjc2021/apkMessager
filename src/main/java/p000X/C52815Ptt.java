package p000X;

import java.util.Arrays;

/* renamed from: X.Ptt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52815Ptt {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C52815Ptt c52815Ptt = (C52815Ptt) obj;
                if (this.A00 != c52815Ptt.A00 || !C24750yX.areEqual(this.A01, c52815Ptt.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1a(this.A01, this.A00));
    }
}
