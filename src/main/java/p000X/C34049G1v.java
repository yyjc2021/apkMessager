package p000X;

import com.facebook.common.util.TriState;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.G1v */
/* loaded from: classes7.dex */
public final class C34049G1v {
    public final FWL A00;
    public final JST A01;
    public final C273418w A02 = C273318u.A00(82761);

    public C34049G1v() {
        FWL fwl = new FWL();
        fwl.A02 = false;
        fwl.A01 = ConstantsKt.CAMERA_ID_FRONT;
        fwl.A00 = ConstantsKt.CAMERA_ID_FRONT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = fwl;
        this.A01 = new JST(TriState.NO, fwl, C17700kr.A00, 0);
    }
}
