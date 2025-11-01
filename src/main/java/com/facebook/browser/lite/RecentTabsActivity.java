package com.facebook.browser.lite;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC08940Hq;
import p000X.AbstractC16250gj;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC41551rr;
import p000X.AbstractC42681u7;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47072Mbq;
import p000X.AbstractC47559MkP;
import p000X.AbstractC48721NNh;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BTO;
import p000X.C03R;
import p000X.C05A;
import p000X.C07290Ad;
import p000X.C07950Cz;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22862Asu;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C32371Zp;
import p000X.C41601rw;
import p000X.C43411vV;
import p000X.C44832L7p;
import p000X.C44873L9n;
import p000X.C45045LLn;
import p000X.C46099LqA;
import p000X.C46113Lqe;
import p000X.C46925MWo;
import p000X.C47076Mbu;
import p000X.C47666MmC;
import p000X.C48899Ncv;
import p000X.C49103NgZ;
import p000X.C50358ONu;
import p000X.C55321RfK;
import p000X.EnumC41571rt;
import p000X.HT6;
import p000X.HTW;
import p000X.ILP;
import p000X.INH;
import p000X.INK;
import p000X.InterfaceC50569OZe;
import p000X.JW1;
import p000X.JWT;
import p000X.L72;
import p000X.L9C;
import p000X.LDK;
import p000X.LM3;
import p000X.LM5;
import p000X.MFW;
import p000X.MFX;
import p000X.MOP;
import p000X.NEG;
import p000X.NGS;
import p000X.NOT;
import p000X.SY2;
import p000X.ViewOnClickListenerC48818NbV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RecentTabsActivity extends FbFragmentActivity {
    public RecyclerView A00;
    public FbUserSession A01;
    public C45045LLn A02;
    public LithoView A03;
    public final NGS A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function2 A0A;
    public final Function3 A0B;
    public final Function3 A0C;
    public final Function3 A0D;
    public String A05 = "";
    public String A04 = "";

    public RecentTabsActivity() {
        NGS ngs;
        C47076Mbu c47076Mbu = NGS.A05;
        C49103NgZ c49103NgZ = new C49103NgZ(19791876, 0);
        NOT notA00 = NOT.A00();
        C50358ONu c50358ONu = C50358ONu.A00;
        C24750yX.A0G(c50358ONu, 2);
        synchronized (c47076Mbu) {
            ngs = NGS.A04;
            if (ngs == null) {
                ngs = new NGS();
                ngs.A02 = c49103NgZ;
                ngs.A01 = notA00;
                ngs.A03 = c50358ONu;
                ngs.A00 = -1L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                NGS.A04 = ngs;
            }
        }
        this.A06 = ngs;
        this.A0A = new HTW(this, 12);
        this.A0D = new HT6(this, 3);
        this.A0C = new HT6(this, 2);
        this.A0B = new HT6(this, 1);
        this.A09 = new L72(this, 30);
        this.A07 = new L72(this, 28);
        this.A08 = new L72(this, 29);
    }

    public static final MFX A1A(String str) {
        Object objA0u;
        String strA0r;
        Iterator<E> it = MFX.A00.iterator();
        while (true) {
            objA0u = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strName = ((MFX) next).name();
            if (str != null && (strA0r = AbstractC93744aC.A0r(str)) != null) {
                Locale locale = Locale.ENGLISH;
                C24750yX.A0D(locale);
                objA0u = AbstractC44810L6p.A0u(locale, strA0r);
            }
            if (C24750yX.areEqual(strName, objA0u)) {
                objA0u = next;
                break;
            }
        }
        return (MFX) objA0u;
    }

    public static final String A1B(RecentTabsActivity recentTabsActivity, String str) {
        String strA0i;
        if (C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 2342163971384886290L)) {
            return recentTabsActivity.A05;
        }
        if (str == null) {
            String stringExtra = recentTabsActivity.getIntent().getStringExtra("BrowserLiteIntent.SESSION_ID");
            if (stringExtra != null) {
                return stringExtra;
            }
            String stringExtra2 = recentTabsActivity.getIntent().getStringExtra("TAB_ICON_IAB_SESSION_ID");
            return stringExtra2 == null ? "" : stringExtra2;
        }
        if (AbstractC47072Mbq.A00().BRw(str)) {
            strA0i = AbstractC47072Mbq.A00().As0(str);
            if (strA0i == null) {
                strA0i = "";
            }
        } else {
            strA0i = C18P.A0i();
            AbstractC47072Mbq.A00().Ck7(str, strA0i);
        }
        recentTabsActivity.getIntent().putExtra("BrowserLiteIntent.SESSION_ID", strA0i);
        return strA0i;
    }

    public static final void A1C(RecentTabsActivity recentTabsActivity) {
        NGS ngs = recentTabsActivity.A06;
        int iA00 = InterfaceC50569OZe.A00();
        String strA1B = A1B(recentTabsActivity, null);
        C24750yX.A0G(strA1B, 1);
        String[] strArr = {"IABTabs.recentTabs.backPress", "IABTabs.recentTabs_end"};
        int i = 0;
        do {
            AbstractC48721NNh.A00(ngs.A02, strArr[i]);
            i++;
        } while (i < 2);
        NGS.A00(new C46099LqA(null, null, null, null, null, "", strA1B, null, null, iA00), ngs, "ACTION_CLOSE_TAB_SWITCHER", "CALL_EXTENSION_BROWSER_TABS_CLOSE", true);
        recentTabsActivity.finish();
    }

    public static final void A1D(RecentTabsActivity recentTabsActivity, C46113Lqe c46113Lqe) {
        InterfaceC50569OZe interfaceC50569OZeA00 = AbstractC47072Mbq.A00();
        Integer num = C0RG.A00;
        String str = c46113Lqe.A09;
        String str2 = c46113Lqe.A04;
        interfaceC50569OZeA00.BdR(recentTabsActivity, num, str, A1B(recentTabsActivity, str2), str2, c46113Lqe.A08);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01aa A[PHI: r24
      0x01aa: PHI (r24v1 java.lang.String) = 
      (r24v0 java.lang.String)
      (r24v0 java.lang.String)
      (r24v0 java.lang.String)
      (r24v2 java.lang.String)
      (r24v2 java.lang.String)
      (r24v2 java.lang.String)
     binds: [B:127:0x0020, B:138:0x0071, B:150:0x00b1, B:226:0x0500, B:194:0x031b, B:196:0x0349] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        LithoView lithoView;
        MFX mfxA1A;
        View viewFindViewById;
        C46113Lqe c46113LqeAXU;
        InterfaceC50569OZe interfaceC50569OZeA00;
        String str;
        String strA0k;
        String strA0k2;
        SY2 sy2;
        LithoView lithoView2;
        Object next;
        if (!C07950Cz.A03().A04(this, getIntent(), this)) {
            finish();
            return;
        }
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A01 = fbUserSessionA0B;
        String str2 = "fbUserSession";
        if (fbUserSessionA0B != null) {
            C32371Zp c32371Zp = (C32371Zp) C1C7.A02(null, fbUserSessionA0B, 67005);
            AbstractC41551rr.A03(this, true);
            boolean zA06 = c32371Zp.A06();
            Window window = getWindow();
            if (window != null) {
                C43411vV.A02(window, new C41601rw(this, null).A00(EnumC41571rt.A0x));
                C43411vV.A03(window, zA06);
            }
            super.A31(bundle);
            setContentView(C01932._name_removed__res_0x7f1e06bf);
            String stringExtra = getIntent().getStringExtra("RECENT_TABS_AUTO_CLOSE_ALL");
            if (stringExtra != null && stringExtra.equals("RECENT_TABS_AUTO_CLOSE_ALL")) {
                AbstractC47072Mbq.A00().AFL();
                A1C(this);
                return;
            }
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C24750yX.A0O(str2);
            } else {
                String stringExtra2 = getIntent().getStringExtra("RECENT_TABS_INITIAL_DATA_FILTER");
                if (stringExtra2 != null) {
                    Iterator<E> it = MFW.A00.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        String strName = ((MFW) next).name();
                        String strA0r = AbstractC93744aC.A0r(stringExtra2);
                        Locale locale = Locale.ENGLISH;
                        C24750yX.A0D(locale);
                        if (C24750yX.areEqual(strName, AbstractC44810L6p.A0u(locale, strA0r))) {
                            break;
                        }
                    }
                    MFW mfw = (MFW) next;
                    if (mfw == null) {
                        mfw = MFW.A02;
                    }
                    FbUserSession fbUserSession2 = this.A01;
                    if (fbUserSession2 != null) {
                        MOP mop = new MOP();
                        mop.A00 = fbUserSession2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C46925MWo c46925MWo = new C46925MWo();
                        c46925MWo.A00 = mop;
                        c46925MWo.A01 = C273518x.A00(131131);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C47666MmC c47666MmC = new C47666MmC();
                        NGS ngs = this.A06;
                        String strA1B = A1B(this, null);
                        InterfaceC50569OZe interfaceC50569OZeA002 = AbstractC47072Mbq.A00();
                        C24750yX.A0G(interfaceC50569OZeA002, 5);
                        AbstractC22360AkL.A1P(ngs, strA1B);
                        RecentTabsDataProvider recentTabsDataProvider = new RecentTabsDataProvider();
                        recentTabsDataProvider.A01 = fbUserSession;
                        recentTabsDataProvider.A02 = mfw;
                        recentTabsDataProvider.A05 = c46925MWo;
                        recentTabsDataProvider.A03 = c47666MmC;
                        recentTabsDataProvider.A04 = interfaceC50569OZeA002;
                        recentTabsDataProvider.A06 = ngs;
                        recentTabsDataProvider.A07 = strA1B;
                        recentTabsDataProvider.A00 = interfaceC50569OZeA002.B2f();
                        MFW mfw2 = MFW.A02;
                        C03R c03rA17 = C18N.A17(mfw2, new C55321RfK(recentTabsDataProvider, 4));
                        MFW mfw3 = MFW.A03;
                        recentTabsDataProvider.A09 = AbstractC93754aD.A0y(mfw3, new C55321RfK(recentTabsDataProvider, 5), c03rA17);
                        recentTabsDataProvider.A08 = AbstractC93754aD.A0y(mfw3, new C55321RfK(recentTabsDataProvider, 3), C18N.A17(mfw2, new C55321RfK(recentTabsDataProvider, 2)));
                        recentTabsDataProvider.A0A = C05A.A0E();
                        MFW mfw4 = recentTabsDataProvider.A02;
                        C17700kr c17700kr = C17700kr.A00;
                        C0VW c0vw = new C0VW(C18N.A17(mfw4, c17700kr));
                        recentTabsDataProvider.A0B = c0vw;
                        recentTabsDataProvider.A0C = new C07290Ad(null, c0vw);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        try {
                            InterfaceC50569OZe interfaceC50569OZeA003 = AbstractC47072Mbq.A00();
                            LDK ldk = new LDK(this, 5);
                            C24750yX.A0G(interfaceC50569OZeA003, 1);
                            C48899Ncv c48899Ncv = new C48899Ncv();
                            c48899Ncv.A00 = interfaceC50569OZeA003;
                            c48899Ncv.A01 = recentTabsDataProvider;
                            c48899Ncv.A02 = ngs;
                            c48899Ncv.A03 = ldk;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A02 = (C45045LLn) new ViewModelProvider(this, c48899Ncv).get(new C08O(C45045LLn.class));
                            NEG neg = AbstractC47559MkP.A00;
                            C273418w c273418w = AbstractC47559MkP.A01;
                            if (C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962172437530L)) {
                                AbstractC42681u7.A02(null, null, new C44832L7p(this, null, 42), LifecycleOwnerKt.getLifecycleScope(this), 3);
                            }
                            AbstractC48721NNh.A00(ngs.A02, new String[]{"IABTabs.recentTabs_start"}[0]);
                            String stringExtra3 = getIntent().getStringExtra("BrowserLiteIntent.SESSION_ID");
                            if (stringExtra3 == null) {
                                stringExtra3 = AbstractC44814L6t.A0i(getIntent(), "TAB_ICON_IAB_SESSION_ID");
                            }
                            this.A05 = stringExtra3;
                            this.A04 = AbstractC47072Mbq.A00().AXV();
                            RecyclerView recyclerView = (RecyclerView) findViewById(R.id._name_removed__res_0x7f0b12b9);
                            if (recyclerView == null) {
                                return;
                            }
                            this.A00 = recyclerView;
                            LithoView lithoView3 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b12b1);
                            if (lithoView3 == null) {
                                return;
                            }
                            this.A03 = lithoView3;
                            Integer num = C0RG.A0u;
                            String strA0k3 = AbstractC93744aC.A0k(getResources(), R.string._name_removed__res_0x7f1401bd);
                            Integer num2 = C0RG.A00;
                            JWT jwt = new JWT(strA0k3, null, num2);
                            JW1 jw1 = new JW1(AbstractC93744aC.A0k(getResources(), R.string._name_removed__res_0x7f1401bc), null);
                            C24750yX.A0G(num, 1);
                            C24750yX.A0G(num2, 5);
                            INK ink = new INK();
                            ink.A05 = num;
                            ink.A03 = jwt;
                            ink.A02 = jw1;
                            ink.A06 = true;
                            ink.A04 = num2;
                            ink.A00 = null;
                            ink.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView3.A10(ink);
                            C45045LLn c45045LLn = this.A02;
                            String str3 = "viewModel";
                            str2 = "viewModel";
                            if (c45045LLn != null) {
                                LDK ldk2 = new LDK(c45045LLn, 2);
                                C44873L9n c44873L9n = new C44873L9n(c45045LLn, 2);
                                Function2 function2 = this.A0A;
                                LDK ldk3 = new LDK(c45045LLn, 3);
                                Function3 function3 = this.A0D;
                                Function3 function32 = this.A0C;
                                C24750yX.A0G(c17700kr, 1);
                                C24750yX.A0G(function2, 4);
                                AbstractC22360AkL.A1P(function3, function32);
                                LM5 lm5 = new LM5();
                                lm5.A00 = c17700kr;
                                lm5.A03 = ldk2;
                                lm5.A02 = c44873L9n;
                                lm5.A05 = function2;
                                lm5.A04 = ldk3;
                                lm5.A07 = function3;
                                lm5.A06 = function32;
                                lm5.A01 = AnonymousClass001.A0v(c17700kr);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, false, 2, 1);
                                L9C l9c = new L9C(lm5, 35);
                                LM3 lm3 = new LM3();
                                lm3.A00 = 2;
                                lm3.A01 = l9c;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gridLayoutManager.A03 = lm3;
                                RecyclerView recyclerView2 = this.A00;
                                str3 = "tabsGrid";
                                if (recyclerView2 != null) {
                                    recyclerView2.A19(lm5);
                                    recyclerView2.A1G(gridLayoutManager);
                                    if (C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962172437530L)) {
                                        RecyclerView recyclerView3 = this.A00;
                                        if (recyclerView3 != null) {
                                            recyclerView3.A1J(new C22862Asu(this, 2));
                                            lithoView = this.A03;
                                            if (lithoView != null) {
                                            }
                                        }
                                    } else {
                                        lithoView = this.A03;
                                        if (lithoView != null) {
                                            str3 = "emptyLayout";
                                        } else {
                                            lithoView.setVisibility(8);
                                            RecyclerView recyclerView4 = this.A00;
                                            if (recyclerView4 != null) {
                                                recyclerView4.setVisibility(0);
                                                View viewFindViewById2 = findViewById(R.id._name_removed__res_0x7f0b12b0);
                                                if (viewFindViewById2 != null) {
                                                    ViewOnClickListenerC48818NbV.A01(viewFindViewById2, this, 3);
                                                }
                                                View viewFindViewById3 = findViewById(R.id._name_removed__res_0x7f0b12b8);
                                                if (viewFindViewById3 != null) {
                                                    ViewOnClickListenerC48818NbV.A01(viewFindViewById3, this, 4);
                                                }
                                                C44832L7p.A01(this, LifecycleOwnerKt.getLifecycleScope(this), 43);
                                                if (!C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962171257875L) || (lithoView2 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b12b6)) == null) {
                                                    Intent intent = getIntent();
                                                    Resources resources = getResources();
                                                    int iB2f = AbstractC47072Mbq.A00().B2f();
                                                    C24750yX.A0G(intent, 0);
                                                    C24750yX.A0G(resources, 1);
                                                    mfxA1A = A1A(intent.getStringExtra("TABS_ICON_BADGE_REASON"));
                                                    if (mfxA1A != null) {
                                                        int iOrdinal = mfxA1A.ordinal();
                                                        if (iOrdinal == 1) {
                                                            strA0k = AbstractC93744aC.A0k(resources, R.string._name_removed__res_0x7f140127);
                                                            strA0k2 = AbstractC93744aC.A0k(resources, R.string._name_removed__res_0x7f140126);
                                                            sy2 = SY2.AIQ;
                                                        } else if (iOrdinal == 0) {
                                                            strA0k = AbstractC93744aC.A0k(resources, R.string._name_removed__res_0x7f140121);
                                                            strA0k2 = resources.getString(R.string._name_removed__res_0x7f14011f, AnonymousClass001.A1Z(iB2f));
                                                            C24750yX.A0C(strA0k2);
                                                            sy2 = SY2.AAT;
                                                        }
                                                        BTO bto = new BTO(sy2, strA0k, strA0k2);
                                                        LithoView lithoView4 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b12b7);
                                                        if (lithoView4 != null) {
                                                            MFX mfxA1A2 = A1A(AbstractC44811L6q.A0X(this, "TABS_ICON_BADGE_REASON"));
                                                            String strA0k4 = AbstractC93744aC.A0k(getResources(), R.string._name_removed__res_0x7f140120);
                                                            Function0 function0 = this.A09;
                                                            Function0 function02 = this.A08;
                                                            Function0 function03 = this.A07;
                                                            C24750yX.A0G(function0, 4);
                                                            C18O.A1O(function02, 5, function03);
                                                            INH inh = new INH();
                                                            inh.A00 = mfxA1A2;
                                                            inh.A01 = bto;
                                                            inh.A02 = strA0k4;
                                                            inh.A05 = function0;
                                                            inh.A04 = function02;
                                                            inh.A03 = function03;
                                                            inh.A06 = C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962172961824L);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            lithoView4.A10(inh);
                                                            lithoView4.setVisibility(0);
                                                            if (mfxA1A2 == MFX.A03) {
                                                                AbstractC47072Mbq.A00().DMM();
                                                            } else {
                                                                C45045LLn c45045LLn2 = this.A02;
                                                                if (c45045LLn2 != null) {
                                                                    MFW mfw5 = (MFW) c45045LLn2.A05.getValue();
                                                                    int iA00 = InterfaceC50569OZe.A00();
                                                                    String strA1B2 = A1B(this, null);
                                                                    C24750yX.A0G(mfw5, 1);
                                                                    C24750yX.A0G(strA1B2, 2);
                                                                    NGS.A00(new C46099LqA(null, mfw5, null, null, null, "", strA1B2, null, null, iA00), ngs, "ACTION_NEW_TABS_CONTEXTUAL_MESSAGE_SHOWN", "CALL_EXTENSION_BROWSER_NEW_TABS_CONTEXTUAL_MESSAGE_SHOWN", true);
                                                                }
                                                                C24750yX.A0O(str2);
                                                            }
                                                        }
                                                    }
                                                    if (neg.A01()) {
                                                        AbstractC47072Mbq.A00().DMQ();
                                                        AbstractC47072Mbq.A00().DMS(0);
                                                    }
                                                    if (!C18N.A1X(AbstractC93744aC.A0L(c273418w), 2342163971384886290L) && (c46113LqeAXU = AbstractC47072Mbq.A00().AXU()) != null) {
                                                        interfaceC50569OZeA00 = AbstractC47072Mbq.A00();
                                                        str = c46113LqeAXU.A04;
                                                        if (!interfaceC50569OZeA00.BRw(str)) {
                                                            AbstractC47072Mbq.A00().Ck7(str, this.A05);
                                                        }
                                                    }
                                                    int iA002 = InterfaceC50569OZe.A00();
                                                    int iAYL = AbstractC47072Mbq.A00().AYL();
                                                    String strA1B3 = A1B(this, null);
                                                    C24750yX.A0G(strA1B3, 2);
                                                    ngs.A00 = AnonymousClass001.A07(ngs.A03.invoke());
                                                    AbstractC48721NNh.A00(ngs.A02, new String[]{"IABTabs.recentTabs.Complete"}[0]);
                                                    NGS.A00(new C46099LqA(null, null, null, Integer.valueOf(iAYL), null, "", strA1B3, null, null, iA002), ngs, "ACTION_LAUNCH_TAB_SWITCHER", "CALL_EXTENSION_BROWSER_TABS_ICON_CLICK", false);
                                                    viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b12ba);
                                                    if (viewFindViewById == null) {
                                                        viewFindViewById.setAccessibilityHeading(true);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                C45045LLn c45045LLn3 = this.A02;
                                                if (c45045LLn3 != null) {
                                                    Object value = c45045LLn3.A05.getValue();
                                                    List listA1H = AbstractC16250gj.A1H(AbstractC22356AkH.A1b(mfw3, getResources().getString(R.string._name_removed__res_0x7f14018f), C18N.A17(mfw2, getResources().getString(R.string._name_removed__res_0x7f14000d))));
                                                    C45045LLn c45045LLn4 = this.A02;
                                                    if (c45045LLn4 != null) {
                                                        C0WC c0wc = c45045LLn4.A05;
                                                        LDK ldk4 = new LDK(this, 4);
                                                        C24750yX.A0G(c0wc, 2);
                                                        ILP ilp = new ILP();
                                                        ilp.A00 = listA1H;
                                                        ilp.A02 = c0wc;
                                                        ilp.A01 = ldk4;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView2.A10(ilp);
                                                        lithoView2.setVisibility(0);
                                                        int iA003 = InterfaceC50569OZe.A00();
                                                        String strA1B4 = A1B(this, null);
                                                        C24750yX.A0G(strA1B4, 1);
                                                        NGS.A00(new C46099LqA(null, null, null, null, null, "", strA1B4, null, null, iA003), ngs, "ACTION_TABS_GRID_FILTER_ALL_TABS_BUTTON_SHOWN", "CALL_EXTENSION_BROWSER_TABS_GRID_FILTER_ALL_TABS_BUTTON_SHOWN", true);
                                                        NGS.A00(new C46099LqA(null, null, null, null, null, "", strA1B4, null, null, iA003), ngs, "ACTION_TABS_GRID_FILTER_SHOPPING_TABS_BUTTON_SHOWN", "CALL_EXTENSION_BROWSER_TABS_GRID_FILTER_SHOPPING_TABS_BUTTON_SHOWN", true);
                                                        int iA004 = InterfaceC50569OZe.A00();
                                                        String strA1B5 = A1B(this, null);
                                                        if (value == mfw3) {
                                                            ngs.A02(iA004, strA1B5);
                                                            AbstractC47072Mbq.A00().DIa();
                                                            AbstractC47072Mbq.A00().DMQ();
                                                            AbstractC47072Mbq.A00().DMR(0);
                                                        } else {
                                                            ngs.A01(iA004, strA1B5);
                                                        }
                                                        Intent intent2 = getIntent();
                                                        Resources resources2 = getResources();
                                                        int iB2f2 = AbstractC47072Mbq.A00().B2f();
                                                        C24750yX.A0G(intent2, 0);
                                                        C24750yX.A0G(resources2, 1);
                                                        mfxA1A = A1A(intent2.getStringExtra("TABS_ICON_BADGE_REASON"));
                                                        if (mfxA1A != null) {
                                                        }
                                                        if (neg.A01()) {
                                                        }
                                                        if (!C18N.A1X(AbstractC93744aC.A0L(c273418w), 2342163971384886290L)) {
                                                            interfaceC50569OZeA00 = AbstractC47072Mbq.A00();
                                                            str = c46113LqeAXU.A04;
                                                            if (!interfaceC50569OZeA00.BRw(str)) {
                                                            }
                                                        }
                                                        int iA0022 = InterfaceC50569OZe.A00();
                                                        int iAYL2 = AbstractC47072Mbq.A00().AYL();
                                                        String strA1B32 = A1B(this, null);
                                                        C24750yX.A0G(strA1B32, 2);
                                                        ngs.A00 = AnonymousClass001.A07(ngs.A03.invoke());
                                                        AbstractC48721NNh.A00(ngs.A02, new String[]{"IABTabs.recentTabs.Complete"}[0]);
                                                        NGS.A00(new C46099LqA(null, null, null, Integer.valueOf(iAYL2), null, "", strA1B32, null, null, iA0022), ngs, "ACTION_LAUNCH_TAB_SWITCHER", "CALL_EXTENSION_BROWSER_TABS_ICON_CLICK", false);
                                                        viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b12ba);
                                                        if (viewFindViewById == null) {
                                                        }
                                                    }
                                                }
                                                C24750yX.A0O(str2);
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str3);
                        } catch (IllegalStateException unused) {
                            finish();
                            return;
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0016  */
    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void finish() {
        boolean z;
        AbstractC08940Hq.A01(this);
        String stringExtra = getIntent().getStringExtra("RECENT_TABS_AUTO_CLOSE_ALL");
        if (stringExtra != null) {
            z = true;
            if (!stringExtra.equals("RECENT_TABS_AUTO_CLOSE_ALL")) {
                z = false;
                C46113Lqe c46113LqeAXU = AbstractC47072Mbq.A00().AXU();
                if (c46113LqeAXU != null && !C24750yX.areEqual(c46113LqeAXU.A04, this.A04)) {
                    A1D(this, c46113LqeAXU);
                }
            }
        }
        NOT.A00().A05(C18N.A0G(), ZonePolicy.A03, "BROWSER_TABS_CLOSE", C05A.A03(AbstractC22356AkH.A1b("tabs_close_browser_on_back", Boolean.valueOf(z), C18N.A17("tab_count", String.valueOf(InterfaceC50569OZe.A00())))));
        super.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1990199963);
        super.onResume();
        NGS ngs = this.A06;
        AbstractC48721NNh.A00(ngs.A02, new String[]{"IABTabs.recentTabs.Resume"}[0]);
        C0DX.A07(-551133519, iA00);
    }
}
