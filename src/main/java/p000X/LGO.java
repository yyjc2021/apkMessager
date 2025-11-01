package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseArray;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LGO implements OZN {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final SparseArray A04;
    public final C46785MPr A05;
    public final C46785MPr A06;
    public final Object A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final HashMap A0C;
    public final List A0D;
    public final Map A0E;
    public final Map A0F;
    public final Map A0G;
    public final boolean A0H;
    public final boolean A0I;

    public LGO(SparseArray sparseArray, C46785MPr c46785MPr, C46785MPr c46785MPr2, Object obj, String str, String str2, String str3, String str4, HashMap map, List list, Map map2, Map map3, Map map4, int i, int i2, long j, long j2, boolean z, boolean z2) {
        Map map5 = map2;
        long j3 = j2;
        int iA05 = i;
        long j4 = j;
        int i3 = i2;
        Map map6 = map4;
        Map map7 = map3;
        this.A09 = str2;
        this.A08 = str;
        this.A0C = map == null ? AnonymousClass001.A0w() : map;
        this.A0F = map3 == null ? AnonymousClass001.A0w() : map7;
        this.A0G = map4 == null ? AnonymousClass001.A0w() : map6;
        this.A01 = i2 <= 0 ? 719983200 : i3;
        if (iA05 == -1) {
            iA05 = (C18P.A05(str2) * 31) + AbstractC93734aB.A02(map);
            iA05 = TextUtils.isEmpty(str3) ? iA05 : AbstractC93734aB.A05(str3, iA05 * 31);
            synchronized (C48477N6u.class) {
                LruCache lruCache = C48477N6u.A00;
                Integer numValueOf = Integer.valueOf(iA05);
                Integer num = (Integer) lruCache.get(numValueOf);
                iA05 = num != null ? (num.intValue() + 1) * 31 : iA05;
                lruCache.put(numValueOf, Integer.valueOf(iA05));
            }
        }
        this.A00 = iA05;
        this.A03 = j2 == -1 ? 86400L : j3;
        this.A0A = str3;
        this.A02 = j == -1 ? AwakeTimeSinceBootClock.INSTANCE.now() : j4;
        this.A0D = list;
        this.A0H = z2;
        this.A04 = sparseArray == null ? AbstractC36435HSq.A0f() : sparseArray;
        this.A0B = str4;
        this.A07 = obj;
        this.A0E = map2 == null ? AnonymousClass001.A0w() : map5;
        this.A06 = c46785MPr2;
        this.A05 = c46785MPr;
        this.A0I = z;
    }

    public static Bundle A00(LGO lgo, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("BloksSurfaceProps_appId", lgo.A09);
        bundleA0G.putString("BloksSurfaceProps_analyticsModule", lgo.A08);
        bundleA0G.putSerializable("BloksSurfaceProps_params", lgo.A0C);
        bundleA0G.putInt("BloksSurfaceProps_markerId", lgo.A01);
        bundleA0G.putInt("BloksSurfaceProps_instanceId", lgo.A00);
        bundleA0G.putLong("BloksSurfaceProps_preloadTtl", lgo.A03);
        Map map = lgo.A0G;
        bundleA0G.putBoolean("BloksSurfaceProps_containsExternalVariables", !map.isEmpty());
        bundleA0G.putInt("BloksSurfaceProps_externalVariables", AbstractC42008Jth.A00(map));
        bundleA0G.putInt("BloksSurfaceProps_clientTreeParameters", AbstractC42008Jth.A00(lgo.A0F));
        bundleA0G.putBoolean("BloksSurfaceProps_containsClientParameters", !r3.isEmpty());
        bundleA0G.putString("BloksSurfaceProps_cacheKey", lgo.A0A);
        bundleA0G.putLong("BloksSurfaceProps_backupStartTimeStamp", z ? -1L : lgo.A02);
        bundleA0G.putInt("BloksSurfaceProps_ttrcListener", AbstractC42008Jth.A00(lgo.A0D));
        bundleA0G.putBoolean("BloksSurfaceProps_fromConfigChanges", z);
        SparseArray sparseArray = lgo.A04;
        if (sparseArray != null) {
            bundleA0G.putInt("BloksSurfaceProps_objectSet", AbstractC42008Jth.A00(sparseArray));
        }
        String str = lgo.A0B;
        if (str != null) {
            bundleA0G.putString("BloksSurfaceProps_screenId", str);
        }
        Object obj = lgo.A07;
        if (obj != null) {
            bundleA0G.putInt("BloksSurfaceProps_screenModel", AbstractC42008Jth.A00(obj));
        }
        bundleA0G.putInt("BloksSurfaceProps_analyticsExtras", AbstractC42008Jth.A00(lgo.A0E));
        A03(bundleA0G, lgo.A06, "BloksSurfaceProps_lifecycleOnNavigateTo");
        A03(bundleA0G, lgo.A05, "BloksSurfaceProps_lifecycleOnNavigateFrom");
        bundleA0G.putBoolean("BloksSurfaceProps_syncScreen", lgo.A0I);
        return bundleA0G;
    }

    public static final C46785MPr A01(Bundle bundle, String str) {
        Integer num;
        String string = bundle.getString(AbstractC10760Rg.A0Z("CALLBACK_TYPE_PREFIX_", str));
        if (string == null) {
            return null;
        }
        if (string.equals("BLOKS")) {
            num = C0RG.A00;
        } else {
            if (!string.equals("NATIVE")) {
                throw AnonymousClass001.A0L(string);
            }
            num = C0RG.A01;
        }
        if (num.intValue() != 0) {
            bundle.getParcelable(str);
            AbstractC36971HgL.A02("NativeLifecycleCallback", "Retrieved a null NativeCallback from the Bundle.");
            return null;
        }
        JT1 jt1 = (JT1) AbstractC42008Jth.A03(JT1.class, Integer.valueOf(bundle.getInt(str, -1)));
        if (jt1 == null) {
            AbstractC36971HgL.A02("BloksLifecycleCallback", "Retrieved a null ActionParseResult from the Bundle.");
            return null;
        }
        C46785MPr c46785MPr = new C46785MPr();
        c46785MPr.A00 = jt1;
        c46785MPr.A01 = C0RG.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46785MPr;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LGO A02(Bundle bundle) {
        String str;
        Bundle bundle2 = bundle;
        if (!AbstractC44810L6p.A1S(bundle2, "BloksSurfaceProps_isFlattenedBundle") && (bundle2 = bundle2.getBundle("BloksSurfaceProps")) == null) {
            return null;
        }
        Serializable serializable = bundle2.getSerializable("BloksSurfaceProps_params");
        int i = bundle2.getInt("BloksSurfaceProps_ttrcListener", -1);
        Map mapA0w = (Map) AbstractC42008Jth.A03(Map.class, AbstractC22356AkH.A0h(bundle2, "BloksSurfaceProps_clientTreeParameters"));
        Map mapA0w2 = (Map) AbstractC42008Jth.A03(Map.class, AbstractC22356AkH.A0h(bundle2, "BloksSurfaceProps_externalVariables"));
        SparseArray sparseArray = (SparseArray) AbstractC42008Jth.A03(SparseArray.class, AbstractC22356AkH.A0h(bundle2, "BloksSurfaceProps_objectSet"));
        String string = bundle2.getString("BloksSurfaceProps_screenId", null);
        Object objA03 = AbstractC42008Jth.A03(Object.class, AbstractC22356AkH.A0h(bundle2, "BloksSurfaceProps_screenModel"));
        List listA0t = (List) AbstractC42008Jth.A03(List.class, Integer.valueOf(i));
        Map mapA0w3 = (Map) AbstractC42008Jth.A03(Map.class, AbstractC22356AkH.A0h(bundle2, "BloksSurfaceProps_analyticsExtras"));
        boolean z = bundle2.getBoolean("BloksSurfaceProps_fromConfigChanges");
        boolean z2 = bundle2.getBoolean("BloksSurfaceProps_containsExternalVariables");
        boolean z3 = bundle2.getBoolean("BloksSurfaceProps_containsClientParameters");
        String string2 = bundle2.getString("BloksSurfaceProps_appId");
        String string3 = bundle2.getString("BloksSurfaceProps_analyticsModule");
        boolean z4 = z2 && (mapA0w2 == null || mapA0w2.isEmpty());
        if (!z3 || (mapA0w != null && !mapA0w.isEmpty())) {
            if (z4) {
                str = "external variables";
            }
            HashMap map = !(serializable instanceof HashMap) ? (HashMap) serializable : null;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
            }
            if (mapA0w2 == null) {
                mapA0w2 = AnonymousClass001.A0w();
            }
            int i2 = bundle2.getInt("BloksSurfaceProps_markerId");
            int i3 = bundle2.getInt("BloksSurfaceProps_instanceId");
            long j = bundle2.getLong("BloksSurfaceProps_preloadTtl", 86400L);
            String string4 = bundle2.getString("BloksSurfaceProps_cacheKey", null);
            long j2 = bundle2.getLong("BloksSurfaceProps_backupStartTimeStamp");
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
            }
            boolean z5 = bundle2.getBoolean("BloksSurfaceProps_syncScreen");
            if (mapA0w3 == null) {
                mapA0w3 = AnonymousClass001.A0w();
            }
            return new LGO(sparseArray, A01(bundle2, "BloksSurfaceProps_lifecycleOnNavigateFrom"), A01(bundle2, "BloksSurfaceProps_lifecycleOnNavigateTo"), objA03, string3, string2, string4, string, map, listA0t, mapA0w3, mapA0w, mapA0w2, i3, i2, j2, j, z5, z);
        }
        str = z4 ? "clientParams & external variables" : "clientParams";
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expected non empty ");
        sbA0k.append(str);
        sbA0k.append("for appId: ");
        sbA0k.append(string2);
        sbA0k.append(" fromConfigChange: ");
        sbA0k.append(z);
        AbstractC36971HgL.A01(null, "BloksSurfaceProps", sbA0k.toString(), null, 1, true);
        if (!(serializable instanceof HashMap)) {
        }
        if (mapA0w == null) {
        }
        if (mapA0w2 == null) {
        }
        int i22 = bundle2.getInt("BloksSurfaceProps_markerId");
        int i32 = bundle2.getInt("BloksSurfaceProps_instanceId");
        long j3 = bundle2.getLong("BloksSurfaceProps_preloadTtl", 86400L);
        String string42 = bundle2.getString("BloksSurfaceProps_cacheKey", null);
        long j22 = bundle2.getLong("BloksSurfaceProps_backupStartTimeStamp");
        if (listA0t == null) {
        }
        boolean z52 = bundle2.getBoolean("BloksSurfaceProps_syncScreen");
        if (mapA0w3 == null) {
        }
        return new LGO(sparseArray, A01(bundle2, "BloksSurfaceProps_lifecycleOnNavigateFrom"), A01(bundle2, "BloksSurfaceProps_lifecycleOnNavigateTo"), objA03, string3, string2, string42, string, map, listA0t, mapA0w3, mapA0w, mapA0w2, i32, i22, j22, j3, z52, z);
    }

    public static final void A03(Bundle bundle, C46785MPr c46785MPr, String str) {
        if (c46785MPr != null) {
            bundle.putInt(str, AbstractC42008Jth.A00(c46785MPr.A00));
            bundle.putString(AbstractC10760Rg.A0Z("CALLBACK_TYPE_PREFIX_", str), 1 - c46785MPr.A01.intValue() != 0 ? "BLOKS" : "NATIVE");
        }
    }

    public static void A04(Bundle bundle, LGO lgo) {
        bundle.putString("__nav_data_type", "legacy_screen");
        bundle.putBundle("BloksSurfaceProps", A00(lgo, false));
    }

    @Override // p000X.OZN
    public String B1b() {
        return "legacy_screen";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LGO)) {
            return false;
        }
        LGO lgo = (LGO) obj;
        String str = this.A09;
        String str2 = lgo.A09;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        if (!this.A0C.equals(lgo.A0C)) {
            return false;
        }
        String str3 = this.A0A;
        boolean zIsEmpty = TextUtils.isEmpty(str3);
        String str4 = lgo.A0A;
        return zIsEmpty ? TextUtils.isEmpty(str4) : str3.equals(str4);
    }

    public int hashCode() {
        String str = this.A09;
        HashMap map = this.A0C;
        String str2 = this.A0A;
        int iA05 = (C18P.A05(str) * 31) + AbstractC93734aB.A02(map);
        return TextUtils.isEmpty(str2) ? iA05 : AbstractC93734aB.A05(str2, iA05 * 31);
    }
}
