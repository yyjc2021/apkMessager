package com.facebook.wearable.common.comms.hera.shared.soloader;

import p000X.AbstractC36437HSs;
import p000X.C13850cW;
import p000X.C18N;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class HeraNativeLoader {
    public static final HeraNativeLoader INSTANCE = new HeraNativeLoader();
    public static HeraNativeFlavor flavor;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HeraNativeFlavor.values().length];
            try {
                AbstractC36437HSs.A1T(HeraNativeFlavor.LATEST, iArr);
            } catch (NoSuchFieldError unused) {
            }
            try {
                AbstractC36437HSs.A1U(HeraNativeFlavor.STAGING, iArr);
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final synchronized void load() {
        String str;
        HeraNativeFlavor heraNativeFlavor = flavor;
        if (heraNativeFlavor == null) {
            throw new C13850cW("Flavor must be set before loading native library!");
        }
        int iOrdinal = heraNativeFlavor.ordinal();
        if (iOrdinal == 0) {
            str = "heraRsysLatest";
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            str = "heraRsysStaging";
        }
        C20050pB.loadLibrary(str);
    }

    public final synchronized void setFlavor(HeraNativeFlavor heraNativeFlavor) {
        C24750yX.A0G(heraNativeFlavor, 0);
        flavor = heraNativeFlavor;
    }

    public final synchronized void waitForNativeLibraryLoading() {
    }
}
