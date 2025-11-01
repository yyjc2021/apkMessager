package p000X;

import android.util.Pair;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* loaded from: classes7.dex */
public final class GF3 {
    public static QJ4 A00() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        Pair pair = new Pair(Integer.valueOf((int) mobileConfigUnsafeContext.AxI(36597257415757576L)), Integer.valueOf((int) mobileConfigUnsafeContext.AxI(36597257415560965L)));
        Integer numValueOf = Integer.valueOf(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
        return new QJ4(pair, new Pair(numValueOf, 737280), new Pair(numValueOf, 737280));
    }
}
