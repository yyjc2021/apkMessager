package p000X;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.64i */
/* loaded from: classes4.dex */
public abstract class AbstractC1286364i {
    public static final TypeAdapter A00;
    public static final TypeAdapter A01;
    public static final TypeAdapter A02;
    public static final TypeAdapter A03;
    public static final TypeAdapter A04;
    public static final TypeAdapter A05;
    public static final TypeAdapter A06;
    public static final TypeAdapter A07;
    public static final TypeAdapter A08;
    public static final TypeAdapter A09;
    public static final TypeAdapter A0A;
    public static final TypeAdapter A0B;
    public static final TypeAdapter A0C;
    public static final TypeAdapter A0D;
    public static final TypeAdapter A0E;
    public static final TypeAdapter A0F;
    public static final TypeAdapter A0G;
    public static final TypeAdapter A0H;
    public static final TypeAdapter A0I;
    public static final TypeAdapter A0J;
    public static final TypeAdapter A0K;
    public static final TypeAdapter A0L;
    public static final TypeAdapter A0M;
    public static final TypeAdapter A0N;
    public static final TypeAdapter A0O;
    public static final TypeAdapter A0P;
    public static final InterfaceC55756Ro0 A0Q;
    public static final InterfaceC55756Ro0 A0R;
    public static final InterfaceC55756Ro0 A0S;
    public static final InterfaceC55756Ro0 A0T;
    public static final InterfaceC55756Ro0 A0U;
    public static final InterfaceC55756Ro0 A0V;
    public static final InterfaceC55756Ro0 A0W;
    public static final InterfaceC55756Ro0 A0X;
    public static final InterfaceC55756Ro0 A0Y;
    public static final InterfaceC55756Ro0 A0Z;
    public static final InterfaceC55756Ro0 A0a;
    public static final InterfaceC55756Ro0 A0b;
    public static final InterfaceC55756Ro0 A0c;
    public static final InterfaceC55756Ro0 A0d;
    public static final InterfaceC55756Ro0 A0e;
    public static final InterfaceC55756Ro0 A0f;
    public static final InterfaceC55756Ro0 A0g;
    public static final InterfaceC55756Ro0 A0h;
    public static final InterfaceC55756Ro0 A0i;
    public static final InterfaceC55756Ro0 A0j;
    public static final InterfaceC55756Ro0 A0k;
    public static final InterfaceC55756Ro0 A0l;

    static {
        C1286464j c1286464j = new C1286464j(new C50870Og7(8));
        A0B = c1286464j;
        A0Y = new C50885OgM(c1286464j, Class.class, 0);
        C1286464j c1286464j2 = new C1286464j(new C50870Og7(18));
        A05 = c1286464j2;
        A0T = new C50885OgM(c1286464j2, BitSet.class, 0);
        C50870Og7 c50870Og7 = new C50870Og7(19);
        A06 = c50870Og7;
        A07 = new C50870Og7(20);
        A0U = new C1286564k(c50870Og7, Boolean.TYPE, Boolean.class);
        C50870Og7 c50870Og72 = new C50870Og7(21);
        A08 = c50870Og72;
        A0V = new C1286564k(c50870Og72, Byte.TYPE, Byte.class);
        C50870Og7 c50870Og73 = new C50870Og7(22);
        A0J = c50870Og73;
        A0f = new C1286564k(c50870Og73, Short.TYPE, Short.class);
        C50870Og7 c50870Og74 = new C50870Og7(23);
        A0E = c50870Og74;
        A0c = new C1286564k(c50870Og74, Integer.TYPE, Integer.class);
        C1286464j c1286464j3 = new C1286464j(new C50870Og7(24));
        A01 = c1286464j3;
        A0S = new C50885OgM(c1286464j3, AtomicInteger.class, 0);
        C1286464j c1286464j4 = new C1286464j(new C50870Og7(25));
        A00 = c1286464j4;
        A0Q = new C50885OgM(c1286464j4, AtomicBoolean.class, 0);
        C1286464j c1286464j5 = new C1286464j(new C50870Og7(0));
        A02 = c1286464j5;
        A0R = new C50885OgM(c1286464j5, AtomicIntegerArray.class, 0);
        A0I = new C50870Og7(1);
        C50870Og7 c50870Og75 = new C50870Og7(2);
        A0A = c50870Og75;
        A0X = new C1286564k(c50870Og75, Character.TYPE, Character.class);
        C50870Og7 c50870Og76 = new C50870Og7(3);
        A0K = c50870Og76;
        A03 = new C50870Og7(4);
        A04 = new C50870Og7(5);
        A0G = new C50870Og7(6);
        A0i = new C50885OgM(c50870Og76, String.class, 0);
        C50870Og7 c50870Og77 = new C50870Og7(7);
        A0M = c50870Og77;
        A0h = new C50885OgM(c50870Og77, StringBuilder.class, 0);
        C50870Og7 c50870Og78 = new C50870Og7(9);
        A0L = c50870Og78;
        A0g = new C50885OgM(c50870Og78, StringBuffer.class, 0);
        C50870Og7 c50870Og79 = new C50870Og7(10);
        A0O = c50870Og79;
        A0k = new C50885OgM(c50870Og79, URL.class, 0);
        C50870Og7 c50870Og710 = new C50870Og7(11);
        A0N = c50870Og710;
        A0j = new C50885OgM(c50870Og710, URI.class, 0);
        C50870Og7 c50870Og711 = new C50870Og7(12);
        A0D = c50870Og711;
        A0b = new C50885OgM(c50870Og711, InetAddress.class, 1);
        C50870Og7 c50870Og712 = new C50870Og7(13);
        A0P = c50870Og712;
        A0l = new C50885OgM(c50870Og712, UUID.class, 0);
        C1286464j c1286464j6 = new C1286464j(new C50870Og7(14));
        A0C = c1286464j6;
        A0Z = new C50885OgM(c1286464j6, Currency.class, 0);
        C50870Og7 c50870Og713 = new C50870Og7(15);
        A09 = c50870Og713;
        A0W = new InterfaceC55756Ro0() { // from class: X.64l
            public C1286664l() {
            }

            @Override // p000X.InterfaceC55756Ro0
            public TypeAdapter create(Gson gson, TypeToken typeToken) {
                Class cls = typeToken.rawType;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Factory[type=");
                sbA0k.append(Calendar.class.getName());
                sbA0k.append("+");
                sbA0k.append(GregorianCalendar.class.getName());
                sbA0k.append(",adapter=");
                sbA0k.append(typeAdapter);
                return AnonymousClass001.A0e("]", sbA0k);
            }
        };
        C50870Og7 c50870Og714 = new C50870Og7(16);
        A0H = c50870Og714;
        A0e = new C50885OgM(c50870Og714, Locale.class, 0);
        C50870Og7 c50870Og715 = new C50870Og7(17);
        A0F = c50870Og715;
        A0d = new C50885OgM(c50870Og715, JsonElement.class, 1);
        A0a = new InterfaceC55756Ro0() { // from class: X.64m
            @Override // p000X.InterfaceC55756Ro0
            public TypeAdapter create(Gson gson, TypeToken typeToken) {
                final Class superclass = typeToken.rawType;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                final C7MV c7mv = new C7MV();
                c7mv.A01 = AnonymousClass001.A0w();
                c7mv.A02 = AnonymousClass001.A0w();
                c7mv.A00 = AnonymousClass001.A0w();
                try {
                    for (Field field : (Field[]) AccessController.doPrivileged(new PrivilegedAction() { // from class: X.3aT
                        @Override // java.security.PrivilegedAction
                        public /* bridge */ /* synthetic */ Object run() throws SecurityException {
                            Field[] declaredFields = superclass.getDeclaredFields();
                            ArrayList arrayListA0u = AnonymousClass001.A0u(declaredFields.length);
                            for (Field field2 : declaredFields) {
                                if (field2.isEnumConstant()) {
                                    arrayListA0u.add(field2);
                                }
                            }
                            AccessibleObject[] accessibleObjectArr = (AccessibleObject[]) arrayListA0u.toArray(new Field[0]);
                            AccessibleObject.setAccessible(accessibleObjectArr, true);
                            return accessibleObjectArr;
                        }
                    })) {
                        Enum r6 = (Enum) field.get(null);
                        String strName = r6.name();
                        String string = r6.toString();
                        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                        if (serializedName != null) {
                            strName = serializedName.value();
                            for (String str : serializedName.alternate()) {
                                c7mv.A01.put(str, r6);
                            }
                        }
                        c7mv.A01.put(strName, r6);
                        c7mv.A02.put(string, r6);
                        c7mv.A00.put(r6, strName);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c7mv;
                } catch (IllegalAccessException e) {
                    throw new AssertionError(e);
                }
            }
        };
    }
}
