package com.facebook.secure.strictmodedi;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC16250gj;
import p000X.C02V;
import p000X.C02W;
import p000X.C16320gt;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.InterfaceC90234Iy;

/* loaded from: classes.dex */
public final class StrictModeDI {
    public static final List SANITISED_VIOLATION_TYPES;
    public static final String empty = "null";
    public static final C02V Companion = new C02V();
    public static final Executor executor = C02W.A00;
    public static final List EXCLUDED_VIOLATIONS = AbstractC16250gj.A1H("0x00000000 45 00", "0x00000000 60");

    public final void initiliazeStrictMode(Context context) {
        C24750yX.A0G(context, 0);
        if (C16320gt.A01(context).A7a) {
            try {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
                builder.detectCleartextNetwork();
                builder.detectFileUriExposure();
                builder.detectContentUriWithoutPermission();
                if (Build.VERSION.SDK_INT >= 31) {
                    builder.detectUnsafeIntentLaunch();
                }
                StrictMode.setVmPolicy(builder.penaltyListener(executor, C02V.A01(fbUserSessionA06)).build());
            } catch (Exception unused) {
            }
        }
    }

    static {
        List listSingletonList = Collections.singletonList("android.os.strictmode.CleartextNetworkViolation");
        C24750yX.A0C(listSingletonList);
        SANITISED_VIOLATION_TYPES = listSingletonList;
    }
}
