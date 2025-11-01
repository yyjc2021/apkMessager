package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class OOH extends C0RQ implements Function0 {
    public static final OOH A00 = new OOH();

    public OOH() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String strA04 = ((C30841Pv) C272118f.A01(65570)).A04(C1QL.A0B);
        return strA04 == null ? ConstantsKt.CAMERA_ID_FRONT : strA04;
    }
}
