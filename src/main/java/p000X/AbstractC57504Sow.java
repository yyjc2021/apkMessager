package p000X;

import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Sow, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57504Sow {
    public static final boolean A00(ThreadSummary threadSummary, Capabilities capabilities, C33901cz c33901cz) {
        ThreadKey threadKey;
        Community community;
        C18P.A1J(capabilities, c33901cz);
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null || AbstractC165617oR.A0j(threadKey) == null || !capabilities.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS) || (community = (Community) c33901cz.A01(Community.class)) == null || AbstractC26328Cbf.A00(community)) {
            return false;
        }
        HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
        return (AbstractC181978hM.A01(heterogeneousMapB06) || AbstractC181978hM.A00(heterogeneousMapB06)) ? false : true;
    }
}
