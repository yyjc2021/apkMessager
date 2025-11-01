package com.google.common.base;

import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class CharMatcher implements Predicate {

    /* loaded from: classes4.dex */
    public final class And extends CharMatcher {
        public CharMatcher first;
        public CharMatcher second;

        @Override // com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object character) {
            return matches(((Character) character).charValue());
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.first.matches(c) && this.second.matches(c);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CharMatcher.and(");
            sbA0k.append(this.first);
            AnonymousClass001.A1G(sbA0k);
            sbA0k.append(this.second);
            return AnonymousClass001.A0e(")", sbA0k);
        }
    }

    /* loaded from: classes4.dex */
    public final class AnyOf extends CharMatcher {
        public char[] chars;

        @Override // com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object character) {
            return matches(((Character) character).charValue());
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return Arrays.binarySearch(this.chars, c) >= 0;
        }

        public String toString() {
            StringBuilder sbA0o = AnonymousClass001.A0o("CharMatcher.anyOf(\"");
            for (char c : this.chars) {
                sbA0o.append(CharMatcher.showCharacter(c));
            }
            return AnonymousClass001.A0e("\")", sbA0o);
        }
    }

    /* loaded from: classes4.dex */
    public final class Ascii extends NamedFastMatcher {
        public static final CharMatcher INSTANCE = new Ascii();

        public Ascii() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c <= '\u007f';
        }
    }

    /* loaded from: classes3.dex */
    public abstract class FastMatcher extends CharMatcher {
        @Override // com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object character) {
            return matches(((Character) character).charValue());
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher negate() {
            NegatedFastMatcher negatedFastMatcher = new NegatedFastMatcher();
            negatedFastMatcher.original = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return negatedFastMatcher;
        }
    }

    /* loaded from: classes3.dex */
    public final class InRange extends FastMatcher {
        public char endInclusive;
        public char startInclusive;

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.startInclusive <= c && c <= this.endInclusive;
        }

        public String toString() {
            return AbstractC10760Rg.A12("CharMatcher.inRange('", CharMatcher.showCharacter(this.startInclusive), "', '", CharMatcher.showCharacter(this.endInclusive), "')");
        }
    }

    /* renamed from: com.google.common.base.CharMatcher$Is */
    /* loaded from: classes2.dex */
    public final class C0397Is extends FastMatcher {
        public final char match;

        public C0397Is(char match) {
            this.match = match;
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher other) {
            return other.matches(this.match) ? this : None.INSTANCE;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c == this.match;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            char c = this.match;
            IsNot isNot = new IsNot();
            isNot.match = c;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return isNot;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo404or(CharMatcher other) {
            return other.matches(this.match) ? other : super.mo404or(other);
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence sequence, char replacement) {
            return sequence.toString().replace(this.match, '.');
        }

        public String toString() {
            return AbstractC10760Rg.A0k("CharMatcher.is('", CharMatcher.showCharacter(this.match), "')");
        }
    }

    public final class IsEither extends FastMatcher {
        public char match1;
        public char match2;

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c == this.match1 || c == this.match2;
        }

        public String toString() {
            return AbstractC10760Rg.A0x(AbstractC93724aA.A00(617), CharMatcher.showCharacter(this.match1), CharMatcher.showCharacter(this.match2), "\")");
        }
    }

    /* loaded from: classes4.dex */
    public final class IsNot extends FastMatcher {
        public char match;

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher other) {
            return other.matches(this.match) ? super.and(other) : other;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c != this.match;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return new C0397Is(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo404or(CharMatcher other) {
            return other.matches(this.match) ? Any.INSTANCE : this;
        }

        public String toString() {
            return AbstractC10760Rg.A0k("CharMatcher.isNot('", CharMatcher.showCharacter(this.match), "')");
        }
    }

    /* loaded from: classes4.dex */
    public final class JavaIsoControl extends NamedFastMatcher {
        public static final CharMatcher INSTANCE = new JavaIsoControl();

        public JavaIsoControl() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            if (c > 31) {
                return c >= '\u007f' && c <= '\u009f';
            }
            return true;
        }
    }

    /* loaded from: classes3.dex */
    public abstract class NamedFastMatcher extends FastMatcher {
        public final String description;

        public NamedFastMatcher(String description) {
            this.description = description;
        }

        public final String toString() {
            return this.description;
        }
    }

    public class Negated extends CharMatcher {
        public CharMatcher original;

        @Override // com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object character) {
            return matches(((Character) character).charValue());
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return !this.original.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence sequence) {
            return this.original.matchesNoneOf(sequence);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence sequence) {
            return this.original.matchesAllOf(sequence);
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return this.original;
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.original);
            return AnonymousClass001.A0e(".negate()", sbA0k);
        }
    }

    /* loaded from: classes4.dex */
    public class NegatedFastMatcher extends Negated {
    }

    /* renamed from: com.google.common.base.CharMatcher$Or */
    public final class C0398Or extends CharMatcher {
        public CharMatcher first;
        public CharMatcher second;

        @Override // com.google.common.base.Predicate
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Object character) {
            return matches(((Character) character).charValue());
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.first.matches(c) || this.second.matches(c);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("CharMatcher.or(");
            AbstractC50864Ofz.A1T(sbA0k, this.first);
            return AbstractC50864Ofz.A15(this.second, sbA0k);
        }
    }

    /* loaded from: classes2.dex */
    public final class Whitespace extends NamedFastMatcher {
        public static final int SHIFT = Integer.numberOfLeadingZeros(31);
        public static final CharMatcher INSTANCE = new Whitespace();

        public Whitespace() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001\u202f\u00a0\f\u2009\u3000\u2004\u3000\u3000\u2028\n\u2007\u3000".charAt(('\ubf0a' * c) >>> SHIFT) == c;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharMatcher anyOf(CharSequence charSequence) {
        IsEither isEither;
        int length = charSequence.length();
        if (length == 0) {
            return None.INSTANCE;
        }
        if (length == 1) {
            return new C0397Is(charSequence.charAt(0));
        }
        if (length != 2) {
            AnyOf anyOf = new AnyOf();
            char[] charArray = charSequence.toString().toCharArray();
            anyOf.chars = charArray;
            Arrays.sort(charArray);
            isEither = anyOf;
        } else {
            char cCharAt = charSequence.charAt(0);
            char cCharAt2 = charSequence.charAt(1);
            IsEither isEither2 = new IsEither();
            isEither2.match1 = cCharAt;
            isEither2.match2 = cCharAt2;
            isEither = isEither2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return isEither;
    }

    public static String showCharacter(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = AnonymousClass000.A00(272).charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public CharMatcher and(CharMatcher other) {
        And and = new And();
        and.first = this;
        Preconditions.checkNotNull(other);
        and.second = other;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return and;
    }

    public int indexIn(CharSequence sequence) {
        return indexIn(sequence, 0);
    }

    public abstract boolean matches(char c);

    public boolean matchesAllOf(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (!matches(sequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesNoneOf(CharSequence sequence) {
        return indexIn(sequence) == -1;
    }

    public CharMatcher negate() {
        Negated negated = new Negated();
        negated.original = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return negated;
    }

    /* renamed from: or */
    public CharMatcher mo404or(CharMatcher other) {
        C0398Or c0398Or = new C0398Or();
        c0398Or.first = this;
        Preconditions.checkNotNull(other);
        c0398Or.second = other;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0398Or;
    }

    public String removeFrom(CharSequence sequence) {
        String string = sequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i = 1;
        while (true) {
            iIndexIn++;
            if (iIndexIn == charArray.length) {
                return AbstractC76803hP.A0J(charArray, 0, iIndexIn - i);
            }
            if (matches(charArray[iIndexIn])) {
                i++;
            } else {
                charArray[iIndexIn - i] = charArray[iIndexIn];
            }
        }
    }

    public String replaceFrom(CharSequence sequence, char replacement) {
        String string = sequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        while (true) {
            charArray[iIndexIn] = '.';
            do {
                iIndexIn++;
                if (iIndexIn >= charArray.length) {
                    return new String(charArray);
                }
            } while (!matches(charArray[iIndexIn]));
        }
    }

    public String trimFrom(CharSequence sequence) {
        int length = sequence.length();
        int i = 0;
        while (i < length && matches(sequence.charAt(i))) {
            i++;
        }
        do {
            length--;
            if (length <= i) {
                break;
            }
        } while (matches(sequence.charAt(length)));
        return sequence.subSequence(i, length + 1).toString();
    }

    /* loaded from: classes2.dex */
    public final class Any extends NamedFastMatcher {
        public static final CharMatcher INSTANCE = new Any();

        public Any() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher other) {
            Preconditions.checkNotNull(other);
            return other;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence sequence) {
            return sequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence sequence) {
            Preconditions.checkNotNull(sequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return None.INSTANCE;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo404or(CharMatcher other) {
            Preconditions.checkNotNull(other);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public String removeFrom(CharSequence sequence) {
            Preconditions.checkNotNull(sequence);
            return "";
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence sequence, char replacement) {
            char[] cArr = new char[sequence.length()];
            Arrays.fill(cArr, '.');
            return new String(cArr);
        }

        @Override // com.google.common.base.CharMatcher
        public String trimFrom(CharSequence sequence) {
            Preconditions.checkNotNull(sequence);
            return "";
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence sequence, int start) {
            int length = sequence.length();
            Preconditions.checkPositionIndex(start, length);
            if (start == length) {
                return -1;
            }
            return start;
        }
    }

    /* loaded from: classes2.dex */
    public final class None extends NamedFastMatcher {
        public static final CharMatcher INSTANCE = new None();

        public None() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        public CharMatcher and(CharMatcher other) {
            Preconditions.checkNotNull(other);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence sequence) {
            Preconditions.checkNotNull(sequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence sequence) {
            Preconditions.checkNotNull(sequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public CharMatcher negate() {
            return Any.INSTANCE;
        }

        @Override // com.google.common.base.CharMatcher
        /* renamed from: or */
        public CharMatcher mo404or(CharMatcher other) {
            Preconditions.checkNotNull(other);
            return other;
        }

        @Override // com.google.common.base.CharMatcher
        public String removeFrom(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public String replaceFrom(CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public String trimFrom(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(CharSequence sequence, int start) {
            Preconditions.checkPositionIndex(start, sequence.length());
            return -1;
        }
    }

    public int indexIn(CharSequence sequence, int start) {
        int length = sequence.length();
        if (start < 0 || start > length) {
            Preconditions.checkPositionIndex(start, length);
        }
        while (start < length) {
            if (!matches(sequence.charAt(start))) {
                start++;
            } else {
                return start;
            }
        }
        return -1;
    }
}
