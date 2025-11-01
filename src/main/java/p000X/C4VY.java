package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4VY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4VY {
    public String A01;
    public List A02;
    public Map A03;
    public C4VY A00 = null;
    public boolean A04 = false;
    public boolean A05 = false;

    @NeverInline
    public C4VY() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public static C4VY A00(boolean z) {
        C4VY c4vy = new C4VY();
        c4vy.A00 = null;
        c4vy.A04 = true;
        c4vy.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4vy;
    }

    public static void A01(C4VY c4vy, Object obj) {
        String str = c4vy.A01;
        str.getClass();
        c4vy.A01 = null;
        if (c4vy.A05) {
            A02(c4vy, obj, str);
            return;
        }
        Map mapA10 = c4vy.A03;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            c4vy.A03 = mapA10;
        }
        mapA10.put(str, obj);
    }

    public static void A02(C4VY c4vy, Object obj, String str) {
        Map map = c4vy.A03;
        if (map == null) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            c4vy.A03 = linkedHashMapA10;
            linkedHashMapA10.put(str, obj);
            return;
        }
        Object objPut = map.put(str, obj);
        if (objPut != null) {
            if (objPut instanceof List) {
                ((List) objPut).add(obj);
                c4vy.A03.put(str, objPut);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(objPut);
                arrayListA0t.add(obj);
                c4vy.A03.put(str, arrayListA0t);
            }
        }
    }
}
