package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.89D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C89D extends C0JW {
    public static final C89D A01;
    public final Map A00;

    static {
        Map mapEmptyMap = Collections.emptyMap();
        C24750yX.A0C(mapEmptyMap);
        A01 = new C89D(mapEmptyMap);
    }

    public C89D(Map map) {
        this.A00 = map;
    }

    public final Object A00(C89F c89f) {
        C24750yX.A0G(c89f, 0);
        Object obj = this.A00.get(c89f);
        if (obj == null) {
            return c89f.A00;
        }
        AbstractC21400ra.A00(obj, c89f.A02);
        return obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C89D) {
            C89D c89d = (C89D) obj;
            for (C89F c89f : AbstractC061104s.A00(AbstractC12100Xa.A0x(this.A00.keySet()), AbstractC12100Xa.A0x(c89d.A00.keySet()))) {
                Object objA00 = A00(c89f);
                Object objA002 = c89d.A00(c89f);
                if (!(((objA00 instanceof Object[]) && (objA002 instanceof Object[])) ? Arrays.equals((Object[]) objA00, (Object[]) objA002) : ((objA00 instanceof byte[]) && (objA002 instanceof byte[])) ? Arrays.equals((byte[]) objA00, (byte[]) objA002) : ((objA00 instanceof short[]) && (objA002 instanceof short[])) ? Arrays.equals((short[]) objA00, (short[]) objA002) : ((objA00 instanceof int[]) && (objA002 instanceof int[])) ? Arrays.equals((int[]) objA00, (int[]) objA002) : ((objA00 instanceof long[]) && (objA002 instanceof long[])) ? Arrays.equals((long[]) objA00, (long[]) objA002) : ((objA00 instanceof float[]) && (objA002 instanceof float[])) ? Arrays.equals((float[]) objA00, (float[]) objA002) : ((objA00 instanceof double[]) && (objA002 instanceof double[])) ? Arrays.equals((double[]) objA00, (double[]) objA002) : ((objA00 instanceof boolean[]) && (objA002 instanceof boolean[])) ? Arrays.equals((boolean[]) objA00, (boolean[]) objA002) : ((objA00 instanceof char[]) && (objA002 instanceof char[])) ? Arrays.equals((char[]) objA00, (char[]) objA002) : objA00.equals(objA002))) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(this.A00.values().toArray(C18N.A1Z()));
    }

    public String toString() {
        String string;
        Map map = this.A00;
        ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(entryA13.getKey());
            sbA0k.append(": ");
            Object value = entryA13.getValue();
            C24750yX.A0G(value, 0);
            if (value instanceof Object[]) {
                string = Arrays.toString((Object[]) value);
            } else if (value instanceof byte[]) {
                string = Arrays.toString((byte[]) value);
            } else if (value instanceof short[]) {
                string = Arrays.toString((short[]) value);
            } else if (value instanceof int[]) {
                string = Arrays.toString((int[]) value);
            } else if (value instanceof long[]) {
                string = Arrays.toString((long[]) value);
            } else if (value instanceof float[]) {
                string = Arrays.toString((float[]) value);
            } else if (value instanceof double[]) {
                string = Arrays.toString((double[]) value);
            } else if (value instanceof boolean[]) {
                string = Arrays.toString((boolean[]) value);
            } else if (value instanceof char[]) {
                string = Arrays.toString((char[]) value);
            } else {
                string = value.toString();
                arrayListA0u.add(AnonymousClass001.A0e(string, sbA0k));
            }
            C24750yX.A0C(string);
            arrayListA0u.add(AnonymousClass001.A0e(string, sbA0k));
        }
        return AbstractC12100Xa.A0b(", ", "{", "}", arrayListA0u, null, -1);
    }
}
