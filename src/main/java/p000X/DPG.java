package p000X;

import com.facebook.messaging.communitymessaging.model.Community;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DPG implements InterfaceC30116E9c {
    public static final DPG A00 = new DPG();
    public static final AnonymousClass289 A01 = BVn.A01;

    @Override // p000X.InterfaceC30116E9c
    public AnonymousClass289 Auy() {
        return A01;
    }

    @Override // p000X.InterfaceC30116E9c
    public /* bridge */ /* synthetic */ InterfaceC30046E6j B0F(C33901cz c33901cz, int i) {
        C24750yX.A0G(c33901cz, 1);
        Community community = (Community) c33901cz.A02(null, Community.class);
        if (community == null) {
            return null;
        }
        boolean z = community.A0b;
        BVn bVn = new BVn();
        bVn.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bVn;
    }
}
