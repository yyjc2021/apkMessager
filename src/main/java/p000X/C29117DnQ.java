package p000X;

import java.util.List;
import java.util.Set;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29117DnQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1491$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29117DnQ(Object obj, Object obj2, Object obj3, int i, int i2, boolean z) {
        super(0);
        this.f1491$t = i2;
        this.A03 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = i;
        this.A04 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f1491$t == 0) {
            if (!this.A04 || this.A00 <= 1) {
                return null;
            }
            C1075453g c1075453g = (C1075453g) this.A02;
            C2JG c2jg = (C2JG) this.A03;
            List list = (List) this.A01;
            Timer timer = new Timer("RotateSuggestionsTimer", true);
            timer.scheduleAtFixedRate(new C43293KcN(c2jg, list), 3000L, 3000L);
            c1075453g.A01(timer);
            return null;
        }
        AbstractC30035E5y abstractC30035E5y = (AbstractC30035E5y) this.A03;
        EnumC1081956b enumC1081956b = (EnumC1081956b) this.A01;
        Set set = (Set) this.A02;
        String str = AbstractC37439Hqf.__redex_internal_original_name;
        EnumC1081956b enumC1081956b2 = abstractC30035E5y.A06;
        if (enumC1081956b2 == null) {
            C24750yX.A0O("initiatorApp");
            throw C0RU.createAndThrow();
        }
        Set setA00 = AbstractC1082156d.A00((enumC1081956b2 == EnumC1081956b.A0B && (enumC1081956b == EnumC1081956b.A03 || enumC1081956b == EnumC1081956b.A04)) ? "account_manager" : null, C18N.A13(enumC1081956b), set);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        c03gA0x.element = C17700kr.A00;
        AbstractC102924rJ.A00(C0AR.A00, new C43324KdR(setA00, null, c03gA0x, abstractC30035E5y));
        abstractC30035E5y.A01 = (List) c03gA0x.element;
        abstractC30035E5y.A0E(AbstractC30035E5y.A06(set, enumC1081956b, abstractC30035E5y, this.A00, this.A04));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Fetch ");
        sbA0k.append(enumC1081956b);
        abstractC30035E5y.A0C(AnonymousClass001.A0e(" auth data completed", sbA0k));
        return C0Es.A00;
    }
}
