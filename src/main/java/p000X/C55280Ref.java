package p000X;

import com.facebook.presence.model.upi.PresenceDataStatus;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ref, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55280Ref extends C0RQ implements Function0 {
    public static final C55280Ref A00 = new C55280Ref();

    public C55280Ref() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C2WV.A01("com.facebook.presence.model.upi.PresenceDataStatus", PresenceDataStatus.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK}, new Annotation[][]{null, null});
    }
}
