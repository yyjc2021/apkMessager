package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.model.Community;

/* loaded from: classes6.dex */
public final class DLG implements E7T {
    public final /* synthetic */ InterfaceC875145m A00;

    public DLG(InterfaceC875145m interfaceC875145m) {
        this.A00 = interfaceC875145m;
    }

    @Override // p000X.E7T
    public void CQG(Community community) {
        if (community != null) {
            InterfaceC875145m interfaceC875145m = this.A00;
            C24750yX.A0G(interfaceC875145m, 1);
            B3Y b3y = new B3Y();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("community", community);
            b3y.setArguments(bundleA0G);
            interfaceC875145m.DA5(b3y, B3Y.__redex_internal_original_name);
        }
    }
}
