package p000X;

import com.facebook.presence.model.upi.PresenceWriteRequestType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rek, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55285Rek extends C0RQ implements Function0 {
    public static final C55285Rek A00 = new C55285Rek();

    public C55285Rek() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C2WV.A01("com.facebook.presence.model.upi.PresenceWriteRequestType", PresenceWriteRequestType.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2"}, new Annotation[][]{null, null, null});
    }
}
