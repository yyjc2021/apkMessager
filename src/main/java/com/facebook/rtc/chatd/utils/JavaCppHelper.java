package com.facebook.rtc.chatd.utils;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C42151sz;
import p000X.C47375Mh6;
import p000X.C47514Mjb;

/* loaded from: classes9.dex */
public final class JavaCppHelper {
    public static final C47375Mh6 Companion = new C47375Mh6();

    static {
        synchronized (C47514Mjb.class) {
            if (!C47514Mjb.A00) {
                C42151sz.A00();
                C20050pB.loadLibrary("chatdutils");
                C47514Mjb.A00 = true;
            }
        }
    }

    private final native ArrayList convertPackedParamsToArrayListNative(McfReference mcfReference);

    public final ArrayList convertPackedParamsToArrayList(McfReference mcfReference) {
        C24750yX.A0G(mcfReference, 0);
        return convertPackedParamsToArrayListNative(mcfReference);
    }
}
