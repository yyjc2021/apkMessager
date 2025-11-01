package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.0EF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EF {
    public ArrayList A00 = new ArrayList();
    public ArrayList A01 = new ArrayList();

    public static void A00(C0EF c0ef) {
        ArrayList arrayList = c0ef.A01;
        int size = arrayList.size() - 1;
        if (size < 0 || arrayList.get(size) == null) {
            return;
        }
        arrayList.remove(size);
    }

    public void A04(String str, Boolean bool) {
        if (bool != null) {
            A06(str, Boolean.valueOf(bool.booleanValue()));
        }
    }

    public void A05(String str, Long l) {
        if (l != null) {
            A03(str, l.longValue());
        }
    }

    public void A06(String str, Object obj) {
        ArrayList arrayList = this.A01;
        if (arrayList.isEmpty()) {
            throw AnonymousClass001.A0P("Adding entries can be only done after category is started. Call startCategory first");
        }
        ArrayList arrayList2 = this.A00;
        arrayList2.add(str);
        arrayList2.add(obj);
        arrayList.add(null);
    }

    public void A07(String str, String str2) {
        if (str2 != null) {
            A06(str, str2);
        }
    }

    public HashMap A01() {
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = null;
        A00(this);
        ArrayList arrayList = this.A01;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj != null) {
                mapA0w2 = AnonymousClass001.A0w();
                mapA0w.put(obj, mapA0w2);
            } else {
                ArrayList arrayList2 = this.A00;
                int i3 = i + 1;
                Object obj2 = arrayList2.get(i);
                i = i3 + 1;
                Object string = arrayList2.get(i3);
                if (string instanceof String) {
                    mapA0w2.put(obj2, string);
                } else {
                    if (string instanceof Integer) {
                        string = String.valueOf(AnonymousClass001.A01(string));
                    } else if (string instanceof Long) {
                        string = String.valueOf(AnonymousClass001.A07(string));
                    } else if (string instanceof Double) {
                        string = String.valueOf(((Number) string).doubleValue());
                    } else if (string instanceof Boolean) {
                        string = String.valueOf(AnonymousClass001.A1U(string));
                    } else if (string instanceof String[]) {
                        string = Arrays.toString((Object[]) string);
                    } else if (string instanceof int[]) {
                        string = Arrays.toString((int[]) string);
                    } else if (string instanceof long[]) {
                        string = Arrays.toString((long[]) string);
                    }
                    mapA0w2.put(obj2, string);
                }
            }
        }
        return mapA0w;
    }

    public void A02(String str, int i) {
        A06(str, Integer.valueOf(i));
    }

    public void A03(String str, long j) {
        A06(str, Long.valueOf(j));
    }
}
