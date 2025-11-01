package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ILP extends C1H4 {
    public List A00;
    public Function1 A01;
    public C0WF A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = AbstractC51082Nu.A00(c479229a, this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        boolean zA1X = C18N.A1X(NEG.A00(), 36320962171847702L);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = this.A00.iterator();
        if (!zA1X) {
            while (it.hasNext()) {
                C03R c03rA12 = AbstractC22353AkE.A12(it);
                Object obj = c03rA12.first;
                String str = (String) c03rA12.second;
                I0Z i0z = new I0Z(c41681s6);
                ((AbstractC37920I0q) i0z).A00 = EnumC39919Ix2.A04;
                ((AbstractC37920I0q) i0z).A01 = EnumC39913Iww.A02;
                ((AbstractC37920I0q) i0z).A03 = AbstractC165607oQ.A0b(new C43772Kku(46, this, obj));
                ((AbstractC37920I0q) i0z).A04 = str;
                ((AbstractC37920I0q) i0z).A00 = objA00 == obj ? EnumC39919Ix2.A03 : EnumC39919Ix2.A02;
                builderA0x.add((Object) i0z);
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C37915I0i c37915I0i = new C37915I0i(c2h4A0V.A00);
            c37915I0i.A01 = C0RG.A01;
            c37915I0i.A00 = immutableListA01;
            AbstractC42040JuP.A0C(CallerContext.A0B("RecentTabsFilterBarComponent"), c37915I0i, c2h4A0V);
            return C2H5.A03(c41681s6, c2h4A0V);
        }
        while (it.hasNext()) {
            C03R c03rA122 = AbstractC22353AkE.A12(it);
            Object obj2 = c03rA122.first;
            String str2 = (String) c03rA122.second;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            C2N6.A07(str2, "itemId");
            K0A k0a = new K0A(this, obj2, 4);
            C2N6.A07(str2, "title");
            Integer num = objA00 == obj2 ? C0RG.A0C : C0RG.A0N;
            builderA0x.add((Object) new C40952JZh(k0a, num, str2, null, str2, ECJ.A0m(num, "style", hashSetA0x, hashSetA0x), false));
        }
        ImmutableList immutableListA012 = C1C4.A01(builderA0x);
        C38386IJj c38386IJjA05 = C38697IVm.A05(c41681s6);
        c38386IJjA05.A2P(fbUserSessionA0G);
        c38386IJjA05.A2R("RecentTabsFilterBar");
        ImmutableList.m410of();
        c38386IJjA05.A2Q(new C40916JXt(immutableListA012, false, true));
        C38697IVm c38697IVmA2N = c38386IJjA05.A2N();
        C24750yX.A0F(c38697IVmA2N);
        return c38697IVmA2N;
    }
}
