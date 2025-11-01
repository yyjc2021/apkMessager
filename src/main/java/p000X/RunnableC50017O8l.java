package p000X;

import android.util.Pair;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.O8l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50017O8l implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSDKController$4";
    public final /* synthetic */ NQ6 A00;

    public RunnableC50017O8l(NQ6 nq6) {
        this.A00 = nq6;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        NQ6 nq6 = this.A00;
        List<Pair> list = nq6.A0P;
        for (Pair pair : list) {
            NQ6.A09(nq6, (String) pair.first, (JSONObject) pair.second);
        }
        list.clear();
        List<Pair> list2 = nq6.A0O;
        for (Pair pair2 : list2) {
            NQ6.A08(nq6, (String) pair2.first, (List) pair2.second);
        }
        list2.clear();
    }
}
