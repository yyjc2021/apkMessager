package com.facebook.pando;

import com.facebook.jni.HybridClassBase;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C05A;
import p000X.C18N;
import p000X.C18P;
import p000X.C1TD;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C26177CWd;
import p000X.C3ER;

/* loaded from: classes2.dex */
public class TreeUpdaterJNI extends HybridClassBase {
    public static final C3ER Companion = new C3ER();

    static {
        C20050pB.loadLibrary("pando-jni");
    }

    public TreeUpdaterJNI(Map map) {
        initHybridForRawBuilder();
        constructTreeWithArgs(map);
    }

    private final native TreeJNI applyToTreeNative(TreeJNI treeJNI);

    private final native void build();

    private final void constructFieldsForListType(String str, Iterable iterable) {
        int iA01;
        if (iterable instanceof Collection) {
            iA01 = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            long j = 0;
            while (it.hasNext()) {
                it.next();
                j++;
            }
            iA01 = C1TD.A01(j);
        }
        if (iA01 == 0) {
            setEmptyList(str);
            return;
        }
        Object next = iterable.iterator().next();
        if (next instanceof Number) {
            setCleanedUpNumberList(str, iterable);
            return;
        }
        if (next instanceof Boolean) {
            setBooleanList(str, iterable);
        } else if (next instanceof String) {
            setStringList(str, iterable);
        } else if (next instanceof TreeUpdaterJNI) {
            setTreeUpdaterList(str, iterable);
        }
    }

    private final void constructTreeWithArgs(Map map) {
        double dDoubleValue;
        String string;
        if (map == null) {
            map = C05A.A0E();
        }
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            if (value == null) {
                setNull(strA0j);
            } else if (value instanceof Integer) {
                setInt(strA0j, AnonymousClass001.A01(value));
            } else if (value instanceof Long) {
                setLong(strA0j, AnonymousClass001.A07(value));
            } else {
                if (value instanceof Double) {
                    dDoubleValue = ((Number) value).doubleValue();
                } else if (value instanceof Float) {
                    dDoubleValue = C18N.A00(value);
                } else if (value instanceof Boolean) {
                    setBoolean(strA0j, AnonymousClass001.A1U(value));
                } else {
                    if (value instanceof String) {
                        string = (String) value;
                    } else if (value instanceof Enum) {
                        string = value.toString();
                    } else if (value instanceof TreeUpdaterJNI) {
                        setTreeUpdater(strA0j, (TreeUpdaterJNI) value);
                    } else if (value instanceof Iterable) {
                        constructFieldsForListType(strA0j, (Iterable) value);
                    }
                    setString(strA0j, string);
                }
                setDouble(strA0j, dDoubleValue);
            }
        }
        build();
    }

    private final native void initHybridForRawBuilder();

    private final native void initHybridForRawBuilderWithFragment(int i, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI);

    private final native void initHybridForUpdateBuilder(TreeJNI treeJNI);

    private final native void initHybridForUpdateBuilderWithFragment(TreeJNI treeJNI, int i, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI);

    private final void maybeAddTypeName(String str, Map map) {
        if (str == null || map == null || map.containsKey("__typename") || !map.containsKey("strong_id__")) {
            return;
        }
        setString("__typename", str);
    }

    private final native void setBoolean(String str, boolean z);

    private final native void setBooleanList(String str, Iterable iterable);

    private final void setCleanedUpNumberList(String str, Iterable iterable) {
        boolean z = false;
        boolean z2 = false;
        for (Object obj : iterable) {
            if (obj instanceof Long) {
                z2 = true;
            } else if (obj instanceof Double) {
                z = true;
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
        Iterator it = iterable.iterator();
        if (z) {
            while (it.hasNext()) {
                arrayListA1R.add(Double.valueOf(((Number) it.next()).doubleValue()));
            }
            setDoubleList(str, arrayListA1R);
        } else if (z2) {
            while (it.hasNext()) {
                C18N.A1R(arrayListA1R, AnonymousClass001.A07(it.next()));
            }
            setLongList(str, arrayListA1R);
        } else {
            while (it.hasNext()) {
                AnonymousClass001.A1J(arrayListA1R, C18P.A08(it));
            }
            setIntList(str, arrayListA1R);
        }
    }

    private final native void setDouble(String str, double d);

    private final native void setDoubleList(String str, Iterable iterable);

    private final native void setEmptyList(String str);

    private final native void setInt(String str, int i);

    private final native void setIntList(String str, Iterable iterable);

    private final native void setLong(String str, long j);

    private final native void setLongList(String str, Iterable iterable);

    private final native void setNull(String str);

    private final native void setString(String str, String str2);

    private final native void setStringList(String str, Iterable iterable);

    private final native void setTreeUpdater(String str, TreeUpdaterJNI treeUpdaterJNI);

    private final native void setTreeUpdaterList(String str, Iterable iterable);

    public final TreeJNI applyToTree(TreeJNI treeJNI) {
        C24750yX.A0G(treeJNI, 0);
        return applyToTreeNative(treeJNI);
    }

    public final native TreeJNI treeFromUpdater(Class cls);

    public final native TreeJNI treeFromUpdaterWithBaseState(TreeJNI treeJNI, Class cls);

    @NeverInline
    public TreeUpdaterJNI(Map map, TreeJNI treeJNI) {
        if (treeJNI != null) {
            initHybridForUpdateBuilder(treeJNI);
        } else {
            initHybridForRawBuilder();
        }
        constructTreeWithArgs(map);
    }

    @NeverInline
    public TreeUpdaterJNI(String str, Map map) {
        initHybridForRawBuilder();
        maybeAddTypeName(str, map);
        constructTreeWithArgs(map);
    }

    public TreeUpdaterJNI(Map map, TreeJNI treeJNI, int i, String str, C26177CWd c26177CWd) {
        PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI;
        C18P.A1I(map, treeJNI);
        C24750yX.A0G(str, 4);
        if (c26177CWd != null) {
            pandoBuildConfigFlatbufferAssetReaderJNI = (PandoBuildConfigFlatbufferAssetReaderJNI) c26177CWd.A00(str).A02.getValue();
        } else {
            pandoBuildConfigFlatbufferAssetReaderJNI = null;
        }
        initHybridForUpdateBuilderWithFragment(treeJNI, i, pandoBuildConfigFlatbufferAssetReaderJNI);
        constructTreeWithArgs(map);
    }

    public TreeUpdaterJNI(String str, Map map, int i, String str2, C26177CWd c26177CWd) {
        PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI;
        C24750yX.A0G(str2, 4);
        if (c26177CWd != null) {
            pandoBuildConfigFlatbufferAssetReaderJNI = (PandoBuildConfigFlatbufferAssetReaderJNI) c26177CWd.A00(str2).A02.getValue();
        } else {
            pandoBuildConfigFlatbufferAssetReaderJNI = null;
        }
        initHybridForRawBuilderWithFragment(i, pandoBuildConfigFlatbufferAssetReaderJNI);
        maybeAddTypeName(str, map);
        constructTreeWithArgs(map);
    }
}
