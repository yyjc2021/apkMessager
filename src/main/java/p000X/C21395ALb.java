package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.ALb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21395ALb implements C2YB {
    public final C166277pl A00;
    public final MigColorScheme A01;

    @NeverInline
    public C21395ALb(C166277pl c166277pl, MigColorScheme migColorScheme) {
        C24750yX.A0G(c166277pl, 1);
        this.A00 = c166277pl;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C9IU c9iu = (C9IU) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c9iu);
        List list = (List) c9iu.A00;
        C194929Hh c194929Hh = (C194929Hh) AbstractC12100Xa.A0V(list);
        InterfaceC1519178w interfaceC1519178w = c194929Hh != null ? (InterfaceC1519178w) c194929Hh.A02 : null;
        if (!(interfaceC1519178w instanceof C130906Du) || !C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, "xma_shared_album_viewer") || !C195009Hp.A00(5, obj2)) {
            return null;
        }
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        C195009Hp c195009Hp = (C195009Hp) obj2;
        String str = c195009Hp.A03;
        AnonymousClass834 anonymousClass834 = (AnonymousClass834) c195009Hp.A00;
        List listA0p = AbstractC12100Xa.A0p(list, 4);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
        int i = 0;
        for (Object obj3 : listA0p) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C194929Hh c194929Hh2 = (C194929Hh) obj3;
            arrayListA1R.add(new C190438xx(null, anonymousClass834, null, null, null, null, EnumC190568yD.A03, C28u.CENTER, EnumC49622Gn.SPACE_BETWEEN, false, 0, null, null, AbstractC10760Rg.A0P(str, '_', i + 1), c194929Hh2.A07, c194929Hh2.A09, c194929Hh2.A08, "", null, "", C17700kr.A00, AbstractC16250gj.A1H(0, 0, Integer.valueOf(migColorScheme.AbE())), null, C18N.A0B(C1CO.A08(), 36601612512270192L), 3, 0, zA0Q, zA0Q, false));
            i = i2;
        }
        return new C8y0(fbUserSessionA09, new BTI(EnumC190568yD.A03.stackStyle, arrayListA1R), migColorScheme, new C21376AKc(), null, null, null, null, null, null, null, null, null, new HU8(16, fbUserSessionA09, c9iu, this), null, false, false);
    }
}
