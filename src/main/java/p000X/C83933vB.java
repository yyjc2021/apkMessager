package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.3vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83933vB {
    public final C0M4 A01 = C271818c.A00(16698);
    public final Context A00 = FbInjector.A00();

    public static String A00(Intent intent) {
        return (intent == null || intent.getData() == null || intent.getData().getQueryParameter("u") == null) ? "" : intent.getData().getQueryParameter("u");
    }

    public static boolean A01(Intent intent) {
        return (intent == null || intent.getData() == null || intent.getData().getQueryParameter("u") == null || intent.getData().getQueryParameter("n") == null || !ConstantsKt.CAMERA_ID_BACK.equals(intent.getData().getQueryParameter("ocl"))) ? false : true;
    }
}
