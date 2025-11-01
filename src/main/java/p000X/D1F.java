package p000X;

import android.net.Uri;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class D1F {
    public static final Uri A00(String str) {
        Uri uri = Uri.parse(AbstractC22352AkD.A0y("%(?![0-9A-Fa-f]{1,2})").A01(AbstractC22352AkD.A0y("%5B[^%5D]*%5D").A03(AbstractC18140lj.A0Y(str, "+", " "), E37.A00), "%25"));
        C24750yX.A0C(uri);
        return uri;
    }

    public static final List A01(Uri uri) {
        if (uri != null) {
            Uri uriA00 = A00(C24750yX.A03(uri));
            List<String> queryParameters = uriA00.getQueryParameters(AbstractC93724aA.A00(468));
            List<String> queryParameters2 = uriA00.getQueryParameters(AbstractC93724aA.A00(467));
            List<String> queryParameters3 = uriA00.getQueryParameters(AbstractC93724aA.A00(469));
            List<String> queryParameters4 = C24750yX.areEqual(uriA00.getQueryParameter(AbstractC165597oP.A00(517)), ConstantsKt.CAMERA_ID_BACK) ? uriA00.getQueryParameters("source_favicons") : C17700kr.A00;
            if (queryParameters.size() == queryParameters2.size() && queryParameters2.size() == queryParameters3.size() && !queryParameters.isEmpty()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int size = queryParameters.size();
                for (int i = 0; i < size; i++) {
                    arrayListA0t.add(new AISearchSource((String) AbstractC93744aC.A0g(queryParameters, i), queryParameters2.get(i), (String) AbstractC93744aC.A0g(queryParameters3, i), null, queryParameters4.size() == queryParameters3.size() ? C18N.A0w(queryParameters4, i) : null));
                }
                return arrayListA0t;
            }
        }
        return C17700kr.A00;
    }
}
