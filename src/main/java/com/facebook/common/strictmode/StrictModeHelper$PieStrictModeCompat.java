package com.facebook.common.strictmode;

import android.os.Build;
import android.os.StrictMode;
import android.os.strictmode.Violation;
import kotlin.jvm.functions.Function2;
import p000X.C24750yX;
import p000X.C77673jD;

/* loaded from: classes3.dex */
public final class StrictModeHelper$PieStrictModeCompat {
    public static final StrictModeHelper$PieStrictModeCompat A00 = new StrictModeHelper$PieStrictModeCompat();

    public final boolean canPenaltySoftError() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public final StrictMode.ThreadPolicy.Builder penaltySoftError(C77673jD c77673jD, StrictMode.ThreadPolicy.Builder builder) {
        C24750yX.A0M(c77673jD, "penalty");
        C24750yX.A0M(builder, "builder");
        final Function2 function2A01 = c77673jD.A01();
        StrictMode.ThreadPolicy.Builder builderPenaltyListener = builder.penaltyListener(c77673jD.A00(), new StrictMode.OnThreadViolationListener() { // from class: X.4Vi
            @Override // android.os.StrictMode.OnThreadViolationListener
            public final void onThreadViolation(Violation violation) {
                Function2 function2 = function2A01;
                C24750yX.A0F(violation);
                function2.invoke(violation, violation);
            }
        });
        C24750yX.A0L(builderPenaltyListener, "penaltyListener(...)");
        return builderPenaltyListener;
    }

    public final StrictMode.VmPolicy.Builder penaltySoftError(C77673jD c77673jD, StrictMode.VmPolicy.Builder builder) {
        C24750yX.A0M(c77673jD, "penalty");
        C24750yX.A0M(builder, "builder");
        final Function2 function2A01 = c77673jD.A01();
        StrictMode.VmPolicy.Builder builderPenaltyListener = builder.penaltyListener(c77673jD.A00(), new StrictMode.OnVmViolationListener() { // from class: X.4Vj
            @Override // android.os.StrictMode.OnVmViolationListener
            public final void onVmViolation(Violation violation) {
                Function2 function2 = function2A01;
                C24750yX.A0F(violation);
                function2.invoke(violation, violation);
            }
        });
        C24750yX.A0L(builderPenaltyListener, "penaltyListener(...)");
        return builderPenaltyListener;
    }
}
