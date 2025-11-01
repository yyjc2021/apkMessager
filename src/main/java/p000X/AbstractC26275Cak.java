package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.Cak, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26275Cak {
    public static final List A00(CKV ckv) {
        List listSingletonList;
        int iOrdinal = ckv.ordinal();
        if (iOrdinal == 9 || iOrdinal == 11) {
            listSingletonList = Collections.singletonList("AI_STUDIO_ENGAGEMENT_NUX_CONSENT");
        } else {
            if (iOrdinal != 10) {
                if (iOrdinal != 15) {
                    return null;
                }
                return AbstractC165617oR.A0y("AI_STUDIO_ENGAGEMENT_NUX_CONSENT", "AI_STUDIO_CREATION_NUX_CONSENT");
            }
            listSingletonList = Collections.singletonList("AI_STUDIO_CREATION_NUX_CONSENT");
        }
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }
}
