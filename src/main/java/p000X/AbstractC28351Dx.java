package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1Dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC28351Dx {
    public static final boolean A00;
    public static final boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    static {
        boolean z;
        if (!Boolean.getBoolean("is_perf_testing")) {
            z = ConstantsKt.CAMERA_ID_BACK.equals(AbstractC12590aM.A02("persist.facebook.LogPerf"));
        }
        A01 = z;
        A00 = Boolean.valueOf(AbstractC12590aM.A02("qpl_recorder_enabled")).booleanValue();
    }
}
