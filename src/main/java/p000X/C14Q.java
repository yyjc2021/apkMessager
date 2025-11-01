package p000X;

import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Q */
/* loaded from: classes.dex */
public final class C14Q {
    public int A00;
    public C11T A01;
    public String A02;
    public List A03;
    public TreeSet A04;

    public synchronized C14R A00(C14R c14r) {
        Iterator it = A01().iterator();
        while (it.hasNext()) {
            C14R c14r2 = (C14R) it.next();
            if (c14r2.equals(c14r)) {
                return c14r2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized TreeSet A01() {
        TreeSet treeSet;
        C11T c11t;
        C14R c14r;
        boolean z;
        treeSet = this.A04;
        if (treeSet.isEmpty() && (c11t = this.A01) != null) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(c11t.getString(this.A02, "")).optJSONArray("address_entries");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String string = jSONArrayOptJSONArray.getString(i);
                        if (TextUtils.isEmpty(string)) {
                            c14r = null;
                        } else {
                            JSONObject jSONObject = new JSONObject(string);
                            c14r = new C14R();
                            c14r.A02 = jSONObject.optString(TraceFieldType.HostName);
                            c14r.A01 = jSONObject.optInt("priority");
                            c14r.A00 = jSONObject.optInt("fail_count");
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("address_list_data");
                            if (jSONArrayOptJSONArray2 != null) {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(jSONArrayOptJSONArray2.length());
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    if (!jSONArrayOptJSONArray2.isNull(i2)) {
                                        arrayListA0u.add(jSONArrayOptJSONArray2.getString(i2));
                                    }
                                }
                                c14r.A04 = arrayListA0u;
                            }
                        }
                        AnonymousClass066.A00(c14r);
                        List list = c14r.A04;
                        if (list == null || list.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                            if (c14r.A00().isEmpty()) {
                            }
                        }
                        if (z) {
                            A03(c14r);
                        }
                    }
                }
            } catch (JSONException e) {
                C18960nH.A0Q("AddressEntries", e, "Cannot create JSONObject from rawJson");
            }
        }
        return treeSet;
    }

    public synchronized void A02() {
        List list = this.A03;
        list.clear();
        Iterator it = A01().iterator();
        while (it.hasNext()) {
            list.add((C14R) it.next());
        }
        C11T c11t = this.A01;
        if (c11t != null) {
            try {
                C11S c11sAQE = c11t.AQE();
                String str = this.A02;
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                List<C14R> list2 = this.A03;
                if (list2 != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (C14R c14r : list2) {
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA152.putOpt(TraceFieldType.HostName, c14r.A02);
                        jSONObjectA152.put("priority", c14r.A01);
                        jSONObjectA152.put("fail_count", c14r.A00);
                        if (c14r.A04 != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            Iterator it2 = c14r.A04.iterator();
                            while (it2.hasNext()) {
                                jSONArray2.put(it2.next());
                            }
                            jSONObjectA152.put("address_list_data", jSONArray2);
                        }
                        jSONArray.put(jSONObjectA152.toString());
                    }
                    jSONObjectA15.put("address_entries", jSONArray);
                }
                c11sAQE.CkG(str, jSONObjectA15.toString());
                c11sAQE.AGz();
            } catch (JSONException e) {
                C18960nH.A0Q("AddressEntries", e, "Could not serialize addressEntries");
            }
        }
    }

    public synchronized void A03(C14R c14r) {
        TreeSet treeSet = this.A04;
        if (treeSet.size() >= this.A00) {
            treeSet.pollLast();
        }
        treeSet.add(c14r);
    }

    public synchronized void A04(C14R c14r, C14R c14r2) {
        this.A04.remove(c14r);
        A03(c14r2);
    }
}
