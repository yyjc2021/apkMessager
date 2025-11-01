package com.facebook.profilo.ipc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.profilo.config.ConfigParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0Mj;
import p000X.C271017t;

/* loaded from: classes.dex */
public final class TraceConfigExtras implements Parcelable {
    public static final TraceConfigExtras A07 = new TraceConfigExtras(null, null, null, null, null);
    public static final Parcelable.Creator CREATOR = new C271017t(7);
    public final int A00;
    public final C0Mj A01;
    public final TreeMap A02;
    public final TreeMap A03;
    public final TreeMap A04;
    public final TreeMap A05;
    public final TreeMap A06;

    public int A00(String str, int i) {
        Number number;
        C0Mj c0Mj = this.A01;
        if (c0Mj != null) {
            return c0Mj.optTraceConfigParamInt(this.A00, str, i);
        }
        TreeMap treeMap = this.A04;
        return (treeMap == null || (number = (Number) treeMap.get(str)) == null) ? i : number.intValue();
    }

    public String A01(String str, String str2) {
        String str3;
        C0Mj c0Mj = this.A01;
        if (c0Mj != null) {
            return c0Mj.optTraceConfigParamString(this.A00, str, str2);
        }
        TreeMap treeMap = this.A06;
        return (treeMap == null || (str3 = (String) treeMap.get(str)) == null) ? str2 : str3;
    }

    public boolean A02(String str, boolean z) {
        Boolean bool;
        C0Mj c0Mj = this.A01;
        if (c0Mj != null) {
            return c0Mj.optTraceConfigParamBool(this.A00, str, z);
        }
        TreeMap treeMap = this.A02;
        return (treeMap == null || (bool = (Boolean) treeMap.get(str)) == null) ? z : bool.booleanValue();
    }

    public int[] A03(String str) {
        C0Mj c0Mj = this.A01;
        if (c0Mj != null) {
            return c0Mj.optTraceConfigParamIntList(this.A00, str);
        }
        TreeMap treeMap = this.A03;
        if (treeMap == null) {
            return null;
        }
        return (int[]) treeMap.get(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C0Mj c0Mj;
        TreeMap treeMap = this.A04;
        TreeMap treeMap2 = this.A02;
        TreeMap treeMap3 = this.A03;
        TreeMap treeMap4 = this.A05;
        TreeMap treeMap5 = this.A06;
        int i2 = this.A00;
        if (i2 >= 0 && (c0Mj = this.A01) != null) {
            ConfigParams traceConfigParams = c0Mj.getTraceConfigParams(i2);
            treeMap = traceConfigParams.intParams;
            treeMap2 = traceConfigParams.boolParams;
            treeMap3 = traceConfigParams.intListParams;
        }
        Bundle bundle = new Bundle();
        if (treeMap != null) {
            Iterator itA10 = AnonymousClass001.A10(treeMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                bundle.putInt(AnonymousClass001.A0j(entryA13), AnonymousClass001.A01(entryA13.getValue()));
            }
        }
        parcel.writeBundle(bundle);
        Bundle bundle2 = new Bundle();
        if (treeMap2 != null) {
            Iterator itA102 = AnonymousClass001.A10(treeMap2);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                bundle2.putBoolean(AnonymousClass001.A0j(entryA132), AnonymousClass001.A1U(entryA132.getValue()));
            }
        }
        parcel.writeBundle(bundle2);
        Bundle bundle3 = new Bundle();
        if (treeMap3 != null) {
            Iterator itA103 = AnonymousClass001.A10(treeMap3);
            while (itA103.hasNext()) {
                Map.Entry entryA133 = AnonymousClass001.A13(itA103);
                bundle3.putIntArray(AnonymousClass001.A0j(entryA133), (int[]) entryA133.getValue());
            }
        }
        parcel.writeBundle(bundle3);
        Bundle bundle4 = new Bundle();
        if (treeMap4 != null) {
            Iterator itA104 = AnonymousClass001.A10(treeMap4);
            while (itA104.hasNext()) {
                Map.Entry entryA134 = AnonymousClass001.A13(itA104);
                bundle4.putStringArrayList(AnonymousClass001.A0j(entryA134), (ArrayList) entryA134.getValue());
            }
        }
        parcel.writeBundle(bundle4);
        Bundle bundle5 = new Bundle();
        if (treeMap5 != null) {
            Iterator itA105 = AnonymousClass001.A10(treeMap5);
            while (itA105.hasNext()) {
                Map.Entry entryA135 = AnonymousClass001.A13(itA105);
                bundle5.putCharArray(AnonymousClass001.A0j(entryA135), AnonymousClass001.A0i(entryA135).toCharArray());
            }
        }
        parcel.writeBundle(bundle5);
    }

    public TraceConfigExtras(C0Mj c0Mj, int i) {
        this.A01 = c0Mj;
        this.A00 = i;
        this.A04 = null;
        this.A03 = null;
        this.A02 = null;
        this.A05 = null;
        this.A06 = null;
    }

    public TraceConfigExtras(Parcel parcel) {
        this.A01 = null;
        this.A00 = -1;
        Class<?> cls = getClass();
        Bundle bundle = parcel.readBundle(cls.getClassLoader());
        AnonymousClass066.A00(bundle);
        Set<String> setKeySet = bundle.keySet();
        if (!setKeySet.isEmpty()) {
            this.A04 = new TreeMap();
            Iterator<String> it = setKeySet.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                AnonymousClass001.A1E(strA0h, this.A04, bundle.getInt(strA0h));
            }
        } else {
            this.A04 = null;
        }
        Bundle bundle2 = parcel.readBundle(cls.getClassLoader());
        AnonymousClass066.A00(bundle2);
        Set<String> setKeySet2 = bundle2.keySet();
        if (!setKeySet2.isEmpty()) {
            this.A02 = new TreeMap();
            Iterator<String> it2 = setKeySet2.iterator();
            while (it2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it2);
                this.A02.put(strA0h2, Boolean.valueOf(bundle2.getBoolean(strA0h2)));
            }
        } else {
            this.A02 = null;
        }
        Bundle bundle3 = parcel.readBundle(cls.getClassLoader());
        AnonymousClass066.A00(bundle3);
        Set<String> setKeySet3 = bundle3.keySet();
        if (!setKeySet3.isEmpty()) {
            this.A03 = new TreeMap();
            Iterator<String> it3 = setKeySet3.iterator();
            while (it3.hasNext()) {
                String strA0h3 = AnonymousClass001.A0h(it3);
                this.A03.put(strA0h3, bundle3.getIntArray(strA0h3));
            }
        } else {
            this.A03 = null;
        }
        Bundle bundle4 = parcel.readBundle(cls.getClassLoader());
        Set<String> setKeySet4 = bundle4.keySet();
        if (!setKeySet4.isEmpty()) {
            this.A05 = new TreeMap();
            Iterator<String> it4 = setKeySet4.iterator();
            while (it4.hasNext()) {
                String strA0h4 = AnonymousClass001.A0h(it4);
                this.A05.put(strA0h4, bundle4.getStringArrayList(strA0h4));
            }
        } else {
            this.A05 = null;
        }
        Bundle bundle5 = parcel.readBundle(cls.getClassLoader());
        Set<String> setKeySet5 = bundle5.keySet();
        if (!setKeySet5.isEmpty()) {
            this.A06 = new TreeMap();
            Iterator<String> it5 = setKeySet5.iterator();
            while (it5.hasNext()) {
                String strA0h5 = AnonymousClass001.A0h(it5);
                this.A06.put(strA0h5, new String(bundle5.getCharArray(strA0h5)));
            }
            return;
        }
        this.A06 = null;
    }

    public TraceConfigExtras(TreeMap treeMap, TreeMap treeMap2, TreeMap treeMap3, TreeMap treeMap4, TreeMap treeMap5) {
        this.A04 = treeMap;
        this.A02 = treeMap2;
        this.A03 = treeMap3;
        this.A05 = treeMap4;
        this.A06 = treeMap5;
        this.A01 = null;
        this.A00 = -1;
    }
}
