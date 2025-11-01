package com.facebook.messaging.internalprefs.presence;

import android.R;
import android.os.Bundle;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messenger.plugins.entityenrichmentplugin.EntityEnrichmentPluginPostmailbox;
import com.facebook.orca.R$layout.C01932;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC882749i;
import p000X.AbstractC93754aD;
import p000X.AbstractC93944aY;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C114015Wm;
import p000X.C120685mW;
import p000X.C141436jZ;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C21742AZd;
import p000X.C22378Ake;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28261DSh;
import p000X.C28510Dc0;
import p000X.C28512Dc2;
import p000X.C28513Dc3;
import p000X.C28514Dc4;
import p000X.C2JK;
import p000X.C30226EDx;
import p000X.C30228EDz;
import p000X.C34692Gdk;
import p000X.C35292GpZ;
import p000X.C36021h2;
import p000X.C36051h5;
import p000X.C36061h6;
import p000X.C41161r5;
import p000X.C46M;
import p000X.C93934aX;
import p000X.DSI;
import p000X.DST;
import p000X.E8T;
import p000X.EB7;
import p000X.EnumC34141dR;
import p000X.HOJ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC82763se;

/* loaded from: classes6.dex */
public final class MessengerInternalPresenceDebugActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public C36061h6 A01;
    public Integer A02;
    public String A03;
    public List A04;
    public List A05;
    public final E8T A0C;
    public final C0K4 A0I;
    public final Function A0E = new C28510Dc0(this, 8);
    public final Predicate A0F = C28512Dc2.A00;
    public final Predicate A0G = C28513Dc3.A00;
    public final Predicate A0H = C28514Dc4.A00;
    public final InterfaceC82763se A0B = new C35292GpZ(this, 2);
    public final AbstractC882749i A0J = new C30228EDz(this, 2);
    public final HOJ A0D = new C30226EDx(this, 2);
    public final C273418w A09 = C273518x.A00(65608);
    public final C273418w A08 = C273518x.A00(16469);
    public final C273418w A06 = C273518x.A00(16397);
    public final C273418w A0A = AbstractC165607oQ.A0K();
    public final C273418w A07 = AbstractC165607oQ.A0M();

    public MessengerInternalPresenceDebugActivity() {
        C17700kr c17700kr = C17700kr.A00;
        this.A05 = c17700kr;
        this.A0C = new DST(this, 7);
        this.A02 = C0RG.A00;
        this.A0I = AnonymousClass016.A01(new C21742AZd(this, 25));
        this.A04 = c17700kr;
    }

    public static final void A1A(final MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity) {
        final List list = messengerInternalPresenceDebugActivity.A04;
        C273418w.A0E(messengerInternalPresenceDebugActivity.A06).execute(new Runnable() { // from class: X.3Y2
            public static final String __redex_internal_original_name = "MessengerInternalPresenceDebugActivity$filterAndRenderUsersToListItems$1";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                C36171hI c36171hI;
                Predicate eex;
                ImmutableList immutableListM411of;
                AnonymousClass649 anonymousClass649 = (AnonymousClass649) AbstractC272018e.A05(49319);
                MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity2 = this.A00;
                FbUserSession fbUserSessionA2g = messengerInternalPresenceDebugActivity2.A2g();
                List list2 = list;
                EnumC36231hP enumC36231hP = EnumC36231hP.A0B;
                C74063aV c74063aV = new Comparator() { // from class: X.3aV
                    @Override // java.util.Comparator
                    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                        return Float.compare(((User) ((BTQ) obj).A02).A0A, ((User) ((BTQ) obj2).A02).A0A);
                    }
                };
                try {
                    AnonymousClass649.A02(anonymousClass649, "ranking started");
                    ((C1CI) anonymousClass649.A01.get()).A09("MessagingItemRanker must not be called on the UI thread");
                    if (list2 == null || list2.isEmpty()) {
                        c36171hI = C36171hI.A03;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(list2.size());
                        for (Object obj : list2) {
                            BTQ btq = (BTQ) obj;
                            C24750yX.A0G(btq, 0);
                            String str = ((User) btq.A02).A17;
                            C24750yX.A0C(str);
                            if (!linkedHashMap.containsKey(str)) {
                                linkedHashMap.put(str, obj);
                            }
                        }
                        AnonymousClass649.A01(anonymousClass649, enumC36231hP, "ranking score fetch started", null);
                        ConcurrentHashMap concurrentHashMap = ((C36241hQ) C1C7.A04(fbUserSessionA2g, 67889)).A01;
                        C36601i2 c36601i2 = (C36601i2) concurrentHashMap.get(enumC36231hP);
                        if (c36601i2 == null || c36601i2.A01.isEmpty()) {
                            C61652qu c61652quA00 = ((C36621i4) anonymousClass649.A03.get()).A00(enumC36231hP);
                            c36601i2 = new C36601i2(enumC36231hP, (ImmutableList) c61652quA00.A00, c61652quA00.A01);
                            concurrentHashMap.put(c36601i2.A00, c36601i2);
                            AnonymousClass649.A01(anonymousClass649, enumC36231hP, "ranking score fetch ended", EntityEnrichmentPluginPostmailbox.DB_FILE_EXTENSION);
                        } else {
                            AnonymousClass649.A01(anonymousClass649, enumC36231hP, "ranking score fetch ended", "cache");
                        }
                        ImmutableMap immutableMapA00 = AbstractC82203rg.A00(c36601i2);
                        AnonymousClass649.A02(anonymousClass649, "ranking scorer started");
                        ImmutableList.Builder builder = ImmutableList.builder();
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        ImmutableList.Builder builder4 = ImmutableList.builder();
                        ImmutableList immutableList = c36601i2.A01;
                        int size = immutableList.size();
                        for (int i = 0; i < size; i++) {
                            C38261l9 c38261l9 = (C38261l9) immutableList.get(i);
                            if (linkedHashMap.containsKey(c38261l9.A04)) {
                                String str2 = c38261l9.A04;
                                Object objRemove = linkedHashMap.remove(str2);
                                C82453s5 c82453s5 = new C82453s5();
                                c82453s5.A03 = c38261l9.A00;
                                c82453s5.A00 = ((C4LD) c38261l9).A00;
                                C38261l9 c38261l92 = (C38261l9) immutableMapA00.get(str2);
                                if (c38261l92 == null) {
                                    immutableListM411of = ImmutableList.m410of();
                                } else {
                                    C82463s6 c82463s6 = new C82463s6();
                                    String lowerCase = c38261l92.A03.loggingName.toLowerCase(Locale.US);
                                    c82463s6.A02 = lowerCase;
                                    if (lowerCase == null) {
                                        C2N6.A07(lowerCase, "scoreTypeName");
                                        throw C0RU.createAndThrow();
                                    }
                                    c82463s6.A00 = ((C4LD) c38261l92).A00;
                                    c82463s6.A01 = ((C4LD) c38261l92).A01;
                                    immutableListM411of = ImmutableList.m411of((Object) new ScoreLoggingItem(c82463s6));
                                }
                                c82453s5.A01 = immutableListM411of;
                                if (immutableListM411of == null) {
                                    C2N6.A07(immutableListM411of, "rawScoreItems");
                                    throw C0RU.createAndThrow();
                                }
                                RankingLoggingItem rankingLoggingItem = new RankingLoggingItem(c82453s5);
                                anonymousClass649.A02.get();
                                if (C30367EJz.A00(fbUserSessionA2g) && ((C4LD) c38261l9).A00 == 0.0f) {
                                    builder3.add(objRemove);
                                    builder4.add((Object) rankingLoggingItem);
                                } else {
                                    builder.add(objRemove);
                                    builder2.add((Object) rankingLoggingItem);
                                }
                            }
                        }
                        if (!linkedHashMap.isEmpty()) {
                            C82453s5 c82453s52 = new C82453s5();
                            c82453s52.A03 = c36601i2.A02;
                            c82453s52.A00 = 0.0f;
                            builder2.addAll(Collections.nCopies(linkedHashMap.values().size(), new RankingLoggingItem(c82453s52)));
                            ArrayList arrayListA0v = AnonymousClass001.A0v(linkedHashMap.values());
                            Collections.sort(arrayListA0v, c74063aV);
                            Iterator it = arrayListA0v.iterator();
                            while (it.hasNext()) {
                                builder.add(it.next());
                            }
                        }
                        builder2.addAll(builder4.build());
                        builder.addAll(builder3.build());
                        C36171hI c36171hI2 = C36171hI.A03;
                        c36171hI = new C36171hI(builder.build(), builder2.build(), c36601i2.A02);
                        AnonymousClass649.A02(anonymousClass649, "ranking scorer ended");
                    }
                    AnonymousClass649.A02(anonymousClass649, "ranking ended");
                    anonymousClass649.A00 = null;
                    AbstractC88604Ay abstractC88604AyA01 = AbstractC88604Ay.A01(c36171hI.A00);
                    int iIntValue = messengerInternalPresenceDebugActivity2.A02.intValue();
                    if (iIntValue == 2) {
                        eex = Predicates.ObjectPredicate.ALWAYS_TRUE;
                    } else if (iIntValue == 0) {
                        eex = new EEX(messengerInternalPresenceDebugActivity2, 8);
                    } else {
                        if (iIntValue != 1) {
                            throw C18N.A16();
                        }
                        eex = messengerInternalPresenceDebugActivity2.A0H;
                    }
                    AbstractC88604Ay abstractC88604AyA03 = abstractC88604AyA01.A04(eex).A03(messengerInternalPresenceDebugActivity2.A0E);
                    C24750yX.A0C(abstractC88604AyA03);
                    ArrayList arrayList = new ArrayList();
                    AbstractC12100Xa.A13(abstractC88604AyA03, arrayList);
                    C273418w.A0E(messengerInternalPresenceDebugActivity2.A0A).execute(new RunnableC28731Dfs(messengerInternalPresenceDebugActivity2, C18N.A0d(arrayList)));
                } catch (Throwable th) {
                    AnonymousClass649.A02(anonymousClass649, "ranking ended");
                    anonymousClass649.A00 = null;
                    throw th;
                }
            }
        });
    }

    public static final void A1B(MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity) {
        ConcurrentMap concurrentMap = ((DefaultPresenceManager) ((C46M) C273418w.A0D(messengerInternalPresenceDebugActivity.A09))).A0x;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = concurrentMap.keySet().iterator();
        while (it.hasNext()) {
            builder.add((Object) ((UserKey) it.next()).f3830id);
        }
        ImmutableList immutableListBuild = builder.build();
        C36021h2 c36021h2 = (C36021h2) C272118f.A01(99344);
        FbUserSession fbUserSessionA2g = messengerInternalPresenceDebugActivity.A2g();
        C24750yX.A0F(immutableListBuild);
        C36051h5 c36051h5A03 = c36021h2.A03(fbUserSessionA2g, immutableListBuild, immutableListBuild.size());
        c36051h5A03.A01 = new C34692Gdk(messengerInternalPresenceDebugActivity, 5);
        c36051h5A03.A0A();
    }

    public static final void A1C(MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity, List list) {
        C0146x1db085af c0146x1db085af = new C0146x1db085af(CoroutineExceptionHandler.Key);
        C273418w c273418wA02 = AbstractC29061Hl.A02(messengerInternalPresenceDebugActivity.A2g(), 65623);
        AbstractC42681u7.A02(null, c0146x1db085af, new C22378Ake(c273418wA02, list, messengerInternalPresenceDebugActivity, (InterfaceC09350Kg) null, 17), AbstractC93754aD.A10(), 2);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        C0M4 c0m4 = this.A09.A00;
        ((C46M) c0m4.get()).CpP(this.A0J);
        ((C46M) c0m4.get()).Col(this);
        ((EB7) AbstractC29061Hl.A06(A2g(), 65623)).DGu(this.A0D);
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
        this.A00 = null;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String strA00;
        super.A31(bundle);
        C120685mW c120685mW = new C120685mW();
        for (Integer num : AbstractC22354AkF.A1b()) {
            switch (num.intValue()) {
                case 1:
                    strA00 = "Notes";
                    break;
                case 2:
                    strA00 = "All";
                    break;
                default:
                    strA00 = C18M.A00(StringTreeSet.OFFSET_BASE_ENCODING);
                    break;
            }
            c120685mW.A03(strA00);
        }
        this.A05 = c120685mW.A00();
        this.A00 = C41161r5.A03((ViewGroup) A2e(R.id.content), BH4(), null, true);
        setContentView(C01932._name_removed__res_0x7f1e0428);
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ("clear user states");
        c141436jZ.A00(AbstractC22354AkF.A0h(this, 66203));
        c141436jZ.A00 = AbstractC165617oR.A0D(this.A07).A03(EnumC34141dR.A3f, C2JK.SIZE_32);
        C114015Wm c114015WmA00 = DSI.A00(c141436jZ, this, 70);
        LithoView lithoView = (LithoView) A2e(com.facebook.orca.R.id._name_removed__res_0x7f0b1709);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
        c93934aXA0X.A2T(AbstractC22354AkF.A0h(this, 66203));
        c93934aXA0X.A2X(getTitle().toString());
        C28261DSh.A03(c93934aXA0X, this, 159);
        c93934aXA0X.A2W(c114015WmA00);
        lithoView.A11(c93934aXA0X.A2N());
        A1B(this);
        C0M4 c0m4 = this.A09.A00;
        ((C46M) c0m4.get()).A7L(this.A0J);
        ((C46M) c0m4.get()).A64(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 != null) {
            c41161r5.A07();
        } else {
            super.onBackPressed();
        }
    }
}
