package p000X;

import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class EEM {
    public final JSONObject A00;

    public EEM(JSONObject jSONObject) {
        this.A00 = jSONObject;
    }

    public static C112725Qa A00(C5QZ c5qz, C5QY c5qy, Iterable iterable) throws JSONException {
        c5qz.A09(iterable);
        try {
            c5qy.A00.put(AbstractC93724aA.A00(163), c5qz.A00);
        } catch (JSONException unused) {
        }
        return new C112725Qa(c5qy.A00);
    }

    public static void A01(AbstractCollection abstractCollection, Iterator it) throws JSONException {
        Object obj;
        JSONObject jSONObject;
        MemoryMessageContext memoryMessageContext = (MemoryMessageContext) it.next();
        EZS ezs = new EZS();
        ezs.A08("message_text", memoryMessageContext.A02);
        ezs.A07("sender_id", Long.valueOf(memoryMessageContext.A00));
        List list = memoryMessageContext.A04;
        try {
            if (list == null) {
                jSONObject = ezs.A00;
                obj = JSONObject.NULL;
            } else {
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    jSONArray.put(it2.next());
                }
                jSONObject = ezs.A00;
                obj = jSONArray;
            }
            jSONObject.put("reactions", obj);
        } catch (JSONException unused) {
        }
        abstractCollection.add(new EZV(ezs.A00));
    }

    public final void A03(Enum r3, String str) {
        JSONObject jSONObject;
        Object string;
        try {
            if (r3 == null) {
                jSONObject = this.A00;
                string = JSONObject.NULL;
            } else {
                jSONObject = this.A00;
                string = r3.toString();
            }
            jSONObject.put(str, string);
        } catch (JSONException unused) {
        }
    }

    public final void A04(String str, Boolean bool) {
        try {
            if (bool == null) {
                AbstractC93734aB.A1Z(str, this.A00);
            } else {
                this.A00.put(str, bool.booleanValue());
            }
        } catch (JSONException unused) {
        }
    }

    public final void A05(String str, Integer num) {
        try {
            if (num == null) {
                AbstractC93734aB.A1Z(str, this.A00);
            } else {
                this.A00.put(str, num.intValue());
            }
        } catch (JSONException unused) {
        }
    }

    public final void A06(String str, Iterable iterable) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                jSONArray.put(((EEM) it.next()).A00);
            }
            AbstractC93734aB.A1O(this, jSONArray, str);
        } catch (JSONException unused) {
        }
    }

    public final void A07(String str, Long l) {
        A08(str, AbstractC93754aD.A0s(l));
    }

    public final void A08(String str, String str2) {
        try {
            if (str2 == null) {
                AbstractC93734aB.A1Z(str, this.A00);
            } else {
                AbstractC93734aB.A1O(this, str2, str);
            }
        } catch (JSONException unused) {
        }
    }

    public EEM(String str, JSONObject jSONObject) {
        this(jSONObject);
        if (str != null) {
            try {
                AbstractC93734aB.A1O(this, str, "__typename");
            } catch (JSONException unused) {
            }
        }
    }

    public EEM(EEM eem, String str) {
        this(eem.A00);
        try {
            AbstractC93734aB.A1O(this, str, "__typename");
        } catch (JSONException unused) {
        }
    }
}
