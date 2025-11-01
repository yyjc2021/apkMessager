package p000X;

import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.annotations.Comparable;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.3sd */
/* loaded from: classes3.dex */
public final class C82753sd {
    public static final C82753sd A00 = new C82753sd();

    @NeverInline
    public static final C79313mN A00(C41681s6 c41681s6, Exception exc) {
        C24750yX.A0G(exc, 1);
        return exc instanceof C79313mN ? (C79313mN) exc : new C79313mN(c41681s6, null, null, exc);
    }

    public static final void A01(C1GB c1gb, C41681s6 c41681s6, Exception exc) {
        Exception exc2;
        C89744Gn c89744GnA05 = c41681s6.A05();
        C89744Gn c89744Gn = null;
        if (exc instanceof C868242e) {
            C868242e c868242e = (C868242e) exc;
            exc2 = c868242e.original;
            c89744Gn = c868242e.lastHandler;
        } else {
            exc2 = exc;
            if (exc instanceof C79313mN) {
                c89744Gn = ((C79313mN) exc2).lastHandler;
            }
        }
        C79313mN c79313mNA00 = A00(c41681s6, exc2);
        String strValueOf = String.valueOf(c1gb.getSimpleName());
        C24750yX.A0G(strValueOf, 0);
        c79313mNA00.componentNameLayoutStack.add(strValueOf);
        if (c89744Gn == c89744GnA05) {
            c79313mNA00.lastHandler = c89744Gn;
            throw c79313mNA00;
        }
        if (c89744GnA05 instanceof C4MR) {
            ((C4MR) c89744GnA05).A02(c41681s6, c79313mNA00);
            throw C0RU.createAndThrow();
        }
        try {
            C24750yX.A0G(exc2, 1);
            C92444Ty c92444Ty = new C92444Ty();
            c92444Ty.A01 = exc2;
            c92444Ty.A00 = c41681s6;
            A02(c41681s6, c92444Ty);
        } catch (C868242e unused) {
            c79313mNA00.lastHandler = c89744GnA05;
            throw c79313mNA00;
        }
    }

    @NeverInline
    public static final void A02(C41681s6 c41681s6, C92444Ty c92444Ty) {
        C24750yX.A0I(c41681s6, c92444Ty);
        c41681s6.A05().A00(c92444Ty);
    }

    public static final void A03(C41681s6 c41681s6, Exception exc) {
        C92444Ty c92444Ty;
        C24750yX.A0G(c41681s6, 0);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        try {
            if (zBc3) {
                try {
                    try {
                        ComponentsSystrace.A01("handleError");
                    } catch (C868242e unused) {
                        throw A00(c41681s6, exc);
                    }
                } catch (Exception e) {
                    throw A00(c41681s6, e);
                }
            }
            if (c41681s6.A02 != null) {
                C79313mN c79313mNA00 = A00(c41681s6, exc);
                Iterator it = C1GB.generateHierarchy(c41681s6.A0O()).iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C24750yX.A0F(strA0h);
                    C24750yX.A0G(strA0h, 0);
                    c79313mNA00.componentNameLayoutStack.add(strA0h);
                }
                C24750yX.A0G(c79313mNA00, 1);
                c92444Ty = new C92444Ty();
                c92444Ty.A01 = c79313mNA00;
            } else {
                c92444Ty = new C92444Ty();
                c92444Ty.A01 = exc;
            }
            c92444Ty.A00 = c41681s6;
            A02(c41681s6, c92444Ty);
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    public static final void A04(Exception exc) throws Exception {
        C24750yX.A0G(exc, 0);
        if (exc instanceof C868242e) {
            A04(((C868242e) exc).original);
            throw null;
        }
        if (!(exc instanceof RuntimeException)) {
            throw new RuntimeException(exc);
        }
        throw exc;
    }

    public static final boolean A05(C1GB c1gb, C1GB c1gb2, boolean z) {
        if (c1gb == c1gb2) {
            return true;
        }
        if (c1gb == null || c1gb2 == null) {
            return false;
        }
        return ((c1gb instanceof AbstractC63432tz) && (c1gb2 instanceof AbstractC63432tz)) ? ((AbstractC63432tz) c1gb).A0i(c1gb2, z) : c1gb.isEquivalentTo(c1gb2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0128, code lost:
    
        if (r1 != null) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x016e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x016f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x016f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x016f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A06(Object obj, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        boolean zA01;
        String str;
        int iCompare;
        Class<?> cls = obj.getClass();
        if (!C24750yX.areEqual(cls, obj2.getClass())) {
            throw AnonymousClass001.A0L("The input is invalid.");
        }
        Field[] declaredFields = cls.getDeclaredFields();
        C24750yX.A0C(declaredFields);
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(Comparable.class)) {
                Class<?> type = field.getType();
                try {
                    field.setAccessible(true);
                    Object obj3 = field.get(obj);
                    Object obj4 = field.get(obj2);
                    field.setAccessible(false);
                    C82753sd c82753sd = A00;
                    if (type != null) {
                        try {
                            Comparable comparable = (Comparable) field.getAnnotation(Comparable.class);
                            if (comparable != null) {
                                int iType = comparable.type();
                                switch (iType) {
                                    case 0:
                                        str = "null cannot be cast to non-null type kotlin.Float";
                                        if (obj3 == null) {
                                            C24750yX.A0K(obj3, str);
                                            break;
                                        } else {
                                            float fFloatValue = ((Number) obj3).floatValue();
                                            if (obj4 == null) {
                                                C24750yX.A0K(obj4, str);
                                                break;
                                            } else {
                                                iCompare = Float.compare(fFloatValue, ((Number) obj4).floatValue());
                                                if (iCompare == 0) {
                                                    return false;
                                                }
                                                break;
                                            }
                                        }
                                    case 1:
                                        str = "null cannot be cast to non-null type kotlin.Double";
                                        if (obj3 == null) {
                                            C24750yX.A0K(obj3, str);
                                            break;
                                        } else {
                                            double dDoubleValue = ((Number) obj3).doubleValue();
                                            if (obj4 == null) {
                                                C24750yX.A0K(obj4, str);
                                                break;
                                            } else {
                                                iCompare = Double.compare(dDoubleValue, ((Number) obj4).doubleValue());
                                                if (iCompare == 0) {
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Class<?> componentType = type.getComponentType();
                                        if (componentType == null) {
                                            throw AnonymousClass002.A05(type, "Expected 'classType' to be a class of an array type. Found ", AnonymousClass001.A0k());
                                        }
                                        zA01 = Byte.TYPE.isAssignableFrom(componentType) ? Arrays.equals((byte[]) obj3, (byte[]) obj4) : Short.TYPE.isAssignableFrom(componentType) ? Arrays.equals((short[]) obj3, (short[]) obj4) : Character.TYPE.isAssignableFrom(componentType) ? Arrays.equals((char[]) obj3, (char[]) obj4) : Integer.TYPE.isAssignableFrom(componentType) ? Arrays.equals((int[]) obj3, (int[]) obj4) : Long.TYPE.isAssignableFrom(componentType) ? Arrays.equals((long[]) obj3, (long[]) obj4) : Float.TYPE.isAssignableFrom(componentType) ? Arrays.equals((float[]) obj3, (float[]) obj4) : Double.TYPE.isAssignableFrom(componentType) ? Arrays.equals((double[]) obj3, (double[]) obj4) : Boolean.TYPE.isAssignableFrom(componentType) ? Arrays.equals((boolean[]) obj3, (boolean[]) obj4) : Arrays.equals((Object[]) obj3, (Object[]) obj4);
                                        if (zA01) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3:
                                        zA01 = C24750yX.areEqual(obj3, obj4);
                                        if (zA01) {
                                        }
                                        break;
                                    case 4:
                                        C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.litho.drawable.ComparableDrawable");
                                        C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.litho.drawable.ComparableDrawable");
                                        zA01 = ((C4E4) obj3).isEquivalentTo((C4E4) obj4);
                                        if (zA01) {
                                        }
                                        break;
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                        zA01 = c82753sd.A07((Collection) obj3, (Collection) obj4, iType - 5);
                                        if (zA01) {
                                        }
                                        break;
                                    case 10:
                                        if (obj3 != null) {
                                            zA01 = ((C1GB) obj3).isEquivalentTo((C1GB) obj4);
                                            if (zA01) {
                                            }
                                        }
                                        if (obj4 == null) {
                                            return false;
                                        }
                                        break;
                                        break;
                                    case 11:
                                    case 12:
                                        if (obj3 != null) {
                                            zA01 = ((C89744Gn) obj3).isEquivalentTo((C89744Gn) obj4);
                                            if (zA01) {
                                            }
                                        }
                                        if (obj4 == null) {
                                        }
                                        break;
                                    case 15:
                                        zA01 = C2HV.A01((C4BZ) obj3, (C4BZ) obj4);
                                        if (zA01) {
                                        }
                                        break;
                                }
                            }
                        } catch (IncompatibleClassChangeError | NullPointerException unused) {
                        }
                        return false;
                    }
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(C18M.A00(862), e);
                }
            }
        }
        return true;
    }

    private final boolean A07(Collection collection, Collection collection2, int i) {
        boolean zA07;
        if (i < 1) {
            throw AnonymousClass001.A0L("Level cannot be < 1");
        }
        if (collection != collection2) {
            if (collection != null && collection2 != null && collection.size() == collection2.size()) {
                Iterator it = collection.iterator();
                Iterator it2 = collection2.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    if (i == 1) {
                        Object next = it.next();
                        C24750yX.A0K(next, "null cannot be cast to non-null type com.facebook.litho.Component");
                        zA07 = ((C1GB) next).isEquivalentTo((C1GB) it2.next());
                    } else {
                        zA07 = A07((Collection) it.next(), (Collection) it2.next(), i - 1);
                    }
                    if (!zA07) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
