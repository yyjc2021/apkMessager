package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.OFu */
/* loaded from: classes9.dex */
public final class RunnableC50186OFu implements Runnable {
    public static final String __redex_internal_original_name = "BrowserReportingOrchestrator$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48641NDw A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public RunnableC50186OFu(FbUserSession fbUserSession, C48641NDw c48641NDw, String str, String str2, String str3, String str4, List list) {
        this.A01 = c48641NDw;
        this.A04 = str;
        this.A00 = fbUserSession;
        this.A05 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A06 = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // java.lang.Runnable
    public void run() throws JSONException {
        ?? A1R;
        List listSubList;
        int i;
        int i2;
        MOR mor;
        GraphQlCallInput ezi = new EZI(25);
        ezi.A0A("iab_report_id", this.A04);
        C48641NDw c48641NDw = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = this.A05;
        SettableFuture settableFutureA00 = C48641NDw.A00(c48641NDw, str);
        String str2 = this.A02;
        SettableFuture settableFutureA002 = C48641NDw.A00(c48641NDw, str2);
        int iA08 = C18N.A08(C1CO.A08(), 36595805716548457L);
        String str3 = this.A03;
        if (str3 == null) {
            listSubList = AnonymousClass001.A0t();
        } else {
            try {
                JSONObject jSONObjectA18 = C18N.A18(str3);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator<String> itKeys = jSONObjectA18.keys();
                C24750yX.A0C(itKeys);
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    JSONObject jSONObject = jSONObjectA18.getJSONObject(strA0h);
                    try {
                        i = jSONObject.getInt(Property.ICON_TEXT_FIT_WIDTH);
                        i2 = jSONObject.getInt(Property.ICON_TEXT_FIT_HEIGHT);
                    } catch (Exception unused) {
                    }
                    if (linkedHashMapA10.containsKey(strA0h)) {
                        mor = (MOR) linkedHashMapA10.get(strA0h);
                        MOR mor2 = new MOR();
                        int i3 = i * i2;
                        mor2.A00 = i3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (mor != null) {
                            if (i3 > mor.A00) {
                                mor = mor2;
                            }
                        }
                    } else {
                        mor = new MOR();
                        mor.A00 = i * i2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    linkedHashMapA10.put(strA0h, mor);
                }
                List listA00 = C50194OGc.A00(AbstractC20990qt.A0J(linkedHashMapA10), 7);
                A1R = AnonymousClass177.A1R(listA00);
                Iterator it = listA00.iterator();
                while (it.hasNext()) {
                    A1R.add(AbstractC22353AkE.A12(it).first);
                }
            } catch (Exception unused2) {
                A1R = C17700kr.A00;
            }
            listSubList = A1R.subList(0, Math.min(iA08, A1R.size()));
        }
        listSubList.size();
        SettableFuture settableFutureA0f = C18N.A0f();
        if (listSubList.isEmpty()) {
            settableFutureA0f.set(null);
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = listSubList.iterator();
            while (it2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it2);
                C48683NKe c48683NKe = (C48683NKe) c48641NDw.A03.get();
                Context context = c48641NDw.A00;
                C24750yX.A0I(strA0h2, context);
                SettableFuture settableFutureA0f2 = C18N.A0f();
                C273418w.A0E(c48683NKe.A00).execute(new RunnableC50141OEb(context, c48683NKe, settableFutureA0f2, strA0h2));
                arrayListA0t.add(settableFutureA0f2);
            }
            C1E6.A0C(c48641NDw.A02, L9u.A00(settableFutureA0f, c48641NDw, 7), C1E6.A01(arrayListA0t));
        }
        try {
            try {
                C53928Qj7 c53928Qj7 = (C53928Qj7) settableFutureA00.get();
                if (c53928Qj7 != null) {
                    ezi.A0A("screenshot_file_handle", c53928Qj7.A05);
                }
                C53928Qj7 c53928Qj72 = (C53928Qj7) settableFutureA002.get();
                if (c53928Qj72 != null) {
                    ezi.A0A("raw_html_file_handle", c53928Qj72.A05);
                }
                List<MQ8> list = (List) settableFutureA0f.get();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                if (list != null) {
                    for (MQ8 mq8 : list) {
                        if (mq8 != null) {
                            arrayListA0t2.add(mq8.A00.A05);
                            arrayListA0t3.add(mq8.A01);
                        }
                    }
                }
                if (arrayListA0t2.isEmpty()) {
                    arrayListA0t2 = null;
                }
                ezi.A0B("images", arrayListA0t2);
                if (arrayListA0t3.isEmpty()) {
                    arrayListA0t3 = null;
                }
                ezi.A0B("images_urls", arrayListA0t3);
                List list2 = this.A06;
                if (!list2.isEmpty()) {
                    ezi.A0A("report_reason", AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list2));
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(ezi, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45524LfM.class, "IabReportSubmitMutation", null, "input", "fbandroid", 132496856, 384, 1072291255L, 1072291255L, false, true));
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lLA02, 718770159051174L);
                c1obA02.A04(c99824lLA02).get();
            } catch (Exception e) {
                C18960nH.A0J("BrowserReportingOrchestrator", "Unable to submit screenshot for report", e);
            }
        } finally {
            if (str != null) {
                AbstractC44811L6q.A1O(str);
            }
            if (str2 != null) {
                AbstractC44811L6q.A1O(str2);
            }
        }
    }
}
