package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.5nr */
/* loaded from: classes4.dex */
public final class C121495nr implements InterfaceC163827l7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.7d8] */
    @Override // p000X.InterfaceC163827l7
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        String str;
        C124785u8 c124785u8;
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        if (c121415nj.A0L) {
            return AbstractC124735u2.A00();
        }
        ImmutableSet<InterstitialTrigger> immutableSet = c121415nj.A0I;
        C24750yX.A0G(immutableSet, 0);
        if (immutableSet.isEmpty()) {
            if (c119195jf.A00()) {
            }
            return AbstractC124735u2.A01(new NyY(c119195jf));
        }
        for (InterstitialTrigger interstitialTrigger : immutableSet) {
            C24750yX.A0G(interstitialTrigger, 0);
            if (interstitialTrigger.A00 == 116) {
                c124785u8 = new InterfaceC162767jK() { // from class: X.7d8
                    @Override // p000X.InterfaceC162767jK
                    public ImmutableMap ACb() {
                        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "customBypass", (Object) String.valueOf(true));
                        C24750yX.A0C(immutableMapM424of);
                        return immutableMapM424of;
                    }
                };
                break;
            }
        }
        if (!c119195jf.A00() || c119195jf.A00.A01.contains(QuickPromotionDefinition.Attribute.A03)) {
            return AbstractC124735u2.A01(new NyY(c119195jf));
        }
        C124785u8 c124785u82 = new C124785u8(new C5u7(c121415nj));
        Integer num = C0RG.A00;
        long j = c121415nj.A00;
        C121225nQ c121225nQ = c121415nj.A0E;
        if (AbstractC124795u9.A00(c124785u82, c121225nQ, num, j, c121415nj.A04)) {
            boolean zA00 = AbstractC124795u9.A00(c124785u82, c121225nQ, C0RG.A01, j, c121415nj.A02);
            c124785u8 = c124785u82;
            if (!zA00) {
                str = "outside_eligibility_duration";
            }
        } else {
            str = "dismiss_delay_not_met";
        }
        return AbstractC124735u2.A02(c124785u82, str);
        return AbstractC124735u2.A01(c124785u8);
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_surface_delay";
    }
}
