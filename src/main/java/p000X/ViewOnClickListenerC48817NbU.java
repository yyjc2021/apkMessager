package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.browser.lite.chrome.container.BondiBrowserHeader;
import com.facebook.browser.lite.chrome.container.DefaultBrowserLiteChrome;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABOpenMenuEvent;
import com.facebook.iabeventlogging.model.IABUnifiedEvent;
import com.facebook.messaging.messengerkids.plugins.core.threadsettingsrow.ParentalControlsRow;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.p2p.messenger.plugins.threadsettingsactionbutton.payentrypoint.ThreadSettingsPaymentsActionButton;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.user.model.User;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.NbU */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48817NbU implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2836$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public ViewOnClickListenerC48817NbU(int i, Object obj, Object obj2, Object obj3) {
        this.f2836$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    public static void A00(View view, Object obj, Object obj2, Object obj3, int i) {
        view.setOnClickListener(new ViewOnClickListenerC48817NbU(i, obj, obj2, obj3));
    }

    public static void A01(QuickPromotionDefinition.Action action, NM5 nm5, ViewOnClickListenerC48817NbU viewOnClickListenerC48817NbU) {
        if (AbstractC33474FqD.A00(action)) {
            LC1 lc1 = (LC1) viewOnClickListenerC48817NbU.A01;
            nm5.A03();
            lc1.A00();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        NLh nLhA00;
        IABEvent iABOpenMenuEvent;
        InterfaceC50565OYz interfaceC50565OYz;
        switch (this.f2836$t) {
            case 0:
                iA05 = C0DX.A05(-1521931540);
                OZQ ozq = (OZQ) this.A00;
                if (ozq != null) {
                    OZQ.A00(ozq, MJR.A1Y);
                }
                InterfaceC50561OYr interfaceC50561OYr = ((BondiBrowserHeader) this.A02).A0B;
                if (interfaceC50561OYr != null) {
                    Integer num = (Integer) this.A01;
                    C0X0 parentFragmentManager = interfaceC50561OYr.getParentFragmentManager();
                    List listEmptyList = Collections.emptyList();
                    C24750yX.A0C(listEmptyList);
                    AbstractC40368JBl.A00(num, listEmptyList).A0x(parentFragmentManager, C37795Hxc.__redex_internal_original_name);
                }
                i = 1357104796;
                break;
            case 1:
                iA05 = C0DX.A05(-1209621006);
                DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) this.A00;
                if (defaultBrowserLiteChrome.A06 != null) {
                    NOT notA00 = NOT.A00();
                    C48408N3o c48408N3o = ((LLK) defaultBrowserLiteChrome.A06).A0f;
                    if (c48408N3o.A0g) {
                        long jA00 = C48408N3o.A00(c48408N3o);
                        iABOpenMenuEvent = new IABOpenMenuEvent(MJe.A0O, c48408N3o.A0a, jA00, jA00);
                    } else {
                        iABOpenMenuEvent = IABEvent.A04;
                    }
                    notA00.A04(defaultBrowserLiteChrome.A02, iABOpenMenuEvent, ((LLK) defaultBrowserLiteChrome.A06).A0g);
                }
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                AbstractCollection abstractCollection = (AbstractCollection) this.A01;
                LVK lvkBKL = defaultBrowserLiteChrome.A07.BKL();
                if (lvkBKL != null && !TextUtils.isEmpty(lvkBKL.A0H()) && defaultBrowserLiteChrome.A06 != null) {
                    HashSet hashSetA0y = C18N.A0y(Collections.singleton("SAVE_LINK"));
                    NLh nLh = new NLh();
                    Context context = defaultBrowserLiteChrome.A00;
                    InterfaceC50550OYb interfaceC50550OYb = defaultBrowserLiteChrome.A07;
                    InterfaceC50561OYr interfaceC50561OYr2 = defaultBrowserLiteChrome.A06;
                    HashSet hashSet = defaultBrowserLiteChrome.A0A;
                    NLh nLh2 = new NLh("le_top_menu");
                    nLh.A03(nLh2);
                    LUS lus = new LUS();
                    lus.A05 = interfaceC50550OYb.ADW();
                    nLh2.A03(lus);
                    nLh2.A03(new LUV());
                    nLh2.A03(new LUW());
                    if (hashSet != null) {
                        boolean zContains = hashSet.contains(((LLK) interfaceC50550OYb).A0n);
                        LUO luo = new LUO("SAVE_LINK");
                        luo.A05 = true;
                        luo.A00 = zContains;
                        nLh2.A03(luo);
                    }
                    Iterator it = abstractCollection.iterator();
                    while (it.hasNext()) {
                        BaseBundle baseBundle = (BaseBundle) it.next();
                        String string = baseBundle.getString("action");
                        if (!hashSetA0y.contains(string)) {
                            String string2 = baseBundle.getString("KEY_LABEL");
                            LVK lvkBKL2 = ((LLK) interfaceC50550OYb).BKL();
                            if (lvkBKL2 == null || !lvkBKL2.A0a || AbstractC47558MkO.A01.contains(string)) {
                                int i2 = baseBundle.getInt("KEY_ICON_RES");
                                if ((string == null && string2.equals("MENU_OPEN_WITH") && interfaceC50550OYb.BYL() && (nLhA00 = AbstractC47024Mar.A00(context, interfaceC50561OYr2)) != null) || (nLhA00 = AbstractC47023Maq.A00(context, interfaceC50561OYr2, interfaceC50550OYb, string, string2, i2)) != null) {
                                    nLh.A03(nLhA00);
                                }
                            }
                        }
                    }
                    LUX luxA00 = LUX.A00(context, interfaceC50561OYr2, interfaceC50550OYb);
                    if (luxA00 != null) {
                        nLh.A03(luxA00);
                    }
                    ArrayList arrayList = nLh.A04;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        Iterator it2 = nLh.A04.iterator();
                        while (it2.hasNext()) {
                            NLh nLh3 = (NLh) it2.next();
                            nLh3.A00 = 0;
                            boolean zA00 = AbstractC47077Mbv.A00(context);
                            int i3 = C01942._name_removed__res_0x7f1f0449;
                            if (zA00) {
                                i3 = C01942._name_removed__res_0x7f1f044a;
                            }
                            nLh3.A01 = i3;
                        }
                        NLh nLh4 = new NLh("fb_browser_footer");
                        nLh4.A01 = C01942._name_removed__res_0x7f1f0473;
                        nLh.A03(nLh4);
                    }
                    ArrayList arrayList2 = nLh.A04;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        ArrayList arrayList3 = nLh.A04;
                        C49099NgV c49099NgV = new C49099NgV(fbUserSession, defaultBrowserLiteChrome);
                        C45005LJk c45005LJk = new C45005LJk(context);
                        c45005LJk.A02 = arrayList3;
                        c45005LJk.A00 = context;
                        c45005LJk.A01 = c49099NgV;
                        c45005LJk.A03 = true;
                        defaultBrowserLiteChrome.A04 = c45005LJk;
                        boolean zA002 = AbstractC47077Mbv.A00(context);
                        int i4 = C01892.browser_menu_bg_le;
                        if (zA002) {
                            i4 = C01892.browser_menu_bg_dark_mode;
                        }
                        defaultBrowserLiteChrome.A04.A00(i4);
                        defaultBrowserLiteChrome.A04.setAnchorView(defaultBrowserLiteChrome.A09);
                        defaultBrowserLiteChrome.A04.setVerticalOffset((int) (-context.getResources().getDimension(2132344832)));
                        defaultBrowserLiteChrome.A04.setHorizontalOffset(-((((int) context.getResources().getDimension(C01882._name_removed__res_0x7f19000e)) + defaultBrowserLiteChrome.A04.getWidth()) - defaultBrowserLiteChrome.A09.getWidth()));
                        defaultBrowserLiteChrome.A04.show();
                        defaultBrowserLiteChrome.A04.getListView().setOverScrollMode(2);
                        defaultBrowserLiteChrome.A04.getListView().setVerticalScrollBarEnabled(false);
                        defaultBrowserLiteChrome.A04.getListView().setDivider(null);
                    }
                }
                i = 1487759768;
                break;
            case 2:
                iA05 = C0DX.A05(-1463153764);
                ((OTE) this.A01).Buf((NLh) this.A02);
                i = -1926536887;
                break;
            case 3:
                iA05 = C0DX.A05(-1577620821);
                ((OTE) this.A01).Buf((NLh) this.A02);
                i = -389398361;
                break;
            case 4:
                iA05 = C0DX.A05(-764588637);
                ((OTE) this.A01).Buf((NLh) this.A02);
                i = -1224432171;
                break;
            case 5:
                iA05 = C0DX.A05(1024645019);
                AbstractC10200Or.A0B((Context) this.A02, AbstractC93734aB.A0D(C0C4.A04(AbstractC22351AkC.A00(7))));
                long jCurrentTimeMillis = System.currentTimeMillis();
                C45155LTv c45155LTv = (C45155LTv) this.A00;
                OZQ ozq2 = c45155LTv.A02;
                if (ozq2 != null) {
                    String str = c45155LTv.A03;
                    MJR mjr = MJR.A1o;
                    Integer num2 = C0RG.A00;
                    Parcelable.Creator creator = IABEvent.CREATOR;
                    C18O.A1N(str, 1, num2);
                    ozq2.Ber(new IABUnifiedEvent(null, mjr, num2, str, null, null, C17700kr.A00, jCurrentTimeMillis, jCurrentTimeMillis));
                }
                i = -1085485756;
                break;
            case 6:
                iA05 = C0DX.A05(2037987814);
                LV3 lv3 = (LV3) this.A02;
                CallerContext callerContext = LV3.A0C;
                Map map = lv3.A09;
                map.put("type", "iab_app_switch");
                NOT not = lv3.A04;
                NOT.A01(new LUK(not, map), not);
                C48662NFe c48662NFe = (C48662NFe) C273418w.A0D(lv3.A05);
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                c48662NFe.A01(lv3.A01, MKV.IAB, FOL.A01, MKQ.IAB_APP_SWITCH_FOOTER, lv3.A02, fbUserSession2, (Long) this.A01, AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession2).A02), lv3.A08, lv3.A06, lv3.A0A);
                i = 44720121;
                break;
            case 7:
                iA05 = C0DX.A05(-1727945805);
                BrowserLiteErrorScreen browserLiteErrorScreen = (BrowserLiteErrorScreen) this.A00;
                browserLiteErrorScreen.A00();
                ((C47667MmD) this.A02).A00.proceed();
                browserLiteErrorScreen.A02 = "proceed";
                ((OZ4) this.A01).setProgress(0);
                i = -797878672;
                break;
            case 8:
                iA05 = C0DX.A05(-623769720);
                NM5 nm5 = (NM5) this.A00;
                nm5.A04(null);
                A01(nm5.A0B.primaryAction, nm5, this);
                i = 2074232089;
                break;
            case 9:
                iA05 = C0DX.A05(318365308);
                NM5 nm52 = (NM5) this.A00;
                nm52.A05(null);
                A01(nm52.A0B.secondaryAction, nm52, this);
                i = -1129936582;
                break;
            case 10:
                iA05 = C0DX.A05(-483000285);
                NM5 nm53 = (NM5) this.A00;
                nm53.A04(null);
                A01(nm53.A0B.primaryAction, nm53, this);
                i = -1804318932;
                break;
            case 11:
                iA05 = C0DX.A05(-1752364161);
                NM5 nm54 = (NM5) this.A00;
                nm54.A05(null);
                A01(nm54.A0B.secondaryAction, nm54, this);
                i = -149518600;
                break;
            case 12:
                iA05 = C0DX.A05(-1064229983);
                C24080Ba1 c24080Ba1 = (C24080Ba1) this.A02;
                C2H4 c2h4 = (C2H4) this.A01;
                FbUserSession fbUserSession3 = c24080Ba1.A00;
                C45611zV c45611zV = (C45611zV) this.A00;
                Uri.Builder builderA03 = AbstractC44811L6q.A03(C33651cP.A0K);
                builderA03.appendQueryParameter("intentional_pathing", "true");
                builderA03.appendQueryParameter("pivot", "instant_games");
                builderA03.appendQueryParameter("entry_point", "messenger_chat_thread");
                Integer num3 = C0RG.A0I;
                Context context2 = c2h4.A00.A0C;
                C24750yX.A0C(context2);
                c45611zV.A0C(context2, ECG.A06(builderA03), null, fbUserSession3, num3);
                i = -93841185;
                break;
            case 13:
                iA05 = C0DX.A05(-517905656);
                NM5 nm55 = (NM5) this.A00;
                nm55.A05(null);
                A01(nm55.A0B.secondaryAction, nm55, this);
                i = -500048522;
                break;
            case 14:
                iA05 = C0DX.A05(1196225383);
                ParentalControlsRow parentalControlsRow = (ParentalControlsRow) this.A02;
                long j = ParentalControlsRow.A02;
                ((C34367GKd) C273418w.A0D(parentalControlsRow.A01)).A01((Context) this.A00, parentalControlsRow.A00, (User) this.A01, C0RG.A00);
                i = 1531314134;
                break;
            case 15:
                iA05 = C0DX.A05(-1916826859);
                K4W k4w = (K4W) this.A02;
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                Context context3 = ((C41681s6) this.A00).A0C;
                C24750yX.A0C(context3);
                CallerContext callerContext2 = K4W.A0B;
                C52W c52w = (C52W) C273418w.A0D(k4w.A03);
                N3P n3p = new N3P();
                n3p.A00(context3);
                n3p.A0W = true;
                n3p.A01(FN1.A0K);
                n3p.A03 = new C42343K3w(fbUserSession4, k4w);
                c52w.A0C(new NE8(n3p));
                i = -685340867;
                break;
            case 16:
                iA05 = C0DX.A05(-466105159);
                ThreadSettingsPaymentsActionButton threadSettingsPaymentsActionButton = (ThreadSettingsPaymentsActionButton) this.A00;
                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                InterfaceC30126E9m interfaceC30126E9m = (InterfaceC30126E9m) this.A02;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString(AbstractC93724aA.A00(337), "USD");
                interfaceC30126E9m.CZY(105, bundleA0G);
                C0M4 c0m4 = threadSettingsPaymentsActionButton.A00;
                ((C6UO) c0m4.get()).A02(fbUserSession5, LBH.A0Q, LBI.THREAD_DETAILS, LBJ.A01);
                C6UO c6uo = (C6UO) c0m4.get();
                MZp mZpA04 = C45074LNr.A04("custom");
                mZpA04.A01(MLA.A0f);
                mZpA04.A05(AbstractC165597oP.A00(748));
                c6uo.A06(mZpA04);
                i = -531200055;
                break;
            case 17:
                iA05 = C0DX.A05(2095554934);
                String str2 = ((Lya) this.A02).A03;
                ((ClipboardManager) this.A01).setPrimaryClip(ClipData.newPlainText(str2, str2));
                AbstractC165607oQ.A1D(((View) this.A00).getContext(), 2132020961, 0);
                i = -916475848;
                break;
            case 18:
                iA05 = C0DX.A05(1445806972);
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(view.getContext());
                c37893HzjA0T.A03(2132031597);
                c37893HzjA0T.A02(2132019802);
                DialogInterfaceOnClickListenerC48749NQv.A03(c37893HzjA0T, this, 62, 2132019801);
                c37893HzjA0T.A04(DialogInterfaceOnClickListenerC48749NQv.A01(this, 61), 2132021593);
                c37893HzjA0T.A01();
                i = 237727665;
                break;
            case 19:
                iA05 = C0DX.A05(101414151);
                C48738NPt c48738NPt = (C48738NPt) this.A02;
                C48738NPt.A02((FbUserSession) this.A01, (C46977MYw) this.A00, c48738NPt);
                if (c48738NPt.A07 != null) {
                    C48738NPt.A08(c48738NPt);
                    C48287Mye c48287Mye = c48738NPt.A07;
                    C24750yX.A0F(c48287Mye);
                    LT8 lt8 = c48287Mye.A00;
                    String str3 = lt8.A0S;
                    if (str3 != null && (interfaceC50565OYz = lt8.A0L) != null) {
                        NQ6 nq6 = lt8.A0F;
                        interfaceC50565OYz.CsM(str3, nq6 != null ? nq6.A0E() : null);
                    }
                    lt8.A0S = null;
                }
                i = -1773434952;
                break;
            default:
                iA05 = C0DX.A05(-249631807);
                LJK ljk = (LJK) this.A00;
                C47849MpK c47849MpK = ljk.A03;
                if (c47849MpK != null) {
                    StickerPack stickerPack = (StickerPack) this.A01;
                    boolean z = ljk.A06;
                    M2P m2p = (M2P) this.A02;
                    StickerStoreFragment stickerStoreFragment = c47849MpK.A00;
                    FbUserSession fbUserSession6 = stickerStoreFragment.A04;
                    AnonymousClass066.A00(fbUserSession6);
                    if (z) {
                        ljk.remove(stickerPack);
                        (AbstractC44813L6s.A1N(stickerPack, stickerStoreFragment) ? stickerStoreFragment.A0G : stickerStoreFragment.A0H).remove(stickerPack.A0B);
                        Bundle bundleA0G2 = C18N.A0G();
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.putAll(stickerStoreFragment.A0G);
                        linkedHashMapA10.putAll(stickerStoreFragment.A0H);
                        bundleA0G2.putParcelableArrayList("stickerPacks", AbstractC29301Ir.A02(linkedHashMapA10.values()));
                        bundleA0G2.putParcelableArrayList(AbstractC93724aA.A00(1097), AbstractC29301Ir.A03(stickerPack));
                        BlueServiceOperationFactory blueServiceOperationFactory = stickerStoreFragment.A06;
                        AnonymousClass066.A00(blueServiceOperationFactory);
                        CallerContext callerContext3 = StickerStoreFragment.A0V;
                        FbUserSession fbUserSession7 = stickerStoreFragment.A04;
                        AnonymousClass066.A00(fbUserSession7);
                        C1E6.A0D(new LGU(18, ljk, stickerPack, stickerStoreFragment), C1ER.A00(C1EO.A00(bundleA0G2, fbUserSession7, callerContext3, blueServiceOperationFactory, AbstractC93724aA.A00(49), 474912704), true));
                    } else {
                        LinkedHashMap linkedHashMap = stickerStoreFragment.A0G;
                        String str4 = stickerPack.A0B;
                        if (!linkedHashMap.containsKey(str4) && !stickerStoreFragment.A0H.containsKey(str4)) {
                            C34144G8w c34144G8w = stickerStoreFragment.A0R;
                            C2R7 c2r7A0A = AbstractC44813L6s.A0A("sticker_store");
                            c2r7A0A.A0E("action", "sticker_pack_obtained");
                            AbstractC44813L6s.A0w(c2r7A0A, c34144G8w, stickerStoreFragment, "sticker_pack", stickerPack.A0B);
                            stickerStoreFragment.A0S.A01(fbUserSession6, stickerPack);
                            m2p.A01();
                        }
                    }
                }
                i = 1112664501;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
