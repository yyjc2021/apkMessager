package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public class IndexQuery {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("omnistoreindexquery");
    }

    public IndexQuery(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static native IndexQuery and(List list);

    /* renamed from: or */
    public static native IndexQuery m304or(List list);

    public static native IndexQuery predicate(String str, int i, String str2);

    public native String[] getQueryParams(boolean z);

    public native String getQueryString(boolean z);

    public native Cursor queryWithIndex(Collection collection, int i);

    public native Cursor queryWithIndexSorted(Collection collection, String str, int i, int i2, int i3);
}
