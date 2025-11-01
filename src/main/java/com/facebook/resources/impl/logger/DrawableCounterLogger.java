package com.facebook.resources.impl.logger;

import android.content.res.Resources;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.C0JZ;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C56332fO;

/* loaded from: classes2.dex */
public final class DrawableCounterLogger {
    public int A00;
    public C56332fO A01;
    public final C273418w A03 = C273518x.A00(16436);
    public final C273418w A05 = C273518x.A00(65574);
    public final C273418w A04 = C273518x.A00(16795);
    public final Object A06 = new Object();
    public Map A02 = new HashMap();

    public static final void A00(final DrawableCounterLogger drawableCounterLogger) {
        synchronized (drawableCounterLogger.A06) {
            if (drawableCounterLogger.A00 >= 500) {
                final C56332fO c56332fO = drawableCounterLogger.A01;
                if (c56332fO != null && C0JZ.A00(c56332fO)) {
                    final Map map = drawableCounterLogger.A02;
                    if (map.size() != 0 && C0JZ.A00(c56332fO)) {
                        C273418w.A0E(drawableCounterLogger.A03).execute(new Runnable() { // from class: X.3ZM
                            public static final String __redex_internal_original_name = "DrawableCounterLogger$log$1";

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONArray jSONArray = new JSONArray();
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    C70113Ji c70113Ji = (C70113Ji) entryA13.getKey();
                                    int iA01 = AnonymousClass001.A01(entryA13.getValue());
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    try {
                                        String str = c70113Ji.A01;
                                        if (str != null) {
                                            jSONObjectA15.put("endpoint", str);
                                        }
                                        Resources resources = (Resources) C273418w.A0D(drawableCounterLogger.A05);
                                        int i = c70113Ji.A00;
                                        jSONObjectA15.put("name", resources.getResourceEntryName(i));
                                        jSONObjectA15.put("count", iA01);
                                        jSONObjectA15.put("resource_id", i);
                                        jSONArray.put(jSONObjectA15);
                                    } catch (Resources.NotFoundException | JSONException unused) {
                                    }
                                }
                                if (jSONArray.length() != 0) {
                                    String strA03 = C24750yX.A03(jSONArray);
                                    C56332fO c56332fO2 = c56332fO;
                                    c56332fO2.A0C("asset_counts", strA03);
                                    c56332fO2.Beo();
                                }
                            }
                        });
                    }
                    drawableCounterLogger.A02 = new HashMap(drawableCounterLogger.A02.size());
                    drawableCounterLogger.A00 = 0;
                }
                drawableCounterLogger.A01 = null;
            }
        }
    }
}
