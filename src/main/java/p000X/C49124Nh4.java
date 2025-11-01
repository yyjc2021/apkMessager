package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.LruCache;
import android.view.Window;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nh4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49124Nh4 implements InterfaceC50569OZe {
    public static C49124Nh4 A08;
    public static final OY0 A09;
    public static final C46113Lqe A0A = new C46113Lqe("", "", "", "", "", "", "", "", 0, 0, 0, false, false);
    public static final Long A0B;
    public static final EnumC46579MGi A0C;
    public static final Set A0D;
    public static final Set A0E;
    public Bundle A00;
    public LruCache A01;
    public MQ4 A02;
    public C46113Lqe A03;
    public NM0 A04;
    public NNK A05;
    public Integer A06;
    public Map A07;

    static {
        C273418w c273418w = AbstractC47559MkP.A01;
        A0C = AbstractC47026Mat.A00(C18O.A0k(AbstractC93744aC.A0L(c273418w), 36883912124073451L));
        A0E = AbstractC47028Mav.A00(C18O.A0k(AbstractC93744aC.A0L(c273418w), 36883912124138988L));
        A0D = AbstractC47027Mau.A00(C18O.A0k(AbstractC93744aC.A0L(c273418w), 36883912126891503L));
        A0B = Long.valueOf(TimeUnit.DAYS.toMillis(7L));
        A09 = new C49103NgZ(19791876, 0);
    }

    private synchronized MQ4 A00() {
        MQ4 mq4;
        mq4 = this.A02;
        if (mq4 == null) {
            Context context = AbstractC47483Mis.A00;
            MOP mopA00 = AbstractC47074Mbs.A00();
            mq4 = new MQ4();
            mq4.A00 = mopA00;
            mq4.A01 = AnonymousClass016.A00(C0RG.A0C, new C55321RfK(mq4, 0));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = mq4;
        }
        return mq4;
    }

    private synchronized NM0 A01() {
        NM0 nm0;
        nm0 = this.A04;
        if (nm0 == null) {
            Context context = AbstractC47483Mis.A00;
            nm0 = new NM0(AnonymousClass001.A09(), AbstractC47074Mbs.A00());
            this.A04 = nm0;
        }
        return nm0;
    }

    private synchronized NNK A02() {
        NNK nnk;
        nnk = this.A05;
        if (nnk == null) {
            nnk = new NNK();
            this.A05 = nnk;
        }
        return nnk;
    }

    public static List A03(C49124Nh4 c49124Nh4) {
        return (List) c49124Nh4.A01.snapshot().values().stream().filter(new C50219OHf(0)).collect(Collectors.toList());
    }

    private void A04() {
        A02().A04(this.A01.size());
        A02().A03(A03(this).size());
    }

    private void A05(Window window, LVK lvk, String str, String str2) {
        if (window != null) {
            OY0 oy0 = A09;
            AbstractC48721NNh.A00(oy0, "IABTabs.saveScreenshot_start");
            C46113Lqe c46113Lqe = (C46113Lqe) this.A01.get(str);
            A01().A03(lvk.A05(), window, str, str2, c46113Lqe != null ? AbstractC48728NNx.A01(null, c46113Lqe.A08) : null, BHb());
            AbstractC48721NNh.A00(oy0, "IABTabs.saveScreenshot_end");
        }
        OY0 oy02 = A09;
        AbstractC48721NNh.A00(oy02, "IABTabs.saveFavicon_start");
        A01().A04(lvk, str);
        AbstractC48721NNh.A00(oy02, "IABTabs.saveFavicon_end");
    }

    public static void A06(C49124Nh4 c49124Nh4, List list) {
        String str = !list.isEmpty() ? ((C46113Lqe) list.get(AnonymousClass001.A05(list))).A04 : "";
        list.forEach(new C50218OHd(c49124Nh4, 0));
        LruCache lruCache = c49124Nh4.A01;
        C46113Lqe c46113Lqe = (C46113Lqe) lruCache.get(str);
        if (c46113Lqe != null && (c49124Nh4.A03.A04.equals("") || lruCache.snapshot().containsKey(c49124Nh4.A03.A04))) {
            c49124Nh4.A03 = c46113Lqe;
        }
        c49124Nh4.A04();
        AbstractC48721NNh.A00(A09, "IABTabs.initializeStack_end");
    }

    private boolean A07() {
        if (this.A03.A04.equals("")) {
            return false;
        }
        return this.A01.snapshot().containsKey(this.A03.A04);
    }

    public void A08(String str) {
        OY0 oy0 = A09;
        AbstractC48721NNh.A00(oy0, "IABTabs.cleanUp_start");
        MQ4 mq4A00 = A00();
        C24750yX.A0G(str, 0);
        ECH.A0p(AbstractC47484Mit.A00).execute(new RunnableC50041OAf(mq4A00, str));
        NM0 nm0A01 = A01();
        NM0.A01(nm0A01, AbstractC10760Rg.A0Z(str, "_favicon_capture.png"));
        NM0.A01(nm0A01, AbstractC10760Rg.A0Z(str, "_web_view_capture.jpg"));
        NM0.A01(nm0A01, AbstractC10760Rg.A0Z(str, "_web_view_bundle.dat"));
        AbstractC48721NNh.A00(oy0, "IABTabs.cleanUp_end");
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean A6o(EnumC46579MGi enumC46579MGi, Integer num, String str, String str2, String str3) {
        if (!A0C.equals(enumC46579MGi) || A07()) {
            return false;
        }
        this.A06 = num;
        Integer num2 = C0RG.A01;
        Boolean boolValueOf = Boolean.valueOf(num == num2);
        if (this.A03.A04.equals("")) {
            return false;
        }
        OY0 oy0 = A09;
        AbstractC48721NNh.A00(oy0, "IABTabs.addNewTab_start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C46113Lqe c46113Lqe = this.A03;
        String str4 = c46113Lqe.A04;
        int i = c46113Lqe.A00;
        boolean zBooleanValue = boolValueOf.booleanValue();
        C24750yX.A0H(str4, 0, str2);
        C46113Lqe c46113Lqe2 = new C46113Lqe(str4, str, str2, str3, "", "", "", "", i, jCurrentTimeMillis, jCurrentTimeMillis, false, zBooleanValue);
        long j = c46113Lqe2.A01;
        NNK nnkA02 = A02();
        long jA06 = C18O.A06(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "tabs_dot_badge_last_click_in_millis"));
        if (AbstractC48728NNx.A01(null, c46113Lqe2.A08) != null && j > jA06) {
            NNK nnkA022 = A02();
            DMR(C273418w.A0B(nnkA022.A00).Atr(NNK.A02(nnkA022, "tabs_filter_num_new_ads_after_badge"), 0) + 1);
        }
        if (AbstractC47559MkP.A00.A01() && this.A06 == num2) {
            DMS(B2f() + 1);
        }
        ECH.A0p(AbstractC47484Mit.A00).execute(new RunnableC50042OAg(A00(), c46113Lqe2));
        this.A01.put(c46113Lqe2.A04, c46113Lqe2);
        this.A03 = c46113Lqe2;
        NNK nnkA023 = A02();
        A02().A04(C273418w.A0B(nnkA023.A00).Atr(NNK.A02(nnkA023, "tab_count"), 0) + 1);
        C46113Lqe c46113Lqe3 = this.A03;
        if (!c46113Lqe3.A04.equals("") && AbstractC48728NNx.A01(null, c46113Lqe3.A08) != null) {
            NNK nnkA024 = A02();
            A02().A03(C273418w.A0B(nnkA024.A00).Atr(NNK.A02(nnkA024, "ads_tab_count"), 0) + 1);
        }
        AbstractC48721NNh.A00(oy0, "IABTabs.addNewTab_end");
        return true;
    }

    @Override // p000X.InterfaceC50569OZe
    public void AFL() {
        this.A01.evictAll();
        this.A03 = A0A;
        A04();
        DMR(0);
    }

    @Override // p000X.InterfaceC50569OZe
    public void ANg(String str) {
        OY0 oy0 = A09;
        AbstractC48721NNh.A00(oy0, "IABTabs.deleteTab_start");
        C46113Lqe c46113Lqe = A0A;
        if (str.equals("")) {
            return;
        }
        LruCache lruCache = this.A01;
        C46113Lqe c46113Lqe2 = (C46113Lqe) lruCache.get(str);
        A08(str);
        lruCache.remove(str);
        A04();
        if (c46113Lqe2 != null) {
            long j = c46113Lqe2.A01;
            NNK nnkA02 = A02();
            long jA06 = C18O.A06(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "tabs_dot_badge_last_click_in_millis"));
            if (C46113Lqe.A00(c46113Lqe2) != null && j > jA06) {
                NNK nnkA022 = A02();
                DMR(C18N.A05(C273418w.A0B(nnkA022.A00), NNK.A02(nnkA022, "tabs_filter_num_new_ads_after_badge")) - 1);
            }
            AbstractC47559MkP.A00.A01();
        }
        if (str.equals(this.A03.A04)) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(lruCache.snapshot().values());
            if (!arrayListA0v.isEmpty()) {
                C46113Lqe c46113Lqe3 = (C46113Lqe) arrayListA0v.get(ECF.A06(arrayListA0v));
                this.A03 = c46113Lqe3;
                String str2 = c46113Lqe3.A04;
                AbstractC48721NNh.A00(oy0, "IABTabs.getWebViewBundle_start");
                Bundle bundleA02 = A01().A02(str2);
                AbstractC48721NNh.A00(oy0, "IABTabs.getWebViewBundle_end");
                this.A00 = bundleA02;
            }
        }
        if (lruCache.size() == 0) {
            this.A03 = c46113Lqe;
        }
        AbstractC48721NNh.A00(oy0, "IABTabs.deleteTab_end");
    }

    @Override // p000X.InterfaceC50569OZe
    public C46113Lqe AXU() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50569OZe
    public String AXV() {
        return this.A03.A04;
    }

    @Override // p000X.InterfaceC50569OZe
    public Bundle AXX() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // p000X.InterfaceC50569OZe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AYL() {
        int i;
        if (!A07()) {
            C46113Lqe c46113Lqe = this.A03;
            if (!c46113Lqe.A04.equals("")) {
                i = C46113Lqe.A00(c46113Lqe) == null ? 0 : 1;
            }
        }
        NNK nnkA02 = A02();
        return C18N.A05(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "ads_tab_count")) + i;
    }

    @Override // p000X.InterfaceC50569OZe
    public List AYM() throws ExecutionException, InterruptedException {
        Object obj = LAp.A00(ECH.A0p(AbstractC47484Mit.A00), A00(), 4).get();
        C24750yX.A0C(obj);
        A06(this, (List) obj);
        return A03(this);
    }

    @Override // p000X.InterfaceC50569OZe
    public ListenableFuture AYN() {
        MQ4 mq4A00 = A00();
        C273418w c273418w = AbstractC47484Mit.A00;
        ListenableFuture listenableFutureA00 = LAp.A00(ECH.A0p(c273418w), mq4A00, 5);
        C24750yX.A0C(listenableFutureA00);
        return C2AA.A02(new L7T(this, 5), listenableFutureA00, ECH.A0p(c273418w));
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean Ar8() {
        NNK nnkA02 = A02();
        return C18N.A1W(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "badge_nux_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean Ar9() {
        NNK nnkA02 = A02();
        return C18N.A1W(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "tabs_nux_tooltip_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public String As0(String str) {
        return AnonymousClass001.A0c(str, this.A07);
    }

    @Override // p000X.InterfaceC50569OZe
    public int B2f() {
        NNK nnkA02 = A02();
        return C18N.A05(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "tabs_num_new_oc_oe_ads_after_badge"));
    }

    @Override // p000X.InterfaceC50569OZe
    public Integer BDN() {
        return this.A06;
    }

    @Override // p000X.InterfaceC50569OZe
    public int BHb() {
        int i = !A07() ? 1 : 0;
        NNK nnkA02 = A02();
        return C18N.A05(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "tab_count")) + i;
    }

    @Override // p000X.InterfaceC50569OZe
    public ArrayList BHj(boolean z) throws ExecutionException, InterruptedException {
        if (z) {
            Object obj = LAp.A00(ECH.A0p(AbstractC47484Mit.A00), A00(), 4).get();
            C24750yX.A0C(obj);
            A06(this, (List) obj);
        }
        return AnonymousClass001.A0v(this.A01.snapshot().values());
    }

    @Override // p000X.InterfaceC50569OZe
    public List BHk() {
        return BHj(false);
    }

    @Override // p000X.InterfaceC50569OZe
    public ListenableFuture BHl() {
        MQ4 mq4A00 = A00();
        C273418w c273418w = AbstractC47484Mit.A00;
        final ListenableFuture listenableFutureA00 = LAp.A00(ECH.A0p(c273418w), mq4A00, 5);
        C24750yX.A0C(listenableFutureA00);
        listenableFutureA00.addListener(new Runnable() { // from class: X.OAe
            public static final String __redex_internal_original_name = "LegacyTabsController$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C49124Nh4.A06(this.A00, (List) listenableFutureA00.get());
                } catch (InterruptedException | ExecutionException e) {
                    C18960nH.A0H("LegacyTabsController", "Failed to fetch tabs", e);
                }
            }
        }, ECH.A0p(c273418w));
        return listenableFutureA00;
    }

    @Override // p000X.InterfaceC50569OZe
    public String BKk() {
        return this.A03.A08;
    }

    @Override // p000X.InterfaceC50569OZe
    public boolean BRw(String str) {
        return this.A07.containsKey(str);
    }

    @Override // p000X.InterfaceC50569OZe
    public void BdR(Context context, Integer num, String str, String str2, String str3, String str4) {
        if (str4 == null) {
            str4 = "";
        }
        AbstractC47075Mbt.A00(context, str, str3, str2, str4);
    }

    @Override // p000X.InterfaceC50569OZe
    public Map Bi5() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AbstractC22353AkE.A10(this.A01.snapshot().values().stream().filter(new C50219OHf(1)).collect(Collectors.toList()));
        while (itA10.hasNext()) {
            C46113Lqe c46113Lqe = (C46113Lqe) itA10.next();
            String strA00 = C46113Lqe.A00(c46113Lqe);
            if (strA00 != null && !mapA0w.containsKey(strA00)) {
                mapA0w.put(strA00, c46113Lqe.A04);
            }
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC50569OZe
    public void CjT(String str) {
        C46113Lqe c46113Lqe;
        if (this.A03.A04.equals(str) || str.equals("") || (c46113Lqe = (C46113Lqe) this.A01.get(str)) == null) {
            return;
        }
        this.A03 = c46113Lqe;
        String str2 = c46113Lqe.A04;
        OY0 oy0 = A09;
        AbstractC48721NNh.A00(oy0, "IABTabs.getWebViewBundle_start");
        Bundle bundleA02 = A01().A02(str2);
        AbstractC48721NNh.A00(oy0, "IABTabs.getWebViewBundle_end");
        this.A00 = bundleA02;
    }

    @Override // p000X.InterfaceC50569OZe
    public void Ck7(String str, String str2) {
        this.A07.put(str, str2);
    }

    @Override // p000X.InterfaceC50569OZe
    public void Con(String str) {
        this.A07.remove(str);
    }

    @Override // p000X.InterfaceC50569OZe
    public void Ctc(Window window, EnumC46573MGa enumC46573MGa, LVK lvk, String str) {
        if (C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962173617193L) && A0D.contains(enumC46573MGa) && lvk != null) {
            A05(window, lvk, this.A03.A04, str);
            String str2 = this.A03.A04;
            OY0 oy0 = A09;
            AbstractC48721NNh.A00(oy0, "IABTabs.saveWebViewBundle_start");
            Bundle bundleA0G = C18N.A0G();
            lvk.A0A(bundleA0G);
            A01().A05(str2, bundleA0G);
            AbstractC48721NNh.A00(oy0, "IABTabs.saveWebViewBundle_end");
        }
    }

    @Override // p000X.InterfaceC50569OZe
    public void D4W() {
        this.A06 = null;
    }

    @Override // p000X.InterfaceC50569OZe
    public void DHW(Window window, EnumC46574MGb enumC46574MGb, LVK lvk, String str) {
        if (A0E.contains(enumC46574MGb)) {
            OY0 oy0 = A09;
            AbstractC48721NNh.A00(oy0, "IABTabs.updateActiveTab_start");
            if (A07()) {
                String strA0G = lvk != null ? lvk.A0G() : this.A03.A07;
                String strA0H = (lvk == null || lvk.A0H() == null) ? this.A03.A09 : lvk.A0H();
                C46113Lqe c46113Lqe = this.A03;
                String str2 = c46113Lqe.A04;
                String str3 = c46113Lqe.A08;
                long j = c46113Lqe.A01;
                int i = c46113Lqe.A00;
                boolean z = c46113Lqe.A0B;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C24750yX.A0G(str2, 0);
                C18Q.A0W(strA0H, strA0G, str3);
                this.A03 = new C46113Lqe(str2, strA0H, strA0G, str3, "", "", "", "", i, j, jCurrentTimeMillis, false, z);
                MQ4 mq4A00 = A00();
                C46113Lqe c46113Lqe2 = this.A03;
                C24750yX.A0G(c46113Lqe2, 0);
                ECH.A0p(AbstractC47484Mit.A00).execute(new RunnableC50043OAh(mq4A00, c46113Lqe2));
                if (!C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962173617193L) && lvk != null) {
                    A05(window, lvk, this.A03.A04, str);
                    String str4 = this.A03.A04;
                    AbstractC48721NNh.A00(oy0, "IABTabs.saveWebViewBundle_start");
                    Bundle bundleA0G = C18N.A0G();
                    lvk.A0A(bundleA0G);
                    A01().A05(str4, bundleA0G);
                    AbstractC48721NNh.A00(oy0, "IABTabs.saveWebViewBundle_end");
                }
                LruCache lruCache = this.A01;
                C46113Lqe c46113Lqe3 = this.A03;
                lruCache.put(c46113Lqe3.A04, c46113Lqe3);
                AbstractC48721NNh.A00(oy0, "IABTabs.updateActiveTab_end");
            }
        }
    }

    @Override // p000X.InterfaceC50569OZe
    public void DIa() {
        NNK nnkA02 = A02();
        C18O.A1H(NNK.A00(nnkA02), NNK.A02(nnkA02, "tabs_dot_badge_clicked_count"), C18N.A05(C273418w.A0B(nnkA02.A00), NNK.A02(nnkA02, "tabs_dot_badge_clicked_count")));
        C48c c48cA00 = NNK.A00(nnkA02);
        c48cA00.CkB(NNK.A02(nnkA02, "tabs_dot_badge_last_click_in_millis"), System.currentTimeMillis());
        c48cA00.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMK() {
        NNK nnkA02 = A02();
        AbstractC22359AkK.A1Q(NNK.A00(nnkA02), NNK.A02(nnkA02, "has_accessed_tabs"));
    }

    @Override // p000X.InterfaceC50569OZe
    public void DML() {
        NNK nnkA02 = A02();
        AbstractC22359AkK.A1Q(NNK.A00(nnkA02), NNK.A02(nnkA02, "tabs_nux_tooltip_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMM() {
        NNK nnkA02 = A02();
        AbstractC22359AkK.A1Q(NNK.A00(nnkA02), NNK.A02(nnkA02, "badge_nux_has_been_shown"));
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMQ() {
        NNK nnkA02 = A02();
        C48c c48cA00 = NNK.A00(nnkA02);
        c48cA00.CkB(NNK.A02(nnkA02, "tabs_dot_badge_last_click_in_millis"), System.currentTimeMillis());
        c48cA00.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMR(int i) {
        NNK nnkA02 = A02();
        C48c c48cA00 = NNK.A00(nnkA02);
        c48cA00.Ck8(NNK.A02(nnkA02, "tabs_filter_num_new_ads_after_badge"), i);
        c48cA00.commit();
    }

    @Override // p000X.InterfaceC50569OZe
    public void DMS(int i) {
        NNK nnkA02 = A02();
        C48c c48cA00 = NNK.A00(nnkA02);
        c48cA00.Ck8(NNK.A02(nnkA02, "tabs_num_new_oc_oe_ads_after_badge"), i);
        c48cA00.commit();
    }
}
