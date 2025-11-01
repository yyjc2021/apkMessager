package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.F4e */
/* loaded from: classes7.dex */
public final class C32179F4e extends GSH {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    @Override // p000X.GSH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject2;
        C24750yX.A0G(fbUserSession, 3);
        C49W c49w = (C49W) C1C7.A05(fbUserSession, 65713);
        C40531pn c40531pn = (C40531pn) c49w;
        ThreadKey threadKey = c40531pn.A05;
        int i3 = c40531pn.A00;
        if (i3 == 0 || threadKey == null) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            i = 0;
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("caller_names", AnonymousClass001.A0v(immutableListM410of));
            jSONObjectA15.put("caller_ids", AnonymousClass001.A0v(immutableListM410of2));
            jSONObjectA15.put("messenger_call_type", 0);
            i2 = 1;
            jSONObject2 = jSONObjectA15;
        } else {
            boolean z = c40531pn.A0V;
            boolean z2 = c40531pn.A0S;
            c49w.Aqh();
            AbstractC272018e.A05(66728);
            Pair pairA00 = C9z0.A00(fbUserSession);
            ImmutableCollection immutableCollection = (ImmutableCollection) pairA00.first;
            ImmutableCollection immutableCollection2 = (ImmutableCollection) pairA00.second;
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("caller_names", AnonymousClass001.A0v(immutableCollection));
            jSONObjectA152.put("caller_ids", AnonymousClass001.A0v(immutableCollection2));
            jSONObjectA152.put("messenger_thread_id", C18O.A0g(threadKey));
            jSONObjectA152.put("messenger_is_group", threadKey.A1C());
            jSONObjectA152.put("messenger_call_type", z ? 1 : 0);
            if (i3 != 1) {
                if (i3 != 2) {
                    i2 = 3;
                    i = z2;
                    jSONObject2 = jSONObjectA152;
                    if (i3 == 3) {
                        i2 = 0;
                        i = z2;
                        jSONObject2 = jSONObjectA152;
                    }
                } else {
                    i2 = 2;
                    i = z2;
                    jSONObject2 = jSONObjectA152;
                }
            } else if (z2 != 0) {
            }
        }
        jSONObject2.put("messenger_call_state", i2);
        jSONObject2.put("messenger_call_direction", i);
        return ECF.A18(GSH.success(jSONObject2));
    }
}
