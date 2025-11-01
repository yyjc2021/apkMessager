package com.facebook.p104rp.omnigrid.arlogrid;

import com.facebook.p104rp.omnigrid.builder.GridLayoutOutputBuilder;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import p000X.C20050pB;
import p000X.C203649l9;

/* loaded from: classes5.dex */
public final class ArloGridNative {
    public static final C203649l9 Companion = new C203649l9();

    static {
        C20050pB.loadLibrary("omnigridjni");
    }

    public static final native void jni_computeArloGridLayout(GridLayoutInput gridLayoutInput, GridLayoutOutputBuilder gridLayoutOutputBuilder);
}
