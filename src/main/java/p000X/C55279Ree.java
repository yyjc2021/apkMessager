package p000X;

import com.facebook.presence.model.upi.AppState;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ree */
/* loaded from: classes10.dex */
public final class C55279Ree extends C0RQ implements Function0 {
    public static final C55279Ree A00 = new C55279Ree();

    public C55279Ree() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C2WV.A01("com.facebook.presence.model.upi.AppState", AppState.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2"}, new Annotation[][]{null, null, null});
    }
}
