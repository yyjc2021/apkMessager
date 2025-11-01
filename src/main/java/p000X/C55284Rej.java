package p000X;

import com.facebook.presence.model.upi.PresenceResponseType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Rej */
/* loaded from: classes10.dex */
public final class C55284Rej extends C0RQ implements Function0 {
    public static final C55284Rej A00 = new C55284Rej();

    public C55284Rej() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C2WV.A01("com.facebook.presence.model.upi.PresenceResponseType", PresenceResponseType.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2", "3", "4"}, new Annotation[][]{null, null, null, null, null});
    }
}
