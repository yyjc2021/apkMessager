package com.google.common.base;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;

/* loaded from: classes2.dex */
public abstract class Predicates {

    public class AndPredicate implements Predicate, Serializable {
        public static final long serialVersionUID = 0;
        public final List components;

        public AndPredicate(List components) {
            this.components = components;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (!((Predicate) this.components.get(i)).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof AndPredicate) {
                return this.components.equals(((AndPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            List list = this.components;
            StringBuilder sbA0o = AnonymousClass001.A0o("Predicates.");
            sbA0o.append("and");
            sbA0o.append('(');
            boolean z = true;
            for (Object obj : list) {
                if (!z) {
                    sbA0o.append(',');
                }
                sbA0o.append(obj);
                z = false;
            }
            return C18P.A0o(sbA0o);
        }
    }

    public class CompositionPredicate implements Predicate, Serializable {
        public static final long serialVersionUID = 0;

        /* renamed from: f */
        public final Function f3842f;

        /* renamed from: p */
        public final Predicate f3843p;

        public CompositionPredicate(Predicate p, Function f) {
            this.f3843p = p;
            this.f3842f = f;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object a) {
            return this.f3843p.apply(this.f3842f.apply(a));
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (!(obj instanceof CompositionPredicate)) {
                return false;
            }
            CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
            return this.f3842f.equals(compositionPredicate.f3842f) && this.f3843p.equals(compositionPredicate.f3843p);
        }

        public int hashCode() {
            return this.f3842f.hashCode() ^ this.f3843p.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this.f3843p);
            sbA0k.append("(");
            sbA0k.append(this.f3842f);
            return AnonymousClass001.A0e(")", sbA0k);
        }
    }

    /* loaded from: classes10.dex */
    public class InPredicate implements Predicate, Serializable {
        public static final long serialVersionUID = 0;
        public Collection target;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object t) {
            try {
                return this.target.contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof InPredicate) {
                return this.target.equals(((InPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Predicates.in(");
            return AbstractC50864Ofz.A15(this.target, sbA0k);
        }
    }

    /* loaded from: classes4.dex */
    public class InstanceOfPredicate implements Predicate, Serializable {
        public static final long serialVersionUID = 0;
        public final Class clazz;

        public InstanceOfPredicate(Class clazz) {
            this.clazz = clazz;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object o) {
            return this.clazz.isInstance(o);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.clazz == ((InstanceOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            return AbstractC10760Rg.A0k("Predicates.instanceOf(", this.clazz.getName(), ")");
        }
    }

    /* loaded from: classes5.dex */
    public class IsEqualToPredicate implements Predicate, Serializable {
        public static final long serialVersionUID = 0;
        public final Object target;

        public IsEqualToPredicate(Object target) {
            this.target = target;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object o) {
            return this.target.equals(o);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.target.equals(((IsEqualToPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Predicates.equalTo(");
            sbA0k.append(this.target);
            return AnonymousClass001.A0e(")", sbA0k);
        }
    }

    /* loaded from: classes5.dex */
    public class NotPredicate implements Predicate, Serializable {
        public static final long serialVersionUID = 0;
        public final Predicate predicate;

        public NotPredicate(Predicate predicate) {
            this.predicate = predicate;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object t) {
            return !this.predicate.apply(t);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof NotPredicate) {
                return this.predicate.equals(((NotPredicate) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return this.predicate.hashCode() ^ (-1);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Predicates.not(");
            sbA0k.append(this.predicate);
            return AnonymousClass001.A0e(")", sbA0k);
        }
    }

    public abstract class ObjectPredicate extends Enum implements Predicate {
        public static final /* synthetic */ ObjectPredicate[] $VALUES;
        public static final ObjectPredicate ALWAYS_FALSE;
        public static final ObjectPredicate ALWAYS_TRUE;
        public static final ObjectPredicate IS_NULL;
        public static final ObjectPredicate NOT_NULL;

        static {
            final String str = "ALWAYS_TRUE";
            final int i = 0;
            ObjectPredicate objectPredicate = new ObjectPredicate(str, i, i) { // from class: X.2sE

                /* renamed from: $t */
                public final int f164$t;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str2;
                    int i2;
                    this.f164$t = i;
                    switch (i) {
                        case 0:
                            str2 = "ALWAYS_TRUE";
                            i2 = 0;
                            break;
                        case 1:
                            str2 = "ALWAYS_FALSE";
                            i2 = 1;
                            break;
                        case 2:
                            str2 = "IS_NULL";
                            i2 = 2;
                            break;
                        default:
                            str2 = "NOT_NULL";
                            i2 = 3;
                            break;
                    }
                    super(str2, i2);
                }

                @Override // com.google.common.base.Predicate
                public boolean apply(Object o) {
                    switch (this.f164$t) {
                        case 0:
                            return true;
                        case 1:
                            return false;
                        case 2:
                            return o == null;
                        default:
                            return o != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    switch (this.f164$t) {
                        case 0:
                            return "Predicates.alwaysTrue()";
                        case 1:
                            return "Predicates.alwaysFalse()";
                        case 2:
                            return "Predicates.isNull()";
                        default:
                            return "Predicates.notNull()";
                    }
                }
            };
            ALWAYS_TRUE = objectPredicate;
            final String str2 = "ALWAYS_FALSE";
            final int i2 = 1;
            ObjectPredicate objectPredicate2 = new ObjectPredicate(str2, i2, i2) { // from class: X.2sE

                /* renamed from: $t */
                public final int f164$t;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str22;
                    int i22;
                    this.f164$t = i2;
                    switch (i2) {
                        case 0:
                            str22 = "ALWAYS_TRUE";
                            i22 = 0;
                            break;
                        case 1:
                            str22 = "ALWAYS_FALSE";
                            i22 = 1;
                            break;
                        case 2:
                            str22 = "IS_NULL";
                            i22 = 2;
                            break;
                        default:
                            str22 = "NOT_NULL";
                            i22 = 3;
                            break;
                    }
                    super(str22, i22);
                }

                @Override // com.google.common.base.Predicate
                public boolean apply(Object o) {
                    switch (this.f164$t) {
                        case 0:
                            return true;
                        case 1:
                            return false;
                        case 2:
                            return o == null;
                        default:
                            return o != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    switch (this.f164$t) {
                        case 0:
                            return "Predicates.alwaysTrue()";
                        case 1:
                            return "Predicates.alwaysFalse()";
                        case 2:
                            return "Predicates.isNull()";
                        default:
                            return "Predicates.notNull()";
                    }
                }
            };
            ALWAYS_FALSE = objectPredicate2;
            final String str3 = "IS_NULL";
            final int i3 = 2;
            ObjectPredicate objectPredicate3 = new ObjectPredicate(str3, i3, i3) { // from class: X.2sE

                /* renamed from: $t */
                public final int f164$t;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str22;
                    int i22;
                    this.f164$t = i3;
                    switch (i3) {
                        case 0:
                            str22 = "ALWAYS_TRUE";
                            i22 = 0;
                            break;
                        case 1:
                            str22 = "ALWAYS_FALSE";
                            i22 = 1;
                            break;
                        case 2:
                            str22 = "IS_NULL";
                            i22 = 2;
                            break;
                        default:
                            str22 = "NOT_NULL";
                            i22 = 3;
                            break;
                    }
                    super(str22, i22);
                }

                @Override // com.google.common.base.Predicate
                public boolean apply(Object o) {
                    switch (this.f164$t) {
                        case 0:
                            return true;
                        case 1:
                            return false;
                        case 2:
                            return o == null;
                        default:
                            return o != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    switch (this.f164$t) {
                        case 0:
                            return "Predicates.alwaysTrue()";
                        case 1:
                            return "Predicates.alwaysFalse()";
                        case 2:
                            return "Predicates.isNull()";
                        default:
                            return "Predicates.notNull()";
                    }
                }
            };
            IS_NULL = objectPredicate3;
            final String str4 = "NOT_NULL";
            final int i4 = 3;
            ObjectPredicate objectPredicate4 = new ObjectPredicate(str4, i4, i4) { // from class: X.2sE

                /* renamed from: $t */
                public final int f164$t;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    String str22;
                    int i22;
                    this.f164$t = i4;
                    switch (i4) {
                        case 0:
                            str22 = "ALWAYS_TRUE";
                            i22 = 0;
                            break;
                        case 1:
                            str22 = "ALWAYS_FALSE";
                            i22 = 1;
                            break;
                        case 2:
                            str22 = "IS_NULL";
                            i22 = 2;
                            break;
                        default:
                            str22 = "NOT_NULL";
                            i22 = 3;
                            break;
                    }
                    super(str22, i22);
                }

                @Override // com.google.common.base.Predicate
                public boolean apply(Object o) {
                    switch (this.f164$t) {
                        case 0:
                            return true;
                        case 1:
                            return false;
                        case 2:
                            return o == null;
                        default:
                            return o != null;
                    }
                }

                @Override // java.lang.Enum
                public String toString() {
                    switch (this.f164$t) {
                        case 0:
                            return "Predicates.alwaysTrue()";
                        case 1:
                            return "Predicates.alwaysFalse()";
                        case 2:
                            return "Predicates.isNull()";
                        default:
                            return "Predicates.notNull()";
                    }
                }
            };
            NOT_NULL = objectPredicate4;
            $VALUES = new ObjectPredicate[]{objectPredicate, objectPredicate2, objectPredicate3, objectPredicate4};
        }

        public ObjectPredicate(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }
    }

    @NeverInline
    public static Predicate and(Predicate first, Predicate second) {
        if (first == null) {
            Preconditions.checkNotNull(first);
        } else {
            if (second != null) {
                return new AndPredicate(Arrays.asList(first, second));
            }
            Preconditions.checkNotNull(second);
        }
        throw C0RU.createAndThrow();
    }
}
