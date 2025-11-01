package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import p000X.AbstractC38111ku;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C38791m0;
import p000X.C38801m1;
import p000X.C38911mC;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C4S8;
import p000X.C79333mP;
import p000X.EnumC38901mB;
import p000X.InterfaceC55881Rrc;
import p000X.InterfaceC56093Rvi;

/* loaded from: classes3.dex */
public abstract class StdSerializer extends JsonSerializer implements Serializable {
    public static final Object A00 = new Object();
    public static final long serialVersionUID = 1;
    public final Class _handledType;

    public StdSerializer(AbstractC38111ku abstractC38111ku) {
        this._handledType = abstractC38111ku._class;
    }

    public static C38801m1 A02(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo, Class cls) {
        C38791m0 c38791m0 = abstractC90784Lo._config;
        return interfaceC56093Rvi != null ? interfaceC56093Rvi.AUW(c38791m0, cls) : c38791m0.A00(cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(AbstractC90784Lo abstractC90784Lo, Object obj, String str, Throwable th) throws Throwable {
        boolean z;
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (th instanceof Error) {
            throw th;
        }
        if (abstractC90784Lo != null) {
            z = abstractC90784Lo._config.A0I(EnumC38901mB.WRAP_EXCEPTIONS);
        }
        if (th instanceof IOException) {
            if (!z || !(th instanceof C4S8)) {
                throw th;
            }
        } else if (!z) {
            C38991mN.A0H(th);
        }
        throw C79333mP.A02(obj, str, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(AbstractC90784Lo abstractC90784Lo, Object obj, Throwable th, int i) throws Throwable {
        boolean z;
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (th instanceof Error) {
            throw th;
        }
        if (abstractC90784Lo != null) {
            z = abstractC90784Lo._config.A0I(EnumC38901mB.WRAP_EXCEPTIONS);
        }
        if (th instanceof IOException) {
            if (!z || !(th instanceof C4S8)) {
                throw th;
            }
        } else if (!z) {
            C38991mN.A0H(th);
        }
        throw C79333mP.A03(obj, th, i);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public Class A0B() {
        return this._handledType;
    }

    public JsonSerializer A0H(InterfaceC56093Rvi interfaceC56093Rvi, JsonSerializer jsonSerializer, AbstractC90784Lo abstractC90784Lo) {
        Object obj;
        JsonSerializer stdDelegatingSerializer;
        AbstractC65042x3 abstractC65042x3Ayn;
        Object objA0n;
        Object obj2 = A00;
        C38911mC c38911mC = (C38911mC) abstractC90784Lo.A00;
        Map map = c38911mC.A00;
        if (map == null || (obj = map.get(obj2)) == null) {
            obj = c38911mC._shared.get(obj2);
        } else if (obj == C38911mC.A02) {
            obj = null;
        }
        Map identityHashMap = (Map) obj;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            C38911mC c38911mC2 = (C38911mC) abstractC90784Lo.A00;
            Map map2 = c38911mC2.A00;
            if (map2 == null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put(obj2, identityHashMap);
                c38911mC2 = new C38911mC(c38911mC2._shared, mapA0w);
            } else {
                map2.put(obj2, identityHashMap);
            }
            abstractC90784Lo.A00 = c38911mC2;
        } else if (identityHashMap.get(interfaceC56093Rvi) != null) {
            return jsonSerializer;
        }
        identityHashMap.put(interfaceC56093Rvi, Boolean.TRUE);
        try {
            AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
            if (abstractC72713VxA02 == null || interfaceC56093Rvi == null || (abstractC65042x3Ayn = interfaceC56093Rvi.Ayn()) == null || (objA0n = abstractC72713VxA02.A0n(abstractC65042x3Ayn)) == null) {
                stdDelegatingSerializer = jsonSerializer;
                if (jsonSerializer == null) {
                    return jsonSerializer;
                }
            } else {
                InterfaceC55881Rrc interfaceC55881RrcA0A = abstractC90784Lo.A0A(objA0n);
                AbstractC38111ku abstractC38111kuB3r = interfaceC55881RrcA0A.B3r(abstractC90784Lo.A09());
                if (jsonSerializer == null && abstractC38111kuB3r._class != Object.class) {
                    jsonSerializer = abstractC90784Lo.A0P(abstractC38111kuB3r);
                }
                stdDelegatingSerializer = new StdDelegatingSerializer(abstractC38111kuB3r, jsonSerializer, interfaceC55881RrcA0A);
            }
            return abstractC90784Lo.A0K(interfaceC56093Rvi, stdDelegatingSerializer);
        } finally {
            identityHashMap.remove(interfaceC56093Rvi);
        }
    }

    public void A0I(AbstractC90784Lo abstractC90784Lo, Object obj) {
        int i = C38791m0.A00;
        Class cls = this._handledType;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot resolve PropertyFilter with id '");
        sbA0k.append(obj);
        abstractC90784Lo.A0D(AnonymousClass001.A0e("'; no FilterProvider configured", sbA0k), cls);
        throw C0RU.createAndThrow();
    }

    public StdSerializer(Class cls, boolean z) {
        this._handledType = cls;
    }

    public StdSerializer(StdSerializer stdSerializer) {
        this._handledType = stdSerializer._handledType;
    }

    public StdSerializer(Class cls) {
        this._handledType = cls;
    }
}
