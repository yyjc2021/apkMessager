package p000X;

import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GM0 {
    public GM0(int i) {
    }

    public static void A00(Intent intent) {
        Set<String> queryParameterNames;
        Set<String> queryParameterNames2;
        String queryParameter;
        if (intent.getData() != null) {
            Uri data = intent.getData();
            if (data != null && data.isHierarchical() && (queryParameterNames = data.getQueryParameterNames()) != null && queryParameterNames.contains("force_in_app_browser")) {
                if (data.getBooleanQueryParameter("force_in_app_browser", false)) {
                    intent.putExtra("force_in_app_browser", true);
                }
                if (!data.isOpaque() && (queryParameterNames2 = data.getQueryParameterNames()) != null) {
                    Uri.Builder builderClearQuery = data.buildUpon().clearQuery();
                    Iterator<String> it = queryParameterNames2.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        if (!strA0h.equals("force_in_app_browser") && (queryParameter = data.getQueryParameter(strA0h)) != null) {
                            builderClearQuery.appendQueryParameter(strA0h, queryParameter);
                        }
                    }
                    data = builderClearQuery.build();
                }
                intent.setData(data);
            }
            Uri data2 = intent.getData();
            if (data2 != null) {
                if (C53A.A04(data2)) {
                    Uri uriA02 = GST.A02(data2, 7, false);
                    if (uriA02 == null) {
                        data2 = null;
                    } else {
                        Set<String> queryParameterNames3 = uriA02.getQueryParameterNames();
                        Uri.Builder builderClearQuery2 = uriA02.buildUpon().clearQuery();
                        Iterator<String> it2 = queryParameterNames3.iterator();
                        while (it2.hasNext()) {
                            String strA0h2 = AnonymousClass001.A0h(it2);
                            if (!strA0h2.equals(MDp.__redex_internal_original_name)) {
                                builderClearQuery2.appendQueryParameter(strA0h2, uriA02.getQueryParameter(strA0h2));
                            }
                        }
                        data2 = builderClearQuery2.build();
                    }
                }
                intent.setData(data2);
            }
        }
    }

    public GM0() {
    }
}
