package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.presence.model.PresenceList;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;

/* renamed from: X.56H */
/* loaded from: classes4.dex */
public final class C56H {
    public final Context A00;
    public final C49Y A01;
    public final ECT A02;

    public C56H() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A02 = (ECT) C272118f.A01(98391);
        C24750yX.A0C(contextA00);
        this.A01 = (C49Y) C28231Dh.A01(contextA00, 65619);
    }

    public final void A00(FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.presence.ACTION_PUSH_RECEIVED");
        intentA08.putExtra("extra_message", message);
        this.A01.Cur(intentA08);
        this.A02.A00(intentA08, this.A00);
    }

    public final void A01(FbUserSession fbUserSession, PresenceList presenceList, String str, String str2, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        Intent intent = new Intent("com.facebook.presence.ACTION_PRESENCE_RECEIVED");
        intent.putExtra("extra_topic_name", str);
        intent.putExtra("extra_request_id", str2);
        ImmutableList immutableList = presenceList.A00;
        if (1000 < immutableList.size()) {
            presenceList = new PresenceList(immutableList.subList(0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        }
        intent.putExtra("extra_presence_map", presenceList);
        intent.putExtra("extra_full_list", z);
        this.A01.Cur(intent);
        this.A02.A00(intent, this.A00);
    }
}
