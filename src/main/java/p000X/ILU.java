package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class ILU extends C1H4 {
    public int A00;
    public C40584JKa A01;
    public C37977I2w A02;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        HT4 ht4A0J;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C37977I2w c37977I2w = this.A02;
        if (c37977I2w != null && (ht4A0J = C18N.A0J(c37977I2w, C37976I2v.class, -1249574770, 514477624)) != null) {
            ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J, C37975I2u.class, -316513771);
            if (!immutableListA0p.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                boolean zA1W = AbstractC22357AkI.A1W(this.A00, immutableListA0p.size());
                C2JG c2jgA00 = C2JB.A00(c479229a, new C55321RfK(this, 42));
                int size = immutableListA0p.size();
                int i = 0;
                while (i < size) {
                    HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA0p, i);
                    if (zA1W) {
                        z = i == AbstractC165627oS.A08(c2jgA00);
                    }
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    String strValueOf = String.valueOf(ht4A0G.A0l());
                    C2N6.A07(strValueOf, "itemId");
                    ViewOnClickListenerC42237Jzu viewOnClickListenerC42237Jzu = new ViewOnClickListenerC42237Jzu(i, 0, this, c2jgA00);
                    String strValueOf2 = String.valueOf(ht4A0G.A0l());
                    C2N6.A07(strValueOf2, "title");
                    Integer num = z ? C0RG.A0C : C0RG.A0N;
                    builder.add((Object) new C40952JZh(viewOnClickListenerC42237Jzu, num, strValueOf, null, strValueOf2, ECJ.A0m(num, "style", hashSetA0x, hashSetA0x), false));
                    i++;
                }
                C41681s6 c41681s6 = c479229a.A06;
                FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
                C38386IJj c38386IJjA05 = C38697IVm.A05(c41681s6);
                c38386IJjA05.A2P(fbUserSessionA0G);
                c38386IJjA05.A00.A04 = true;
                c38386IJjA05.A2E(true);
                ImmutableList.m410of();
                ImmutableList immutableListBuild = builder.build();
                C2N6.A07(immutableListBuild, "items");
                c38386IJjA05.A2Q(new C40916JXt(immutableListBuild, false, false));
                c38386IJjA05.A2R("DogfoodingAssistantVariantSubNavBarComponent");
                C38697IVm c38697IVmA2N = c38386IJjA05.A2N();
                C24750yX.A0C(c38697IVmA2N);
                return C2H5.A03(c41681s6, AbstractC22360AkL.A0O(c38697IVmA2N, c41681s6));
            }
        }
        return AbstractC22352AkD.A0P();
    }
}
