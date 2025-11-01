package p000X;

import com.facebook.messaging.communitymessaging.model.Community;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DPF implements InterfaceC30116E9c {
    public static final DPF A00 = new DPF();
    public static final AnonymousClass289 A01 = BVr.A06;

    @Override // p000X.InterfaceC30116E9c
    public AnonymousClass289 Auy() {
        return A01;
    }

    @Override // p000X.InterfaceC30116E9c
    public /* bridge */ /* synthetic */ InterfaceC30046E6j B0F(C33901cz c33901cz, int i) {
        EnumC182918jA enumC182918jAA00;
        C24750yX.A0G(c33901cz, 1);
        Community community = (Community) c33901cz.A01(Community.class);
        if (community == null || (enumC182918jAA00 = AbstractC181028fT.A00(Integer.valueOf(community.A05))) == null || enumC182918jAA00 == EnumC182918jA.A04) {
            return null;
        }
        AnonymousClass289 anonymousClass289 = BVr.A06;
        long jA0B = AbstractC22357AkI.A0B(community);
        String str = community.A0T;
        C24750yX.A0C(str);
        Long lValueOf = Long.valueOf(community.A0D);
        String str2 = community.A0S;
        Integer numA04 = community.A04();
        BVr bVr = new BVr();
        bVr.A01 = enumC182918jAA00;
        bVr.A00 = jA0B;
        bVr.A05 = str;
        bVr.A03 = lValueOf;
        bVr.A04 = str2;
        bVr.A02 = numA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bVr;
    }
}
