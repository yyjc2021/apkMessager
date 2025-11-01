package com.facebook.msys.dasm;

import android.content.Context;
import android.content.res.AssetManager;
import p000X.C20050pB;
import p000X.C33021bA;

/* loaded from: classes2.dex */
public class DasmSupportHelper {
    public static volatile Context sContext;

    static {
        synchronized (C33021bA.class) {
            if (!C33021bA.A00) {
                C20050pB.loadLibrary("msysjnidasm");
                C33021bA.A00 = true;
            }
        }
    }

    public static AssetManager assets() {
        if (sContext != null) {
            return sContext.getAssets();
        }
        return null;
    }
}
