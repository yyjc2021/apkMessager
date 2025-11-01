package com.facebook.common.iopri.loader;

import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class IoPriLoader {
    public static final boolean A00() {
        String property = System.getProperty(AnonymousClass000.A00(244));
        if (property != null) {
            return (C24750yX.A0W("1.", 1, property) || C24750yX.A0W("0.", 1, property)) ? false : true;
        }
        throw AnonymousClass001.A0O();
    }

    public static final boolean enableArtGcHack() {
        if (!A00()) {
            return false;
        }
        ArtGcHooksLoader.A00.getAndSet(true);
        return true;
    }

    public static final boolean enableDalvikGcHack() {
        if (A00()) {
            return false;
        }
        if (DalvikGcHooksLoader.A00.getAndSet(true)) {
            return true;
        }
        try {
            return DalvikGcHooksLoader.nativeInitialize();
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean load() {
        return false;
    }
}
