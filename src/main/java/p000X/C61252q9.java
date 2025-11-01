package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.tigon.requestprioritization.FBHttpPriorityContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2q9 */
/* loaded from: classes2.dex */
public final class C61252q9 {
    public static final FBHttpPriorityContext A00(C61402qR c61402qR) {
        Map map;
        C24750yX.A0G(c61402qR, 0);
        HashMap map2 = new HashMap();
        CallerContext callerContext = c61402qR.A06;
        if (callerContext != null && (map = callerContext.A06) != null) {
            map2.putAll(new C52792Wy(map));
        }
        String str = (String) map2.get("surface");
        if (str == null) {
            str = "";
        }
        C61252q9 c61252q9 = FBHttpPriorityContext.Companion;
        return new FBHttpPriorityContext(c61402qR.A09, c61402qR.A0A, str, C24750yX.areEqual(map2.get("is_e2ee_critical_media"), ConstantsKt.CAMERA_ID_BACK), C24750yX.areEqual(map2.get("urgent_media"), ConstantsKt.CAMERA_ID_BACK));
    }
}
