package p000X;

import android.os.Bundle;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.service.model.ModifyThreadParams;

/* renamed from: X.FeL */
/* loaded from: classes7.dex */
public final class C32899FeL {
    public Pair A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;

    public void A00(OWE owe, InterfaceC36341HOq interfaceC36341HOq, ModifyThreadParams modifyThreadParams, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("modifyThreadParams", modifyThreadParams);
        C1ER c1erA00 = C1EO.A00(bundleA0G, this.A01, null, (BlueServiceOperationFactory) this.A02.get(), "modify_thread", -1592758473);
        if (owe != null) {
            c1erA00.A05(owe);
        }
        C1EZ c1ezA00 = C1ER.A00(c1erA00, true);
        if (str != null) {
            this.A00 = new Pair(str, c1ezA00);
        }
        C1E6.A0C(this.A03, ED8.A00(interfaceC36341HOq, this, 16), c1ezA00);
    }
}
