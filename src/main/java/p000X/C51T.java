package p000X;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.51T */
/* loaded from: classes4.dex */
public final class C51T {
    public static ImmutableList A00(Parcel parcel, Parcelable.Creator creator) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        parcel.readTypedList(arrayListA0t, creator);
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public static ImmutableList A01(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 1) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        parcel.readTypedList(arrayListA0t, creator);
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public static ImmutableList A02(Parcel parcel, Class cls) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Enum.valueOf(cls, (String) it.next()));
        }
        return ImmutableList.copyOf((Collection) arrayList2);
    }

    public static ImmutableList A03(Parcel parcel, Class cls) {
        ArrayList arrayListA0p = C18O.A0p(parcel, cls);
        if (arrayListA0p != null) {
            return ImmutableList.copyOf((Collection) arrayListA0p);
        }
        return null;
    }

    public static ImmutableMap A04(Parcel parcel) {
        HashMap map = new HashMap();
        parcel.readMap(map, C51T.class.getClassLoader());
        return ImmutableMap.copyOf((Map) map);
    }

    public static ImmutableSet A05(Parcel parcel, ClassLoader classLoader) {
        ArrayList arrayList = parcel.readArrayList(classLoader);
        if (arrayList == null) {
            return null;
        }
        return ImmutableSet.A08(C27C.A04(arrayList));
    }

    public static Enum A06(Parcel parcel, Class cls) {
        String string = parcel.readString();
        if (string == null) {
            return null;
        }
        return Enum.valueOf(cls, string);
    }

    public static Integer A07(Parcel parcel) {
        if (parcel.readInt() == 1) {
            return Integer.valueOf(parcel.readInt());
        }
        return null;
    }

    public static Object A08(Parcel parcel) {
        return AbstractC93744aC.A0d(parcel, C51T.class);
    }

    public static void A09(Parcel parcel, ImmutableList immutableList) {
        ArrayList arrayList = new ArrayList();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).name());
        }
        parcel.writeStringList(arrayList);
    }

    public static void A0A(Parcel parcel, ImmutableList immutableList) {
        boolean zA1T = AnonymousClass001.A1T(immutableList);
        parcel.writeInt(zA1T ? 1 : 0);
        if (!zA1T) {
            parcel.writeTypedList(immutableList);
        }
    }

    public static void A0B(Parcel parcel, C4G6 c4g6) {
        HashMap mapA0w = AnonymousClass001.A0w();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        parcel.readStringList(arrayListA0t);
        Bundle bundle = parcel.readBundle(C51T.class.getClassLoader());
        if (bundle != null && !bundle.isEmpty()) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                mapA0w.put(strA0h, bundle.getParcelableArrayList(strA0h));
            }
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            c4g6.Cjx((Iterable) entryA13.getValue(), entryA13.getKey());
        }
    }

    public static void A0C(Parcel parcel, C4G6 c4g6) {
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            Parcelable parcelableA07 = C18O.A07(parcel, C51T.class);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            parcel.readList(arrayListA0t, C51T.class.getClassLoader());
            c4g6.Cjx(arrayListA0t, parcelableA07);
        }
    }

    public static void A0D(Parcel parcel, C4G6 c4g6) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(c4g6.AA8());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            mapA0w.put(entryA13.getKey(), AnonymousClass001.A0v((Collection) entryA13.getValue()));
        }
        Bundle bundleA0G = C18N.A0G();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA132);
            arrayListA0t.add(strA0j);
            bundleA0G.putParcelableArrayList(strA0j, (ArrayList) entryA132.getValue());
        }
        parcel.writeStringList(arrayListA0t);
        parcel.writeBundle(bundleA0G);
    }

    public static void A0E(Parcel parcel, C4G6 c4g6) {
        Map mapAA8 = c4g6.AA8();
        parcel.writeInt(mapAA8.size());
        Iterator itA12 = AnonymousClass001.A12(mapAA8);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            parcel.writeParcelable((Parcelable) entryA13.getKey(), 0);
            parcel.writeList(AbstractC29301Ir.A02((Iterable) entryA13.getValue()));
        }
    }

    public static void A0F(Parcel parcel, Enum r2) {
        parcel.writeString(r2 == null ? null : r2.name());
    }

    public static void A0G(Parcel parcel, Integer num) {
        int iIntValue;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
    }

    public static void A0H(Parcel parcel, Long l) {
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }

    @NeverInline
    public static void A0I(Parcel parcel, Map map) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        parcel.readStringList(arrayList);
        parcel.readStringList(arrayList2);
        for (int i = 0; i < arrayList.size(); i++) {
            map.put(arrayList.get(i), arrayList2.get(i));
        }
    }

    public static void A0J(Parcel parcel, Map map) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (map != null) {
            for (Object obj : map.keySet()) {
                arrayList.add(obj);
                arrayList2.add(map.get(obj));
            }
        }
        parcel.writeStringList(arrayList);
        parcel.writeStringList(arrayList2);
    }

    public static void A0K(Parcel parcel, Set set) {
        ArrayList arrayListA0t;
        if (set == null) {
            arrayListA0t = null;
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(set);
        }
        parcel.writeList(arrayListA0t);
    }

    public static boolean A0L(Parcel parcel) {
        return parcel.readInt() == 1;
    }
}
