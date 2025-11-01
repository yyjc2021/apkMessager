package p000X;

import android.app.ActivityThread;
import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3MU */
/* loaded from: classes2.dex */
public final class C3MU {
    public LinkedList A01;
    public final /* synthetic */ C95384dP A03;
    public long A00 = 0;
    public JSONObject A02 = null;

    public C3MU(C95384dP c95384dP) {
        this.A03 = c95384dP;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x008b: IGET (r0 I:X.4dP) = (r3 I:X.3MU) X.3MU.A03 X.4dP, block:B:59:0x008b */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.3MU] */
    public static JSONObject A00(C3MU c3mu, Object obj, LinkedList linkedList, long j) throws JSONException {
        ?? r3;
        Object objA01;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            String strA0Y = AnonymousClass001.A0Y(obj);
            jSONObjectA15.put("_type", strA0Y);
            jSONObjectA15.put("_size", j);
            if (obj instanceof Bundle) {
                Bundle bundle = (Bundle) obj;
                if (!A02(bundle)) {
                    c3mu.A01(bundle, linkedList, jSONObjectA15, j);
                    return jSONObjectA15;
                }
                if (A02(bundle)) {
                    Object obj2 = bundle.get("state");
                    obj2.getClass();
                    Object objA012 = C04T.A00(ActivityThread.currentActivityThread().getApplication()).A01(obj2, "mClassName");
                    if (objA012 == null) {
                        objA012 = "FailedToGetFragmentClassName";
                    }
                    linkedList.addFirst(objA012);
                    if (!bundle.containsKey("childFragmentManager") && j > c3mu.A00) {
                        c3mu.A00 = j;
                        c3mu.A01 = new LinkedList(linkedList);
                    }
                    c3mu.A01(bundle, linkedList, jSONObjectA15, j);
                    linkedList.removeFirst();
                    return jSONObjectA15;
                }
            } else if (strA0Y.equals("androidx.fragment.app.FragmentState") && (objA01 = C04T.A00(ActivityThread.currentActivityThread().getApplication()).A01(obj, "mClassName")) != null) {
                jSONObjectA15.put("mClassName", objA01);
            }
            return jSONObjectA15;
        } catch (JSONException e) {
            r3.A03.A08(e);
            return jSONObjectA15;
        }
    }

    private void A01(Bundle bundle, LinkedList linkedList, JSONObject jSONObject, long j) {
        Object obj;
        long j2 = j;
        try {
            Bundle bundle2 = new Bundle(bundle);
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                Object obj2 = bundle2.get(strA0h);
                bundle2.remove(strA0h);
                long jA00 = C95384dP.A00(bundle2);
                long j3 = j2 - jA00;
                if (obj2 != null) {
                    if (j3 > 10240 || A02(bundle) || ((obj = bundle.get("state")) != null && AnonymousClass001.A0Y(obj).equals("androidx.fragment.app.FragmentManagerState"))) {
                        jSONObject.put(strA0h, A00(this, obj2, linkedList, j3));
                    } else {
                        jSONArray.put(strA0h);
                    }
                }
                j2 = jA00;
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("_small", jSONArray);
            }
        } catch (Throwable th) {
            this.A03.A08(th);
        }
    }

    public static boolean A02(Bundle bundle) {
        Object obj = bundle.get("state");
        return obj != null && AnonymousClass001.A0Y(obj).equals("androidx.fragment.app.FragmentState");
    }
}
