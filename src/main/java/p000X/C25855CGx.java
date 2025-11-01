package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.CGx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25855CGx extends AnonymousClass794 {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.Map] */
    @Override // p000X.AnonymousClass794
    public void A0A() {
        ThreadKey threadKey = this.A02;
        C22395Akv c22395Akv = new C22395Akv(this, 42);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A01);
        C28061Ce c28061Ce = C1DM.A6I;
        if (fbSharedPreferencesA0B.BRj(c28061Ce)) {
            try {
                Object objA07 = new Gson().A07(AbstractC93754aD.A0q(C273418w.A0B(this.A01), c28061Ce), new C32424FJr().type);
                C24750yX.A0C(objA07);
                linkedHashMapA10 = (Map) objA07;
            } catch (JSONException unused) {
            }
        }
        linkedHashMapA10.put(AbstractC93744aC.A0n(threadKey), true);
        C48c c48cA0A = C273418w.A0A(this.A01);
        c48cA0A.CkF(c28061Ce, new Gson().A08(linkedHashMapA10));
        c48cA0A.commitImmediately();
        c22395Akv.invoke(true);
    }
}
