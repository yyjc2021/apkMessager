package p000X;

import android.net.Uri;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;

/* renamed from: X.GtA */
/* loaded from: classes7.dex */
public final class C35485GtA implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return ContactShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        ContactShareIntentModel contactShareIntentModel = (ContactShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(contactShareIntentModel, 0);
        ContactShareModel contactShareModel = contactShareIntentModel.A01;
        Uri uriA04 = null;
        String str = contactShareModel.A02;
        String str2 = contactShareModel.A01;
        String str3 = contactShareModel.A04;
        if (str3 != null) {
            try {
                uriA04 = C0C4.A04(str3);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        String str4 = contactShareModel.A05;
        return new C34320GIa(new C21236ADr(uriA04, str2, str, str4 != null ? str4 : null));
    }
}
