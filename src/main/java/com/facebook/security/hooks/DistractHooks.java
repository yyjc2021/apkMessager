package com.facebook.security.hooks;

import com.facebook.jni.HybridData;
import java.io.File;
import p000X.AbstractC10760Rg;
import p000X.AbstractC14970eT;
import p000X.C115005b3;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.EnumC114995b1;

/* loaded from: classes4.dex */
public final class DistractHooks {
    public static final C115005b3 Companion = new C115005b3();
    public static final String TAG = "SecurityDistractHooks";
    public final String blocklist;
    public final EnumC114995b1 hookProduct;
    public volatile boolean installed;
    public HybridData mHybridData;

    public DistractHooks(EnumC114995b1 enumC114995b1, String str) {
        C18P.A1I(enumC114995b1, str);
        this.hookProduct = enumC114995b1;
        this.blocklist = str;
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(int i, String str, boolean z, int i2, int i3, String str2, String str3);

    private final native boolean initLibraryLoadersHook_Android_dlopen_ext();

    private final native boolean initLibraryLoadersHook_Dlopen();

    private final void initLibraryLoadersHooksInternal(boolean z, boolean z2) {
        if (z) {
            initLibraryLoadersHook_Dlopen();
        }
        if (z2) {
            initLibraryLoadersHook_Android_dlopen_ext();
        }
    }

    private final void initMemoryAllocatorsHooksInternal(boolean z, boolean z2) {
        if (z) {
            initMemoryAllocatorsHooks_GetNewHandler();
        }
        if (z2) {
            initMemoryAllocatorsHooks_SetNewHandler();
        }
    }

    private final native boolean initMemoryAllocatorsHooks_GetNewHandler();

    private final native boolean initMemoryAllocatorsHooks_SetNewHandler();

    public final boolean InstallHooks(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, int i2, boolean z6) {
        String absolutePath = "";
        String canonicalPath = "";
        if (z6) {
            try {
                File fileA01 = AbstractC14970eT.A01(C18N.A0D(), 114712842);
                absolutePath = fileA01.getAbsolutePath();
                canonicalPath = fileA01.getCanonicalPath();
                C24750yX.A0Q(0, absolutePath, "/");
                if (!absolutePath.endsWith("/")) {
                    absolutePath = AbstractC10760Rg.A0M(absolutePath, '/');
                }
                C24750yX.A0Q(0, canonicalPath, "/");
                if (!canonicalPath.endsWith("/")) {
                    canonicalPath = AbstractC10760Rg.A0M(canonicalPath, '/');
                }
            } catch (Exception unused) {
            }
        }
        if (!z && !z2 && !z3 && !z4) {
            return false;
        }
        if (!this.installed) {
            synchronized (DistractHooks.class) {
                if (!this.installed) {
                    C20050pB.loadLibrary("securityhooks-jni");
                    int i3 = this.hookProduct.value;
                    String str = this.blocklist;
                    if (str == null || str.length() == 0) {
                        str = "";
                    }
                    HybridData hybridDataInitHybrid = initHybrid(i3, str, z5, i, i2, absolutePath, canonicalPath);
                    this.mHybridData = hybridDataInitHybrid;
                    if (hybridDataInitHybrid == null) {
                        C18960nH.A0E(TAG, "Failed to initialize hybrid data");
                        return false;
                    }
                    this.installed = true;
                    initLibraryLoadersHooksInternal(z, z2);
                    initMemoryAllocatorsHooksInternal(z3, z4);
                }
            }
        }
        return this.installed;
    }
}
