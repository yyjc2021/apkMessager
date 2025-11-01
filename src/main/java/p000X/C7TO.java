package p000X;

import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;

/* renamed from: X.7TO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TO {
    public int A00;
    public String A01;

    public String A00(CharMatcher matcher) {
        Preconditions.checkState(A02());
        int i = this.A00;
        CharMatcher charMatcherNegate = matcher.negate();
        String str = this.A01;
        int iIndexIn = charMatcherNegate.indexIn(str, i);
        this.A00 = iIndexIn;
        return A02() ? str.substring(i, iIndexIn) : str.substring(i);
    }

    public void A01(char c) {
        boolean zA02 = A02();
        Preconditions.checkState(zA02);
        Preconditions.checkState(zA02);
        Preconditions.checkState(AnonymousClass001.A1P(this.A01.charAt(this.A00), c));
        this.A00++;
    }

    public boolean A02() {
        int i = this.A00;
        return i >= 0 && i < this.A01.length();
    }
}
