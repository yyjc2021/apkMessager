package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* renamed from: X.F4q */
/* loaded from: classes7.dex */
public final class C32191F4q extends GSH implements CallerContextable {
    public static final String __redex_internal_original_name = "FetchContactsRequestHandler";
    public long A00;
    public List A01;
    public final C0M4 A02 = C271818c.A00(99344);
    public final C0M4 A04 = ECG.A0C();
    public final ScheduledExecutorService A03 = (ScheduledExecutorService) C272118f.A01(16427);

    /* JADX WARN: Removed duplicated region for block: B:34:0x002a  */
    @Override // p000X.GSH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        ListenableFuture listenableFutureA0f;
        ListenableFuture listenableFutureA0o;
        if (jSONObject == null) {
            listenableFutureA0o = GSH.A01();
        } else {
            boolean zOptBoolean = jSONObject.optBoolean("is_paginated", false);
            int iOptInt = jSONObject.optInt("batch_size", -1);
            int iOptInt2 = jSONObject.optInt(AbstractC36434HSp.A00(53), -1);
            if (zOptBoolean) {
                boolean z = this.A01 != null;
                boolean zOptBoolean2 = jSONObject.optBoolean("fetch_contacts_icon_url", false);
                boolean zOptBoolean3 = jSONObject.optBoolean("use_alternative_contact_ranking", false);
                if (z) {
                    listenableFutureA0f = ECH.A0o();
                } else {
                    listenableFutureA0f = C18N.A0f();
                    this.A02.get();
                    C24750yX.A0G(fbUserSession, 0);
                    EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A03);
                    C24750yX.A0C(enumSetOf);
                    C36041h4 c36041h4 = new C36041h4(enumSetOf, -1);
                    C36051h5 c36051h5 = (C36051h5) AbstractC93754aD.A0l(99343);
                    c36051h5.A02 = c36041h4;
                    c36051h5.A01 = new EGY(listenableFutureA0f, this, 4);
                    c36051h5.A0A();
                }
                listenableFutureA0o = ECI.A0o(this.A04, new H7J(context, fbUserSession, this, C1CO.A08(), iOptInt2, iOptInt, z, zOptBoolean2, zOptBoolean3, zOptBoolean), listenableFutureA0f);
            }
        }
        return listenableFutureA0o;
    }
}
