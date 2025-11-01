package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.ECH;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Cut implements Comparable, Serializable {
    public static final long serialVersionUID = 0;
    public Comparable endpoint;

    public final class AboveAll extends Cut {
        public static final AboveAll A00 = new AboveAll();
        public static final long serialVersionUID = 0;

        public AboveAll() {
            this.endpoint = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        private Object readResolve() {
            return A00;
        }

        @Override // com.google.common.collect.Cut
        public int A00(Cut o) {
            return o == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        public String toString() {
            return "+\u221e";
        }
    }

    public final class AboveValue extends Cut {
        public static final long serialVersionUID = 0;

        public AboveValue(Comparable endpoint) {
            Preconditions.checkNotNull(endpoint);
            this.endpoint = endpoint;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object that) {
            return super.A00((Cut) that);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.endpoint.hashCode() ^ (-1);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("/");
            sbA0k.append(this.endpoint);
            return AnonymousClass001.A0e("\\", sbA0k);
        }
    }

    public final class BelowAll extends Cut {
        public static final BelowAll A00 = new BelowAll();
        public static final long serialVersionUID = 0;

        public BelowAll() {
            this.endpoint = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        private Object readResolve() {
            return A00;
        }

        @Override // com.google.common.collect.Cut
        public int A00(Cut o) {
            return o == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        public String toString() {
            return "-\u221e";
        }
    }

    public final class BelowValue extends Cut {
        public static final long serialVersionUID = 0;

        public BelowValue(Comparable endpoint) {
            Preconditions.checkNotNull(endpoint);
            this.endpoint = endpoint;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object that) {
            return super.A00((Cut) that);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.endpoint.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("\\");
            sbA0k.append(this.endpoint);
            return AnonymousClass001.A0e("/", sbA0k);
        }
    }

    public int A00(Cut that) {
        if (that == BelowAll.A00) {
            return 1;
        }
        if (that == AboveAll.A00) {
            return -1;
        }
        Comparable comparable = this.endpoint;
        Comparable comparable2 = that.endpoint;
        Range range = Range.A00;
        int iCompareTo = comparable.compareTo(comparable2);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        boolean z = this instanceof AboveValue;
        if (z == (that instanceof AboveValue)) {
            return 0;
        }
        return z ? 1 : -1;
    }

    public Comparable A01() {
        if (this instanceof BelowAll) {
            throw AnonymousClass001.A0P("range unbounded on this side");
        }
        if (this instanceof AboveAll) {
            throw AnonymousClass001.A0P("range unbounded on this side");
        }
        return this.endpoint;
    }

    public Comparable A02() {
        int i;
        if (this instanceof BelowValue) {
            int iA01 = AnonymousClass001.A01(this.endpoint);
            if (iA01 == Integer.MIN_VALUE) {
                return null;
            }
            i = iA01 - 1;
        } else {
            if (this instanceof BelowAll) {
                throw new AssertionError();
            }
            if (this instanceof AboveValue) {
                return this.endpoint;
            }
            i = Integer.MAX_VALUE;
        }
        return Integer.valueOf(i);
    }

    public Comparable A03() {
        int i;
        if (this instanceof BelowValue) {
            return this.endpoint;
        }
        if (this instanceof BelowAll) {
            i = Integer.MIN_VALUE;
        } else {
            if (!(this instanceof AboveValue)) {
                throw new AssertionError();
            }
            int iA01 = AnonymousClass001.A01(this.endpoint);
            if (iA01 == Integer.MAX_VALUE) {
                return null;
            }
            i = iA01 + 1;
        }
        return Integer.valueOf(i);
    }

    public void A04(StringBuilder sb) {
        char c;
        if (this instanceof BelowValue) {
            c = '[';
        } else if (this instanceof BelowAll) {
            sb.append("(-\u221e");
            return;
        } else {
            if (!(this instanceof AboveValue)) {
                throw new AssertionError();
            }
            c = '(';
        }
        sb.append(c);
        sb.append(this.endpoint);
    }

    public void A05(StringBuilder sb) {
        char c;
        if (this instanceof BelowValue) {
            sb.append(this.endpoint);
            c = ')';
        } else {
            if (this instanceof BelowAll) {
                throw new AssertionError();
            }
            if (!(this instanceof AboveValue)) {
                sb.append("+\u221e)");
                return;
            } else {
                sb.append(this.endpoint);
                c = ']';
            }
        }
        sb.append(c);
    }

    public boolean A06(Comparable value) {
        if (this instanceof BelowValue) {
            Comparable comparable = this.endpoint;
            Range range = Range.A00;
            return ECH.A1Z(comparable.compareTo(value));
        }
        if (this instanceof BelowAll) {
            return true;
        }
        if (!(this instanceof AboveValue)) {
            return false;
        }
        Comparable comparable2 = this.endpoint;
        Range range2 = Range.A00;
        return AbstractC93754aD.A1S(comparable2.compareTo(value));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object that) {
        int i = this instanceof BelowAll ? -1 : 1;
        if (that == this) {
            return 0;
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Cut) {
            try {
                if (A00((Cut) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
