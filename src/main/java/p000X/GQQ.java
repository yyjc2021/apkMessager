package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GQQ {
    public final C273418w A00 = ECG.A0G();

    private final AbstractC62122ri A00(EnumC28011By enumC28011By, ThreadKey threadKey, String str, String str2, String str3) {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30493EPy.A00(ECH.A08(this.A00)), str);
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A08("thread_id", threadKey.A0w());
            abstractC62122riA0G.A09("thread_key", threadKey.A0y());
            abstractC62122riA0G.A09("conformed_thread_id", threadKey.A0y());
            abstractC62122riA0G.A09("folder_type", enumC28011By.toString());
            abstractC62122riA0G.A0A("is_group_thread", C18O.A1W(C2M9.A0D, threadKey.A06));
            abstractC62122riA0G.A09(AbstractC93724aA.A00(201), str3);
            abstractC62122riA0G.A09("surface", str2);
            abstractC62122riA0G.A0A("using_unblocked_composer", true);
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "message_requests");
        }
        return abstractC62122riA0G;
    }

    public static final void A01(EnumC28011By enumC28011By, GQQ gqq, ImmutableList immutableList, String str, String str2) throws JSONException {
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30493EPy.A00(ECH.A08(gqq.A00)), str);
        if (abstractC62122riA0G.A0C()) {
            JSONArray jSONArray = new JSONArray();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("thread_id", threadKeyA0m.A0w());
                jSONObjectA15.put("thread_key", threadKeyA0m.A0y());
                jSONObjectA15.put("conformed_thread_id", threadKeyA0m.A0y());
                jSONArray.put(jSONObjectA15);
            }
            abstractC62122riA0G.A05(jSONArray, "threads");
            abstractC62122riA0G.A07("number_of_threads", immutableList.size());
            abstractC62122riA0G.A09("surface", str2);
            abstractC62122riA0G.A09("folder_type", enumC28011By.toString());
            abstractC62122riA0G.A03();
        }
    }

    public final void A02(EnumC28011By enumC28011By, ThreadKey threadKey, String str, String str2) {
        C18P.A1J(threadKey, str2);
        AbstractC62122ri abstractC62122riA00 = A00(enumC28011By, threadKey, C18M.A00(1577), str, str2);
        if (abstractC62122riA00.A0C()) {
            abstractC62122riA00.A03();
        }
    }

    @NeverInline
    public final void A03(EnumC28011By enumC28011By, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0G(str2, 3);
        AbstractC62122ri abstractC62122riA00 = A00(enumC28011By, threadKey, C18M.A00(1584), str, str2);
        if (abstractC62122riA00.A0C()) {
            abstractC62122riA00.A03();
        }
    }
}
