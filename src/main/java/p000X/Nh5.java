package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nh5 implements InterfaceC50569OZe {
    public static Nh5 A06;
    public Bundle A00;
    public final C46833MRy A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final Map A05;
    public static final C47073Mbr A08 = new C47073Mbr();
    public static final OY0 A07 = new C49103NgZ(19791876, 0);

    public Nh5(NM0 nm0) {
        C46833MRy c46833MRy = new C46833MRy();
        c46833MRy.A00 = this;
        Integer num = C0RG.A00;
        C46113Lqe c46113Lqe = new C46113Lqe("", "", "", "", "", "", "", "", 0, 0L, 0L, false, false);
        c46833MRy.A02 = c46113Lqe;
        c46833MRy.A01 = c46113Lqe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c46833MRy;
        this.A05 = AnonymousClass001.A0w();
        this.A04 = AnonymousClass016.A00(num, C50356ONs.A00);
        this.A03 = AnonymousClass016.A00(num, new HTR(6, null, this));
        this.A02 = AnonymousClass016.A00(num, C50367OOd.A01(nm0, 46));
    }

    public static C48699NLj A00(Nh5 nh5) {
        return (C48699NLj) nh5.A03.getValue();
    }

    public static NNK A01(C0K4 c0k4) {
        return (NNK) ((C48699NLj) c0k4.getValue()).A05.getValue();
    }

    public static final void A02(Window window, Nh5 nh5, LVK lvk, String str, String str2) {
        if (window != null) {
            OY0 oy0 = A07;
            AbstractC48721NNh.A00(oy0, "IABTabs.saveScreenshot_start");
            C48699NLj c48699NLjA00 = A00(nh5);
            C24750yX.A0G(str, 0);
            C46113Lqe c46113Lqe = (C46113Lqe) c48699NLjA00.A00.get(str);
            ((NM0) nh5.A02.getValue()).A03(lvk.A05(), window, str, str2, c46113Lqe != null ? AbstractC48728NNx.A01(null, c46113Lqe.A08) : null, nh5.BHb());
            AbstractC48721NNh.A00(oy0, "IABTabs.saveScreenshot_end");
        }
        OY0 oy02 = A07;
        AbstractC48721NNh.A00(oy02, "IABTabs.saveFavicon_start");
        ((NM0) nh5.A02.getValue()).A04(lvk, str);
        AbstractC48721NNh.A00(oy02, "IABTabs.saveFavicon_end");
    }

    public static final void A03(Nh5 nh5, LVK lvk, String str) {
        OY0 oy0 = A07;
        AbstractC48721NNh.A00(oy0, "IABTabs.saveWebViewBundle_start");
        Bundle bundleA0G = C18N.A0G();
        lvk.A0A(bundleA0G);
        ((NM0) nh5.A02.getValue()).A05(str, bundleA0G);
        AbstractC48721NNh.A00(oy0, "IABTabs.saveWebViewBundle_end");
    }

    public static void A04(Nh5 nh5, String str) {
        OY0 oy0 = A07;
        AbstractC48721NNh.A00(oy0, "IABTabs.cleanUp_start");
        ECH.A0p(AbstractC47484Mit.A00).execute(new RunnableC50044OAi(A00(nh5), str));
        NM0 nm0 = (NM0) nh5.A02.getValue();
        NM0.A01(nm0, AbstractC10760Rg.A0Z(str, "_favicon_capture.png"));
        NM0.A01(nm0, AbstractC10760Rg.A0Z(str, "_web_view_capture.jpg"));
        NM0.A01(nm0, AbstractC10760Rg.A0Z(str, "_web_view_bundle.dat"));
        AbstractC48721NNh.A00(oy0, "IABTabs.cleanUp_end");
    }

    private final void A05(C46113Lqe c46113Lqe) {
        this.A01.A01 = c46113Lqe;
        String str = c46113Lqe.A04;
        C24750yX.A0G(str, 0);
        OY0 oy0 = A07;
        AbstractC48721NNh.A00(oy0, "IABTabs.getWebViewBundle_start");
        Bundle bundleA02 = ((NM0) this.A02.getValue()).A02(str);
        AbstractC48721NNh.A00(oy0, "IABTabs.getWebViewBundle_end");
        this.A00 = bundleA02;
    }

    private final boolean A06() {
        C48699NLj c48699NLjA00 = A00(this);
        String str = this.A01.A01.A04;
        C24750yX.A0G(str, 0);
        return !(str.equals("") ? false : c48699NLjA00.A00.snapshot().containsKey(str));
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean A6o(EnumC46579MGi enumC46579MGi, Integer num, String str, String str2, String str3) {
        C18P.A1J(str2, enumC46579MGi);
        NEG neg = AbstractC47559MkP.A00;
        if (AbstractC47026Mat.A00(C18O.A0k(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36883912124073451L)) == enumC46579MGi && A06()) {
            boolean z = num == C0RG.A01;
            C46833MRy c46833MRy = this.A01;
            if (!C24750yX.areEqual(c46833MRy.A01.A04, c46833MRy.A02.A04)) {
                OY0 oy0 = A07;
                AbstractC48721NNh.A00(oy0, "IABTabs.addNewTab_start");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C46113Lqe c46113Lqe = c46833MRy.A01;
                String str4 = c46113Lqe.A04;
                int i = c46113Lqe.A00;
                C24750yX.A0G(str4, 0);
                C46113Lqe c46113Lqe2 = new C46113Lqe(str4, str, str2, str3, "", "", "", "", i, jCurrentTimeMillis, jCurrentTimeMillis, false, z);
                long j = c46113Lqe2.A01;
                C0K4 c0k4 = this.A04;
                NCo nCo = (NCo) c0k4.getValue();
                long jA06 = C18O.A06(C273418w.A0B(nCo.A00), NCo.A00(nCo, "tabs_dot_badge_last_click_in_millis"));
                if (C46113Lqe.A00(c46113Lqe2) != null && j > jA06) {
                    NCo nCo2 = (NCo) c0k4.getValue();
                    DMR(C273418w.A0B(nCo2.A00).Atr(NCo.A00(nCo2, "tabs_filter_num_new_ads_after_badge"), 0) + 1);
                }
                neg.A01();
                C0K4 c0k42 = this.A03;
                ECH.A0p(AbstractC47484Mit.A00).execute(new RunnableC50045OAj((C48699NLj) c0k42.getValue(), c46113Lqe2));
                c46833MRy.A01 = c46113Lqe2;
                NNK nnkA01 = A01(c0k42);
                ((NNK) ((C48699NLj) c0k42.getValue()).A05.getValue()).A04(C273418w.A0B(nnkA01.A00).Atr(NNK.A02(nnkA01, "tab_count"), 0) + 1);
                C46833MRy c46833MRy2 = this.A01;
                if (!C24750yX.areEqual(c46833MRy2.A01.A04, c46833MRy2.A02.A04) && C46113Lqe.A00(c46833MRy2.A01) != null) {
                    NNK nnkA012 = A01(c0k42);
                    ((NNK) ((C48699NLj) c0k42.getValue()).A05.getValue()).A03(C273418w.A0B(nnkA012.A00).Atr(NNK.A02(nnkA012, "ads_tab_count"), 0) + 1);
                }
                AbstractC48721NNh.A00(oy0, "IABTabs.addNewTab_end");
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50569OZe
    public void AFL() {
        C46833MRy c46833MRy = this.A01;
        c46833MRy.A01 = c46833MRy.A02;
        C48699NLj c48699NLjA00 = A00(this);
        c48699NLjA00.A00.evictAll();
        C48699NLj.A00(c48699NLjA00);
        NNK nnk = (NNK) c48699NLjA00.A05.getValue();
        C48c c48cA00 = NNK.A00(nnk);
        c48cA00.Ck8(NNK.A02(nnk, "tabs_filter_num_new_ads_after_badge"), 0);
        c48cA00.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void ANg(String str) {
        C46113Lqe c46113Lqe;
        C24750yX.A0G(str, 0);
        OY0 oy0 = A07;
        AbstractC48721NNh.A00(oy0, "IABTabs.deleteTab_start");
        if (str.length() != 0) {
            C46833MRy c46833MRy = this.A01;
            if (str.equals(c46833MRy.A01.A04) && (c46113Lqe = (C46113Lqe) AbstractC12100Xa.A0X(AbstractC12100Xa.A0t(AbstractC12100Xa.A0m(AbstractC44812L6r.A1A(A00(this))), 1))) != null) {
                A05(c46113Lqe);
            }
            C0K4 c0k4 = this.A03;
            if (AbstractC12100Xa.A0Q(AbstractC44812L6r.A1A((C48699NLj) c0k4.getValue())) == null) {
                c46833MRy.A01 = c46833MRy.A02;
            }
            C46113Lqe c46113Lqe2 = (C46113Lqe) ((C48699NLj) c0k4.getValue()).A00.snapshot().get(str);
            A04(this, str);
            if (c46113Lqe2 != null) {
                long j = c46113Lqe2.A01;
                C0K4 c0k42 = this.A04;
                NCo nCo = (NCo) c0k42.getValue();
                long jA06 = C18O.A06(C273418w.A0B(nCo.A00), NCo.A00(nCo, "tabs_dot_badge_last_click_in_millis"));
                if (C46113Lqe.A00(c46113Lqe2) != null && j > jA06) {
                    NCo nCo2 = (NCo) c0k42.getValue();
                    DMR(C273418w.A0B(nCo2.A00).Atr(NCo.A00(nCo2, "tabs_filter_num_new_ads_after_badge"), 0) - 1);
                }
                AbstractC47559MkP.A00.A01();
            }
            AbstractC48721NNh.A00(oy0, "IABTabs.deleteTab_end");
        }
    }

    @Override // p000X.InterfaceC50569OZe
    public C46113Lqe AXU() {
        return this.A01.A01;
    }

    @Override // p000X.InterfaceC50569OZe
    public String AXV() {
        return this.A01.A01.A04;
    }

    @Override // p000X.InterfaceC50569OZe
    public Bundle AXX() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    @Override // p000X.InterfaceC50569OZe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AYL() {
        int i;
        NNK nnkA01 = A01(this.A03);
        int iA05 = C18N.A05(C273418w.A0B(nnkA01.A00), NNK.A02(nnkA01, "ads_tab_count"));
        if (A06()) {
            C46833MRy c46833MRy = this.A01;
            i = (C24750yX.areEqual(c46833MRy.A01.A04, c46833MRy.A02.A04) || C46113Lqe.A00(c46833MRy.A01) == null) ? 0 : 1;
        }
        return iA05 + i;
    }

    @Override // p000X.InterfaceC50569OZe
    public List AYM() {
        C48699NLj c48699NLjA00 = A00(this);
        c48699NLjA00.A02(null);
        Object objA00 = C50220OHg.A00(AbstractC44812L6r.A1A(c48699NLjA00).stream(), OPZ.A00);
        C24750yX.A0C(objA00);
        return (List) objA00;
    }

    @Override // p000X.InterfaceC50569OZe
    public ListenableFuture AYN() {
        ListenableFuture listenableFutureA00 = LAp.A00(ECH.A0p(AbstractC47484Mit.A00), this.A03.getValue(), 6);
        C24750yX.A0C(listenableFutureA00);
        return listenableFutureA00;
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean Ar8() {
        NNK nnkA01 = A01(this.A03);
        return C18N.A1W(C273418w.A0B(nnkA01.A00), NNK.A02(nnkA01, "badge_nux_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean Ar9() {
        NNK nnkA01 = A01(this.A03);
        return C18N.A1W(C273418w.A0B(nnkA01.A00), NNK.A02(nnkA01, "tabs_nux_tooltip_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public String As0(String str) {
        return AnonymousClass001.A0c(str, this.A05);
    }

    @Override // p000X.InterfaceC50569OZe
    public int B2f() {
        NCo nCo = (NCo) this.A04.getValue();
        return C18N.A05(C273418w.A0B(nCo.A00), NCo.A00(nCo, "tabs_num_new_oc_oe_ads_after_badge"));
    }

    @Override // p000X.InterfaceC50569OZe
    public Integer BDN() {
        return null;
    }

    @Override // p000X.InterfaceC50569OZe
    public int BHb() {
        NNK nnkA01 = A01(this.A03);
        return C18N.A05(C273418w.A0B(nnkA01.A00), NNK.A02(nnkA01, "tab_count")) + (A06() ? 1 : 0);
    }

    @Override // p000X.InterfaceC50569OZe
    public ArrayList BHj(boolean z) {
        C48699NLj c48699NLjA00 = A00(this);
        if (z) {
            c48699NLjA00.A02(null);
        }
        return AnonymousClass001.A0v(AbstractC44812L6r.A1A(c48699NLjA00));
    }

    @Override // p000X.InterfaceC50569OZe
    public List BHk() {
        return BHj(false);
    }

    @Override // p000X.InterfaceC50569OZe
    public ListenableFuture BHl() {
        ListenableFuture listenableFutureA00 = LAp.A00(ECH.A0p(AbstractC47484Mit.A00), this.A03.getValue(), 7);
        C24750yX.A0C(listenableFutureA00);
        return listenableFutureA00;
    }

    @Override // p000X.InterfaceC50569OZe
    public String BKk() {
        return this.A01.A01.A08;
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean BRw(String str) {
        C24750yX.A0G(str, 0);
        return this.A05.containsKey(str);
    }

    @Override // p000X.InterfaceC50569OZe
    public void BdR(Context context, Integer num, String str, String str2, String str3, String str4) {
        C24750yX.A0G(context, 0);
        C18Q.A0W(num, str, str2);
        if (str4 == null) {
            str4 = "";
        }
        AbstractC47075Mbt.A00(context, str, str3, str2, str4);
    }

    @Override // p000X.InterfaceC50569OZe
    public Map Bi5() {
        C48699NLj c48699NLjA00 = A00(this);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Collection collectionA1A = AbstractC44812L6r.A1A(c48699NLjA00);
        ArrayList<C46113Lqe> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collectionA1A) {
            if (System.currentTimeMillis() - ((C46113Lqe) obj).A01 < C48699NLj.A06) {
                arrayListA0t.add(obj);
            }
        }
        for (C46113Lqe c46113Lqe : arrayListA0t) {
            String strA00 = C46113Lqe.A00(c46113Lqe);
            if (strA00 != null && !linkedHashMapA10.containsKey(strA00)) {
                linkedHashMapA10.put(strA00, c46113Lqe.A04);
            }
        }
        return linkedHashMapA10;
    }

    @Override // p000X.InterfaceC50569OZe
    public void CjT(String str) {
        C46113Lqe c46113Lqe;
        C48699NLj c48699NLjA00 = A00(this);
        String str2 = this.A01.A01.A04;
        C24750yX.A0G(str2, 1);
        if (str2.equals(str) || str.equals("") || (c46113Lqe = (C46113Lqe) c48699NLjA00.A00.get(str)) == null) {
            return;
        }
        A05(c46113Lqe);
    }

    @Override // p000X.InterfaceC50569OZe
    public void Ck7(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A05.put(str, str2);
    }

    @Override // p000X.InterfaceC50569OZe
    public void Con(String str) {
        this.A05.remove(str);
    }

    @Override // p000X.InterfaceC50569OZe
    public void Ctc(Window window, EnumC46573MGa enumC46573MGa, LVK lvk, String str) {
        C24750yX.A0G(enumC46573MGa, 2);
        C273418w c273418w = AbstractC47559MkP.A01;
        if (C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962173617193L) && AbstractC47027Mau.A00(C18O.A0k(AbstractC93744aC.A0L(c273418w), 36883912126891503L)).contains(enumC46573MGa) && lvk != null) {
            String str2 = this.A01.A01.A04;
            A02(window, this, lvk, str2, str);
            A03(this, lvk, str2);
        }
    }

    @Override // p000X.InterfaceC50569OZe
    public void D4W() {
    }

    @Override // p000X.InterfaceC50569OZe
    public void DHW(Window window, EnumC46574MGb enumC46574MGb, LVK lvk, String str) {
        String strA0H;
        C24750yX.A0G(enumC46574MGb, 2);
        C273418w c273418w = AbstractC47559MkP.A01;
        if (AbstractC47028Mav.A00(C18O.A0k(AbstractC93744aC.A0L(c273418w), 36883912124138988L)).contains(enumC46574MGb)) {
            OY0 oy0 = A07;
            AbstractC48721NNh.A00(oy0, "IABTabs.updateActiveTab_start");
            if (A06()) {
                return;
            }
            C46833MRy c46833MRy = this.A01;
            String strA0G = lvk != null ? lvk.A0G() : c46833MRy.A01.A07;
            if (lvk == null || (strA0H = lvk.A0H()) == null) {
                strA0H = c46833MRy.A01.A09;
            }
            C46113Lqe c46113Lqe = c46833MRy.A01;
            String str2 = c46113Lqe.A04;
            String str3 = c46113Lqe.A08;
            long j = c46113Lqe.A01;
            int i = c46113Lqe.A00;
            C24750yX.A0G(str2, 0);
            C18P.A1I(strA0H, strA0G);
            C24750yX.A0G(str3, 3);
            C46113Lqe c46113Lqe2 = new C46113Lqe(str2, strA0H, strA0G, str3, "", "", "", "", i, j, System.currentTimeMillis(), false, c46833MRy.A01.A0B);
            c46833MRy.A01 = c46113Lqe2;
            Nh5 nh5 = c46833MRy.A00;
            ECH.A0p(AbstractC47484Mit.A00).execute(new RunnableC50046OAk(A00(nh5), c46113Lqe2));
            if (!C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962173617193L) && lvk != null) {
                String str4 = c46113Lqe2.A04;
                A02(window, nh5, lvk, str4, str);
                A03(nh5, lvk, str4);
            }
            AbstractC48721NNh.A00(oy0, "IABTabs.updateActiveTab_end");
        }
    }

    @Override // p000X.InterfaceC50569OZe
    public void DIa() {
        NCo nCo = (NCo) this.A04.getValue();
        C0M4 c0m4 = nCo.A00.A00;
        C18O.A1H(C18P.A0U(c0m4), NCo.A00(nCo, "tabs_dot_badge_clicked_count"), C18N.A05(C18N.A0R(c0m4), NCo.A00(nCo, "tabs_dot_badge_clicked_count")));
        C48c c48cA0A = C273418w.A0A(nCo.A00);
        c48cA0A.CkB(NCo.A00(nCo, "tabs_dot_badge_last_click_in_millis"), System.currentTimeMillis());
        c48cA0A.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMK() {
        NNK nnkA01 = A01(this.A03);
        AbstractC22359AkK.A1Q(NNK.A00(nnkA01), NNK.A02(nnkA01, "has_accessed_tabs"));
    }

    @Override // p000X.InterfaceC50569OZe
    public void DML() {
        NNK nnkA01 = A01(this.A03);
        AbstractC22359AkK.A1Q(NNK.A00(nnkA01), NNK.A02(nnkA01, "tabs_nux_tooltip_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMM() {
        NNK nnkA01 = A01(this.A03);
        AbstractC22359AkK.A1Q(NNK.A00(nnkA01), NNK.A02(nnkA01, "badge_nux_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMQ() {
        NCo nCo = (NCo) this.A04.getValue();
        C48c c48cA0A = C273418w.A0A(nCo.A00);
        c48cA0A.CkB(NCo.A00(nCo, "tabs_dot_badge_last_click_in_millis"), System.currentTimeMillis());
        c48cA0A.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMR(int i) {
        NCo nCo = (NCo) this.A04.getValue();
        C48c c48cA0A = C273418w.A0A(nCo.A00);
        c48cA0A.Ck8(NCo.A00(nCo, "tabs_filter_num_new_ads_after_badge"), i);
        c48cA0A.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMS(int i) {
        NCo nCo = (NCo) this.A04.getValue();
        C48c c48cA0A = C273418w.A0A(nCo.A00);
        c48cA0A.Ck8(NCo.A00(nCo, "tabs_num_new_oc_oe_ads_after_badge"), 0);
        c48cA0A.commit();
    }

    public Nh5() {
        this(null);
    }
}
