package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.Ndo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48944Ndo implements EAQ {
    public final int A00;
    public final long A01;
    public final Boolean A02;
    public final String A03;
    public final String A04;
    public final Map A05;
    public final Map A06;
    public final boolean A07;

    @NeverInline
    public C48944Ndo(Boolean bool, String str, String str2, Map map, Map map2, int i, long j, boolean z) {
        C24750yX.A0J(map, map2);
        this.A03 = str;
        this.A05 = map;
        this.A06 = map2;
        this.A01 = j;
        this.A07 = z;
        this.A00 = i;
        this.A04 = str2;
        this.A02 = bool;
    }

    private final void A00(Context context, InterfaceC50500OVr interfaceC50500OVr, HYA hya, boolean z) throws IOException {
        int iBC9 = interfaceC50500OVr.BC9();
        AbstractC40851qU.A01("BloksScreenQuery.parallelFetch");
        String str = this.A03;
        Map map = this.A06;
        long j = this.A01;
        boolean z2 = this.A07;
        Integer numValueOf = Integer.valueOf(iBC9);
        LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m("__infra__container_config_id", numValueOf, map);
        HYH.A00(hya).A03(LEF.A03, null, str, linkedHashMapA0m, C18N.A13("__infra__container_config_id"), j, z2, true);
        AbstractC40851qU.A00();
        AbstractC40851qU.A01("BloksScreenQuery.loadPrebundledRoot");
        HYD hydA00 = AbstractC48479N6w.A00(context, interfaceC50500OVr.B6n());
        AbstractC40851qU.A00();
        C48951Ndv c48951Ndv = new C48951Ndv(interfaceC50500OVr, hydA00, this.A02, null, AbstractC44813L6s.A0m("__infra__container_config_id", numValueOf, C05A.A05(this.A05, AVi())), null);
        AbstractC40851qU.A01("BloksScreenQuery.openScreen");
        C36687Hba.A03.A03(context);
        AbstractC33121bL.A0G(context, c48951Ndv, hya, iBC9, z);
        AbstractC40851qU.A00();
    }

    public void A01(Context context, InterfaceC50500OVr interfaceC50500OVr, HYA hya) {
        A00(context, interfaceC50500OVr, hya, false);
    }

    public void A02(InterfaceC50500OVr interfaceC50500OVr, HYA hya, InterfaceC44482KxO interfaceC44482KxO, boolean z) {
        AbstractC93754aD.A1K(interfaceC50500OVr, hya);
        String str = this.A03;
        int iBC9 = interfaceC50500OVr.BC9();
        Map map = this.A06;
        long j = this.A01;
        boolean z2 = this.A07;
        LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m("__infra__container_config_id", Integer.valueOf(iBC9), map);
        HYH.A00(hya).A03(LEF.A04, interfaceC44482KxO, str, linkedHashMapA0m, C18N.A13("__infra__container_config_id"), j, z2, z);
    }

    @Override // p000X.EAQ
    public Map AVi() {
        C0GK c0gk = new C0GK();
        c0gk.put("__infra__app_id", this.A03);
        String strValueOf = this.A04;
        if (strValueOf == null) {
            strValueOf = String.valueOf(new SecureRandom().nextInt());
        }
        c0gk.put("__infra__screen_id", strValueOf);
        c0gk.put("__infra__cache_ttl", Long.valueOf(this.A01));
        c0gk.put(C18M.A00(895), Boolean.valueOf(this.A07));
        c0gk.put("__infra__ttrc_marker_id", Integer.valueOf(this.A00));
        c0gk.put("__infra__ttrc_analytics_extras", null);
        return c0gk.A06();
    }

    @Override // p000X.EAQ
    public Map Aer() {
        return this.A05;
    }

    @Override // p000X.EAQ
    public void BUZ(InterfaceC50500OVr interfaceC50500OVr, HYA hya) {
        C24750yX.A0I(interfaceC50500OVr, hya);
        String str = this.A03;
        int iBC9 = interfaceC50500OVr.BC9();
        HYH.A00(hya).A04(C0RG.A0C, str, C18O.A0x("__infra__container_config_id", Integer.valueOf(iBC9)));
    }

    @Override // p000X.EAQ
    public void Cjr(Context context, InterfaceC50500OVr interfaceC50500OVr, HYA hya) throws IOException {
        A00(context, interfaceC50500OVr, hya, AbstractC22361AkM.A1a(context, hya, interfaceC50500OVr));
    }
}
