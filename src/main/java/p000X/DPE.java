package p000X;

import com.facebook.messaging.communitymessaging.model.Community;

/* loaded from: classes6.dex */
public final class DPE implements InterfaceC30116E9c {
    public static final DPE A00 = new DPE();
    public static final AnonymousClass289 A01 = DPC.A01;

    @Override // p000X.InterfaceC30116E9c
    public AnonymousClass289 Auy() {
        return A01;
    }

    @Override // p000X.InterfaceC30116E9c
    public /* bridge */ /* synthetic */ InterfaceC30046E6j B0F(C33901cz c33901cz, int i) {
        C24750yX.A0G(c33901cz, 1);
        Community community = (Community) c33901cz.A01(Community.class);
        if (community == null || AbstractC181028fT.A00(Integer.valueOf(community.A05)) != EnumC182918jA.A04 || community.A06 <= 0) {
            return null;
        }
        return DPC.A00;
    }
}
