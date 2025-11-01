package p000X;

import com.facebook.livequery.auxiliary.LiveQueryClientInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ij */
/* loaded from: classes4.dex */
public abstract class AbstractC154227Ij extends AbstractC878046y {
    public static final LiveQueryClientInfo A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        LiveQueryClientInfo liveQueryClientInfo = new LiveQueryClientInfo();
        liveQueryClientInfo.kinjector = c1AeA0D;
        liveQueryClientInfo.viewerContextManager$delegate = C273318u.A03(c1AeA0D.A00.A00, 65552);
        liveQueryClientInfo.uniqueIdForDeviceHolder$delegate = C273518x.A00(114698);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return liveQueryClientInfo;
    }
}
