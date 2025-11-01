package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* renamed from: X.My8 */
/* loaded from: classes9.dex */
public final class C48256My8 {
    public final BlueServiceOperationFactory A00 = AbstractC44811L6q.A09();

    public void A00(FbUserSession fbUserSession, boolean z, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("invite_token", str);
        bundleA0G.putBoolean("is_new_install", z);
        C1ER c1erNewInstance = this.A00.newInstance("messenger_invites", bundleA0G, fbUserSession);
        c1erNewInstance.A0A = true;
        C1ER.A00(c1erNewInstance, true);
    }
}
