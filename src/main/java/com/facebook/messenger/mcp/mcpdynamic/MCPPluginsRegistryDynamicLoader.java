package com.facebook.messenger.mcp.mcpdynamic;

import android.util.Pair;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MCPPluginsRegistryDynamicLoader {
    public static boolean _isLoaded;

    public static synchronized Pair getLookupFunctions() {
        boolean z;
        long[] jArrNativeGetLookupFunctions;
        if (_isLoaded) {
            z = false;
        } else {
            C20050pB.loadLibrary("mcpdynamic-mcpdynamic");
            z = true;
            _isLoaded = true;
        }
        jArrNativeGetLookupFunctions = nativeGetLookupFunctions();
        return new Pair(new Long[]{new Long(jArrNativeGetLookupFunctions[0]), new Long(jArrNativeGetLookupFunctions[1])}, Boolean.valueOf(z));
    }

    public static native long[] nativeGetLookupFunctions();
}
