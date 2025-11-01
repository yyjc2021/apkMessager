package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.5QW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5QW implements InterfaceC163037jn {
    @Override // p000X.InterfaceC163037jn
    public /* bridge */ /* synthetic */ void DCQ(ThreadKey threadKey, Long l) {
        long jLongValue = l.longValue();
        if (ThreadKey.A0Y(threadKey)) {
            PlatformLogger.platformEventStructuredLoggerFBNStartS2SFlowForMedia(jLongValue, 0, "sticker_plugin", null);
            PlatformLogger.platformEventStructuredLoggerFBNAddS2SStrAnnotationForMedia(jLongValue, 0, "at", ConstantsKt.CAMERA_ID_BACK);
        }
    }
}
