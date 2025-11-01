package p000X;

import com.facebook.presence.model.upi.PresenceReadRequestType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Reh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55282Reh extends C0RQ implements Function0 {
    public static final C55282Reh A00 = new C55282Reh();

    public C55282Reh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C2WV.A01("com.facebook.presence.model.upi.PresenceReadRequestType", PresenceReadRequestType.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK}, new Annotation[][]{null, null});
    }
}
