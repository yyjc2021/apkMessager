package com.facebook.react.bridge;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C55213Rcd;
import p000X.InterfaceC55540Rk8;
import p000X.InterfaceC55702Rn3;

/* loaded from: classes10.dex */
public final class Arguments {
    public static final Arguments A00 = new Arguments();

    public static final WritableNativeArray A00(List list) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objA01 = A01(it.next());
                if (objA01 == null) {
                    writableNativeArray.pushNull();
                } else if (objA01 instanceof Boolean) {
                    writableNativeArray.pushBoolean(AnonymousClass001.A1U(objA01));
                } else if (objA01 instanceof Integer) {
                    writableNativeArray.pushInt(AnonymousClass001.A01(objA01));
                } else if (objA01 instanceof Double) {
                    writableNativeArray.pushDouble(AbstractC50863Ofy.A01(objA01));
                } else if (objA01 instanceof String) {
                    writableNativeArray.pushString((String) objA01);
                } else if (objA01 instanceof WritableNativeArray) {
                    writableNativeArray.A00((InterfaceC55702Rn3) objA01);
                } else {
                    if (!(objA01 instanceof WritableNativeMap)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(objA01, AbstractC93724aA.A00(56), sbA0k);
                        throw C18O.A0R(sbA0k);
                    }
                    writableNativeArray.A01((InterfaceC55540Rk8) objA01);
                }
            }
        }
        return writableNativeArray;
    }

    public static final Object A01(Object obj) {
        if (obj == null) {
            return null;
        }
        return ((obj instanceof Float) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short)) ? Double.valueOf(AbstractC50863Ofy.A01(obj)) : obj.getClass().isArray() ? A00(new C55213Rcd(obj)) : obj instanceof List ? A00((List) obj) : obj instanceof Map ? makeNativeMap((Map) obj) : obj instanceof Bundle ? makeNativeMap((Bundle) obj) : obj;
    }

    private final void A02(WritableNativeMap writableNativeMap, Object obj, String str) {
        Object objA01 = A01(obj);
        if (objA01 == null) {
            writableNativeMap.putNull(str);
            return;
        }
        if (objA01 instanceof Boolean) {
            writableNativeMap.putBoolean(str, AnonymousClass001.A1U(objA01));
            return;
        }
        if (objA01 instanceof Integer) {
            writableNativeMap.putInt(str, AnonymousClass001.A01(objA01));
            return;
        }
        if (objA01 instanceof Number) {
            writableNativeMap.putDouble(str, AbstractC50863Ofy.A01(objA01));
            return;
        }
        if (objA01 instanceof String) {
            writableNativeMap.putString(str, (String) objA01);
            return;
        }
        if (objA01 instanceof WritableNativeArray) {
            writableNativeMap.A00((InterfaceC55702Rn3) objA01, str);
        } else if (objA01 instanceof WritableNativeMap) {
            writableNativeMap.A01((InterfaceC55540Rk8) objA01, str);
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(objA01, AbstractC93724aA.A00(56), sbA0k);
            throw C18O.A0R(sbA0k);
        }
    }

    public static final WritableNativeMap makeNativeMap(Map map) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                A00.A02(writableNativeMap, entryA13.getValue(), strA0j);
            }
        }
        return writableNativeMap;
    }

    public static final WritableNativeMap makeNativeMap(Bundle bundle) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (bundle != null) {
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                Arguments arguments = A00;
                C24750yX.A0F(strA0h);
                arguments.A02(writableNativeMap, bundle.get(strA0h), strA0h);
            }
        }
        return writableNativeMap;
    }
}
