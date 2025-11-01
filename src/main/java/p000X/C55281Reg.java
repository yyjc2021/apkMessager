package p000X;

import com.facebook.presence.model.upi.PresencePollingMode;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Reg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55281Reg extends C0RQ implements Function0 {
    public static final C55281Reg A00 = new C55281Reg();

    public C55281Reg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C2WV.A01("com.facebook.presence.model.upi.PresencePollingMode", PresencePollingMode.values(), new String[]{ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2"}, new Annotation[][]{null, null, null});
    }
}
