package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.LinkedHashMultimap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GPU {
    public final C32923Feu A00 = (C32923Feu) AbstractC93744aC.A0b(100396);

    public static JSONObject A00(FbUserSession fbUserSession, GPU gpu, LinkedHashMultimap linkedHashMultimap) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator it = linkedHashMultimap.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            Iterator it2 = linkedHashMultimap.AWR(threadKeyA0m).iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(it2);
                if (messageA0h == null || i2 != linkedHashMultimap.AWR(threadKeyA0m).size() - 1) {
                    jSONObjectA152.put(Integer.toString(i2), gpu.A00.A00(fbUserSession, messageA0h));
                    i2++;
                } else {
                    String str = messageA0h.A1f;
                    jSONObjectA152.put("oldest", (str == null || !str.equals(threadKeyA0m.A0z())) ? gpu.A00.A00(fbUserSession, messageA0h) : "sentinel");
                }
            }
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            jSONObjectA153.put("thread_key", threadKeyA0m.toString());
            jSONObjectA153.put("messages", jSONObjectA152);
            jSONObjectA15.put(Integer.toString(i), jSONObjectA153);
            i++;
        }
        return jSONObjectA15;
    }

    public static JSONObject A01(FbUserSession fbUserSession, GPU gpu, List list) throws JSONException {
        Object string;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it.next();
            if (interfaceC22329Ajq instanceof C181488gO) {
                string = gpu.A00.A00(fbUserSession, ((C181488gO) interfaceC22329Ajq).A03);
                if (string == null) {
                    string = AnonymousClass001.A15();
                }
            } else {
                string = interfaceC22329Ajq.toString();
            }
            jSONObjectA15.put(Integer.toString(i), string);
            i++;
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("thread_rows", jSONObjectA15);
        return jSONObjectA152;
    }
}
