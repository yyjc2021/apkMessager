package com.facebook.p104rp.omnigrid.marlogrid;

import com.facebook.p104rp.omnigrid.builder.GridLayoutOutputBuilder;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import p000X.C20050pB;
import p000X.C203659lA;

/* loaded from: classes5.dex */
public final class MarloGridNative {
    public static final C203659lA Companion = new C203659lA();

    static {
        C20050pB.loadLibrary("omnigridjni");
    }

    public static final native void jni_computeMarloGridLayout(GridLayoutInput gridLayoutInput, GridLayoutOutputBuilder gridLayoutOutputBuilder);
}
