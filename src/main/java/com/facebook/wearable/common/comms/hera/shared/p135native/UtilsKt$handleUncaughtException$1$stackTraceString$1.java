package com.facebook.wearable.common.comms.hera.shared.p135native;

import kotlin.jvm.functions.Function1;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class UtilsKt$handleUncaughtException$1$stackTraceString$1 extends C0RQ implements Function1 {
    public static final UtilsKt$handleUncaughtException$1$stackTraceString$1 INSTANCE = new UtilsKt$handleUncaughtException$1$stackTraceString$1();

    public UtilsKt$handleUncaughtException$1$stackTraceString$1() {
        super(1);
    }

    public final CharSequence invoke(StackTraceElement stackTraceElement) {
        return C24750yX.A03(stackTraceElement);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return C24750yX.A03(obj);
    }
}
