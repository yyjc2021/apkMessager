package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.gson.Gson;
import java.util.Map;

/* renamed from: X.Cg3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26578Cg3 {
    public static final void A00(Context context, ThreadKey threadKey, String str, boolean z) {
        C24750yX.A0G(str, 1);
        AbstractC165617oR.A1T(AbstractC22359AkK.A0s(context), 2132019353);
        if (!z || threadKey == null) {
            return;
        }
        D4R d4r = (D4R) AbstractC272018e.A05(82911);
        AbstractC93754aD.A13(context);
        Map mapA00 = D4R.A00(d4r);
        mapA00.put(threadKey.toString(), str);
        C48c c48cA0A = C273418w.A0A(d4r.A01);
        C273418w.A0G(d4r.A00);
        c48cA0A.CkF(C1DM.A0C, new Gson().A08(mapA00));
        c48cA0A.commit();
    }
}
