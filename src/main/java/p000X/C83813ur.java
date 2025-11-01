package p000X;

import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.3ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83813ur {
    public static final CharMatcher A04;
    public static final CharMatcher A05;
    public static final CharMatcher A06;
    public static final CharMatcher A07;
    public ImmutableList A00;
    public String A01;
    public static final CharMatcher A02 = CharMatcher.anyOf(".\u3002\uff0e\uff61");
    public static final Splitter A03 = Splitter.m408on('.');
    public static final Joiner A08 = Joiner.m405on('.');

    static {
        CharMatcher charMatcherAnyOf = CharMatcher.anyOf("-_");
        A04 = charMatcherAnyOf;
        CharMatcher.InRange inRange = new CharMatcher.InRange();
        inRange.startInclusive = '0';
        inRange.endInclusive = '9';
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = inRange;
        CharMatcher.InRange inRange2 = new CharMatcher.InRange();
        inRange2.startInclusive = 'a';
        inRange2.endInclusive = 'z';
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CharMatcher.InRange inRange3 = new CharMatcher.InRange();
        inRange3.startInclusive = 'A';
        inRange3.endInclusive = 'Z';
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CharMatcher charMatcherMo404or = inRange2.mo404or(inRange3);
        A06 = charMatcherMo404or;
        A07 = inRange.mo404or(charMatcherMo404or).mo404or(charMatcherAnyOf);
    }

    public static boolean A00(String part, boolean isFinalPart) {
        int length = part.length();
        if (length >= 1 && length <= 63) {
            if (A07.matchesAllOf(CharMatcher.Ascii.INSTANCE.negate().removeFrom(part))) {
                CharMatcher charMatcher = A04;
                if (!charMatcher.matches(part.charAt(0)) && !charMatcher.matches(part.charAt(length - 1)) && (!isFinalPart || !A05.matches(part.charAt(0)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof C83813ur) {
            return this.A01.equals(((C83813ur) object).A01);
        }
        return false;
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    public String toString() {
        return this.A01;
    }
}
