package p000X;

import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.1mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39061mU implements C4GF, Serializable {
    public static final long serialVersionUID = 1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C90954Ml A00(C38921mD c38921mD, AbstractC38111ku abstractC38111ku) {
        ?? A0t;
        C3BC c3bc;
        Class clsA0I;
        C38421lP c38421lPA0F = c38921mD.A0F(abstractC38111ku);
        C38381lL c38381lL = c38421lPA0F.A07;
        List<C3K1> list = C38381lL.A00(c38381lL).A01;
        if (list.isEmpty()) {
            A0t = Collections.emptyList();
        } else {
            A0t = AnonymousClass001.A0t();
            for (C3K1 c3k1 : list) {
                EnumC1085057r enumC1085057rA06 = c38421lPA0F.A04.A06(c3k1);
                if (enumC1085057rA06 != EnumC1085057r.DISABLED) {
                    C3BC c3bc2 = new C3BC();
                    c3bc2.A00 = c3k1;
                    c3bc2.A01 = enumC1085057rA06;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0t.add(c3bc2);
                }
            }
        }
        Iterator it = A0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                c3bc = null;
                break;
            }
            c3bc = (C3BC) it.next();
            C1084857o c1084857o = (C1084857o) c3bc.A00;
            if (c1084857o._constructor.getParameterCount() == 1 && String.class == c1084857o.A0I(0)) {
                break;
            }
        }
        if (c3bc == null || c3bc.A01 == null) {
            List<C1084557k> list2 = C38381lL.A00(c38381lL).A02;
            if (!list2.isEmpty()) {
                ?? EmptyList = 0;
                for (C1084557k c1084557k : list2) {
                    Method method = c1084557k.A00;
                    if (c38421lPA0F.A05._class.isAssignableFrom(method.getReturnType())) {
                        EnumC1085057r enumC1085057rA062 = c38421lPA0F.A04.A06(c1084557k);
                        if (enumC1085057rA062 == null) {
                            String name = method.getName();
                            if (("valueOf".equals(name) && c1084557k.A0F() == 1) || ("fromString".equals(name) && c1084557k.A0F() == 1 && ((clsA0I = c1084557k.A0I(0)) == String.class || CharSequence.class.isAssignableFrom(clsA0I)))) {
                                C3BC c3bc3 = new C3BC();
                                c3bc3.A00 = c1084557k;
                                c3bc3.A01 = enumC1085057rA062;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                EmptyList = C18O.A0q(EmptyList);
                                EmptyList.add(c3bc3);
                            }
                        } else if (enumC1085057rA062 != EnumC1085057r.DISABLED) {
                            C3BC c3bc32 = new C3BC();
                            c3bc32.A00 = c1084557k;
                            c3bc32.A01 = enumC1085057rA062;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            EmptyList = C18O.A0q(EmptyList);
                            EmptyList.add(c3bc32);
                        }
                    }
                }
                if (EmptyList == 0) {
                    EmptyList = Collections.emptyList();
                }
                EmptyList.removeIf(new C74223al(0));
                AbstractC65042x3 abstractC65042x3 = null;
                for (C3BC c3bc4 : EmptyList) {
                    if (c3bc4.A01 != null) {
                        C3K1 c3k12 = c3bc4.A00;
                        if (abstractC65042x3 != null) {
                            throw AbstractC10760Rg.A04("Multiple suitable annotated Creator factory methods to be used as the Key deserializer for type ", C38991mN.A06(((C1084557k) c3k12).A00.getDeclaringClass()));
                        }
                        abstractC65042x3 = (AbstractC65042x3) c3k12;
                    }
                }
                if (abstractC65042x3 != null) {
                    return A01(c38921mD, abstractC65042x3);
                }
                if (c3bc == null) {
                    if (EmptyList.isEmpty()) {
                        return null;
                    }
                    c3bc = (C3BC) EmptyList.get(0);
                }
            }
        }
        return A01(c38921mD, (AbstractC65042x3) c3bc.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C90954Ml A01(C38921mD c38921mD, AbstractC65042x3 abstractC65042x3) {
        C36l c36l;
        if (abstractC65042x3 instanceof C1084857o) {
            Constructor constructor = ((C1084857o) abstractC65042x3)._constructor;
            if (c38921mD.A07()) {
                C38991mN.A0J(constructor, c38921mD.A09(EnumC38841m5.A0L));
            }
            C36k c36k = new C36k(null, constructor.getDeclaringClass(), -1);
            c36k._ctor = constructor;
            c36l = c36k;
        } else {
            Method method = ((C1084557k) abstractC65042x3).A00;
            if (c38921mD.A07()) {
                C38991mN.A0J(method, c38921mD.A09(EnumC38841m5.A0L));
            }
            C36l c36l2 = new C36l(null, method.getDeclaringClass(), -1);
            c36l2._factoryMethod = method;
            c36l = c36l2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c36l;
    }

    @Override // p000X.C4GF
    public AbstractC83613uS AUN(AbstractC38111ku abstractC38111ku) {
        int i;
        FromStringDeserializer fromStringDeserializerA01;
        int i2;
        Class clsA02 = abstractC38111ku._class;
        if (clsA02.isPrimitive()) {
            clsA02 = C38991mN.A02(clsA02);
        }
        if (clsA02 == String.class) {
            return C83783un.A01;
        }
        if (clsA02 == Object.class) {
            return C83783un.A00;
        }
        if (clsA02 == CharSequence.class || clsA02 == Serializable.class) {
            return new C83783un(null, clsA02, -1);
        }
        if (clsA02 == UUID.class) {
            i = 12;
        } else if (clsA02 == Integer.class) {
            i = 5;
        } else if (clsA02 == Long.class) {
            i = 6;
        } else if (clsA02 == Date.class) {
            i = 10;
        } else if (clsA02 == Calendar.class) {
            i = 11;
        } else if (clsA02 == Boolean.class) {
            i = 1;
        } else if (clsA02 == Byte.class) {
            i = 2;
        } else if (clsA02 == Character.class) {
            i = 4;
        } else if (clsA02 == Short.class) {
            i = 3;
        } else if (clsA02 == Float.class) {
            i = 7;
        } else if (clsA02 == Double.class) {
            i = 8;
        } else if (clsA02 == URI.class) {
            i = 13;
        } else if (clsA02 == URL.class) {
            i = 14;
        } else {
            if (clsA02 != Class.class) {
                if (clsA02 == Locale.class) {
                    fromStringDeserializerA01 = FromStringDeserializer.A01(Locale.class);
                    i2 = 9;
                } else if (clsA02 == Currency.class) {
                    fromStringDeserializerA01 = FromStringDeserializer.A01(Currency.class);
                    i2 = 16;
                } else {
                    if (clsA02 != byte[].class) {
                        return null;
                    }
                    i = 17;
                }
                return new C90954Ml(fromStringDeserializerA01, clsA02, i2);
            }
            i = 15;
        }
        return new C90954Ml(null, clsA02, i);
    }
}
