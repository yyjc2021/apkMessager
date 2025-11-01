package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.08O */
/* loaded from: classes.dex */
public final class C08O implements InterfaceC09800Mt, InterfaceC09300Jz {
    public static final HashMap A01;
    public static final Map A02;
    public static final Map A03;
    public static final HashMap A04;
    public static final HashMap A05;
    public final Class A00;

    public C08O(Class cls) {
        C24750yX.A0G(cls, 1);
        this.A00 = cls;
    }

    static {
        int i = 0;
        List listA1H = AbstractC16250gj.A1H(Function0.class, Function1.class, Function2.class, Function3.class, C08Q.class, C08R.class, C08S.class, C08T.class, C08U.class, C08V.class, C08W.class, C08X.class, C08Y.class, C08Z.class, InterfaceC068108b.class, InterfaceC068208c.class, InterfaceC068308d.class, InterfaceC068508f.class, InterfaceC068608g.class, InterfaceC068808i.class, InterfaceC068908j.class, C08l.class, InterfaceC069108m.class);
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA1H, 10));
        Iterator it = listA1H.iterator();
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    break;
                } else {
                    arrayList.add(new C03R(next, Integer.valueOf(i)));
                    i = i2;
                }
            } else {
                A02 = C05A.A08(arrayList);
                HashMap map = new HashMap();
                map.put("boolean", "kotlin.Boolean");
                map.put("char", "kotlin.Char");
                map.put("byte", "kotlin.Byte");
                map.put("short", "kotlin.Short");
                map.put("int", "kotlin.Int");
                map.put("float", "kotlin.Float");
                map.put("long", "kotlin.Long");
                map.put("double", "kotlin.Double");
                A04 = map;
                HashMap map2 = new HashMap();
                map2.put("java.lang.Boolean", "kotlin.Boolean");
                map2.put("java.lang.Character", "kotlin.Char");
                map2.put("java.lang.Byte", "kotlin.Byte");
                map2.put("java.lang.Short", "kotlin.Short");
                map2.put("java.lang.Integer", "kotlin.Int");
                map2.put("java.lang.Float", "kotlin.Float");
                map2.put("java.lang.Long", "kotlin.Long");
                map2.put("java.lang.Double", "kotlin.Double");
                A05 = map2;
                HashMap map3 = new HashMap();
                map3.put("java.lang.Object", "kotlin.Any");
                map3.put("java.lang.String", "kotlin.String");
                map3.put("java.lang.CharSequence", "kotlin.CharSequence");
                map3.put("java.lang.Throwable", "kotlin.Throwable");
                map3.put("java.lang.Cloneable", "kotlin.Cloneable");
                map3.put("java.lang.Number", "kotlin.Number");
                map3.put("java.lang.Comparable", "kotlin.Comparable");
                map3.put("java.lang.Enum", "kotlin.Enum");
                map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
                map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
                map3.put("java.util.Iterator", "kotlin.collections.Iterator");
                map3.put("java.util.Collection", "kotlin.collections.Collection");
                map3.put("java.util.List", "kotlin.collections.List");
                map3.put("java.util.Set", "kotlin.collections.Set");
                map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
                map3.put("java.util.Map", "kotlin.collections.Map");
                map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
                map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
                map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
                map3.putAll(map);
                map3.putAll(map2);
                Collection collectionValues = map.values();
                C24750yX.A0C(collectionValues);
                Iterator it2 = collectionValues.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        for (Map.Entry entry : A02.entrySet()) {
                            map3.put(((Class) entry.getKey()).getName(), AbstractC10760Rg.A0V("X.0RO", ((Number) entry.getValue()).intValue()));
                        }
                        A01 = map3;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map3.size()));
                        for (Map.Entry entry2 : map3.entrySet()) {
                            Object key = entry2.getKey();
                            String str = (String) entry2.getValue();
                            if (str != null) {
                                linkedHashMap.put(key, AbstractC18130li.A0G(str, str));
                            }
                        }
                        A03 = linkedHashMap;
                        return;
                    }
                    String str2 = (String) it2.next();
                    if (str2 == null) {
                        break;
                    } else {
                        map3.put(AbstractC10760Rg.A0k("kotlin.jvm.internal.", AbstractC18130li.A0G(str2, str2), "CompanionObject"), AbstractC10760Rg.A0Z(str2, ".Companion"));
                    }
                }
                C24750yX.A08();
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC09300Jz
    public Class Aun() {
        return this.A00;
    }

    @Override // p000X.InterfaceC09800Mt
    public boolean BYW(Object obj) {
        Class clsA01 = this.A00;
        Map map = A02;
        if (map == null) {
            C24750yX.A0K(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            throw C0RU.createAndThrow();
        }
        Number number = (Number) map.get(clsA01);
        if (number != null) {
            return C07260Aa.A06(number.intValue(), obj);
        }
        if (clsA01.isPrimitive()) {
            clsA01 = AbstractC069308o.A01(new C08O(clsA01));
        }
        return clsA01.isInstance(obj);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C08O) && C24750yX.areEqual(AbstractC069308o.A01(this), AbstractC069308o.A01((InterfaceC09800Mt) obj));
    }

    @Override // p000X.InterfaceC09480Ky
    public List getAnnotations() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC09800Mt
    public int hashCode() {
        return AbstractC069308o.A01(this).hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(" (Kotlin reflection is not available)", sbA0k);
    }
}
