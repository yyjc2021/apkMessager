package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.3ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC83693ub {
    public AbstractC83693ub() {
        throw C0RU.createAndThrow();
    }

    public static C90944Mj A00(Class cls) {
        if (cls == C83703uc.class) {
            return new C90944Mj() { // from class: X.4RD
                public static final long serialVersionUID = 1;

                public static PJa A00(AbstractC38111ku abstractC38111ku, String str, int i) {
                    PJa pJa = new PJa(abstractC38111ku, C57z.A02, C38981mM.A00(str), null, null);
                    pJa._annotated = null;
                    pJa._creatorIndex = i;
                    pJa._injectableValue = null;
                    pJa._fallbackSetter = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return pJa;
                }

                @Override // p000X.AbstractC50874OgB
                public Object A0L(C4MV c4mv, Object[] objArr) {
                    Object obj = objArr[0];
                    C39281nE c39281nE = obj instanceof C39281nE ? (C39281nE) obj : new C39281nE(C38571le.A00, obj, -1, -1, false);
                    Object obj2 = objArr[1];
                    long jA07 = obj2 == null ? 0L : AnonymousClass001.A07(obj2);
                    Object obj3 = objArr[2];
                    long jA072 = obj3 == null ? 0L : AnonymousClass001.A07(obj3);
                    Object obj4 = objArr[3];
                    int iA01 = obj4 == null ? 0 : AnonymousClass001.A01(obj4);
                    Object obj5 = objArr[4];
                    return new C83703uc(c39281nE, iA01, obj5 == null ? 0 : AnonymousClass001.A01(obj5), jA07, jA072);
                }

                @Override // p000X.AbstractC50874OgB
                public boolean A0S() {
                    return true;
                }

                @Override // p000X.AbstractC50874OgB
                public AnonymousClass581[] A0X(C38921mD c38921mD) {
                    AbstractC38111ku abstractC38111kuA0D = AbstractC76803hP.A0D(c38921mD, Integer.TYPE);
                    AbstractC38111ku abstractC38111kuA0D2 = AbstractC76803hP.A0D(c38921mD, Long.TYPE);
                    return new AnonymousClass581[]{A00(AbstractC76803hP.A0D(c38921mD, Object.class), "sourceRef", 0), A00(abstractC38111kuA0D2, "byteOffset", 1), A00(abstractC38111kuA0D2, "charOffset", 2), A00(abstractC38111kuA0D, "lineNr", 3), A00(abstractC38111kuA0D, "columnNr", 4)};
                }
            };
        }
        if (!Collection.class.isAssignableFrom(cls)) {
            if (!Map.class.isAssignableFrom(cls)) {
                return null;
            }
            if (cls == LinkedHashMap.class) {
                return new C5UR() { // from class: X.3ud
                    public static final long serialVersionUID = 2;

                    @Override // p000X.AbstractC50874OgB
                    public Object A0A(C4MV c4mv) {
                        return new LinkedHashMap();
                    }
                };
            }
            if (cls == HashMap.class) {
                return new C5UR() { // from class: X.4O1
                    public static final long serialVersionUID = 2;

                    @Override // p000X.AbstractC50874OgB
                    public Object A0A(C4MV c4mv) {
                        return AnonymousClass001.A0w();
                    }
                };
            }
            if (cls == ConcurrentHashMap.class) {
                return new C5UR() { // from class: X.4RE
                    public static final long serialVersionUID = 2;

                    @Override // p000X.AbstractC50874OgB
                    public Object A0A(C4MV c4mv) {
                        return new ConcurrentHashMap();
                    }
                };
            }
            if (cls == TreeMap.class) {
                return new C5UR() { // from class: X.4RG
                    public static final long serialVersionUID = 2;

                    @Override // p000X.AbstractC50874OgB
                    public Object A0A(C4MV c4mv) {
                        return new TreeMap();
                    }
                };
            }
            if (cls != Collections.emptyMap().getClass()) {
                return null;
            }
            final Map mapEmptyMap = Collections.emptyMap();
            return new C5UR(mapEmptyMap) { // from class: X.4RI
                public static final long serialVersionUID = 2;
                public final Object _value;

                {
                    super(mapEmptyMap.getClass());
                    this._value = mapEmptyMap;
                }

                @Override // p000X.AbstractC50874OgB
                public final Object A0A(C4MV c4mv) {
                    return this._value;
                }
            };
        }
        if (cls == ArrayList.class) {
            return new C5UR() { // from class: X.3uu
                public static final long serialVersionUID = 2;

                @Override // p000X.AbstractC50874OgB
                public Object A0A(C4MV c4mv) {
                    return AnonymousClass001.A0t();
                }
            };
        }
        if (cls == HashSet.class) {
            return new C5UR() { // from class: X.4RJ
                public static final long serialVersionUID = 2;

                @Override // p000X.AbstractC50874OgB
                public Object A0A(C4MV c4mv) {
                    return AnonymousClass001.A0x();
                }
            };
        }
        if (cls == LinkedList.class) {
            return new C5UR() { // from class: X.4RF
                public static final long serialVersionUID = 2;

                @Override // p000X.AbstractC50874OgB
                public Object A0A(C4MV c4mv) {
                    return new LinkedList();
                }
            };
        }
        if (cls == TreeSet.class) {
            return new C5UR() { // from class: X.4RH
                public static final long serialVersionUID = 2;

                @Override // p000X.AbstractC50874OgB
                public Object A0A(C4MV c4mv) {
                    return new TreeSet();
                }
            };
        }
        if (cls == Collections.emptySet().getClass()) {
            final Set setEmptySet = Collections.emptySet();
            return new C5UR(setEmptySet) { // from class: X.4RI
                public static final long serialVersionUID = 2;
                public final Object _value;

                {
                    super(setEmptySet.getClass());
                    this._value = setEmptySet;
                }

                @Override // p000X.AbstractC50874OgB
                public final Object A0A(C4MV c4mv) {
                    return this._value;
                }
            };
        }
        if (cls != Collections.emptyList().getClass()) {
            return null;
        }
        final List listEmptyList = Collections.emptyList();
        return new C5UR(listEmptyList) { // from class: X.4RI
            public static final long serialVersionUID = 2;
            public final Object _value;

            {
                super(listEmptyList.getClass());
                this._value = listEmptyList;
            }

            @Override // p000X.AbstractC50874OgB
            public final Object A0A(C4MV c4mv) {
                return this._value;
            }
        };
    }
}
