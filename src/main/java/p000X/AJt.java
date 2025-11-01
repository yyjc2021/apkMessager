package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.polls.events.ActivatePollCreation;
import com.facebook.xapp.messaging.composer.quickreply.event.ClearQuickReplyOverrideEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.OverrideQuickReplyEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyMenuSelectedEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplySendEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.publicchats.prompt.composer.events.ActivatePromptCreationEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJt implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final C146906tL A05 = new C146906tL();
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public AJt(FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, int i, boolean z, boolean z2, boolean z3) {
        this.A0A = AbstractC165627oS.A1b(z3);
        this.A08 = AbstractC165627oS.A1b(z);
        this.A06 = str;
        Preconditions.checkNotNull(str2);
        this.A07 = str2;
        Preconditions.checkNotNull(threadKey);
        this.A04 = threadKey;
        Integer numValueOf = Integer.valueOf(i);
        Preconditions.checkNotNull(numValueOf);
        this.A02 = numValueOf.intValue();
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
        this.A09 = AbstractC165627oS.A1b(z2);
        this.A00 = null;
    }

    public static void A00(AJt aJt) {
        if (aJt.A01) {
            return;
        }
        aJt.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, OverrideQuickReplyEvent.class, QuickReplyMenuSelectedEvent.class, ClearQuickReplyOverrideEvent.class, QuickReplySendEvent.class, QuickReplyImpressionLoggingEvent.class, QuickReplyLoggingEvent.class, QuickReplyTapLoggingEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "QuickReplyPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r6
      0x007c: PHI (r6v8 java.lang.String) = (r6v7 java.lang.String), (r6v10 java.lang.String), (r6v10 java.lang.String), (r6v10 java.lang.String) binds: [B:60:0x00b8, B:30:0x0071, B:32:0x0077, B:34:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0116  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        InterfaceC872644c activatePollCreation;
        ComposerEvent composerEventA00;
        String strA15;
        EnumC198309Yl enumC198309Yl;
        int i;
        String str;
        int i2;
        int i3;
        String strA00;
        AnonymousClass716 anonymousClass716;
        HeterogeneousMap heterogeneousMapA00;
        C73X c73x;
        String str2;
        boolean z;
        C9YZ c9yz;
        C5W0 c5w0;
        Capabilities capabilities2;
        C73X c73x2;
        ImmutableList immutableList;
        C5W0 c5w02;
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C186398pv) {
                C186398pv c186398pv = (C186398pv) obj;
                if (c186398pv.f419$t == 1) {
                    if (!this.A01) {
                        this.A01 = true;
                    }
                    AnonymousClass716 anonymousClass7162 = (AnonymousClass716) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass716.class);
                    boolean z2 = this.A08;
                    boolean z3 = this.A09;
                    ThreadKey threadKey = this.A04;
                    C60X c60x = (C60X) this.A05.A00;
                    C18O.A1P(anonymousClass7162, 1, threadKey);
                    if (c60x == null || (immutableList = c60x.A04) == null || (c5w02 = (C5W0) AbstractC12100Xa.A0V(immutableList)) == null) {
                        str2 = null;
                        if (c60x == null) {
                            z = true;
                            if (!anonymousClass7162.A03) {
                                return;
                            }
                            List list = (List) c186398pv.A00;
                            C9HX c9hx = (C9HX) AbstractC12100Xa.A0V(list);
                            if (c9hx != null && (c9yz = c9hx.A04) != null) {
                                int iOrdinal = c9yz.ordinal();
                                if (iOrdinal == 1) {
                                    if (z2) {
                                        return;
                                    }
                                } else if (iOrdinal == 2) {
                                    AbstractC12100Xa.A0V(list);
                                    if (z3 || z2) {
                                        return;
                                    }
                                } else if (iOrdinal == 4) {
                                    z2 = z;
                                    if (z2) {
                                    }
                                }
                            }
                            anonymousClass716 = new AnonymousClass716(c186398pv, str2, c186398pv.A01, false);
                        }
                    } else {
                        str2 = c5w02.A0A;
                    }
                    HeterogeneousMap heterogeneousMapA002 = c60x.A00();
                    boolean z4 = (heterogeneousMapA002 == null || (c73x2 = (C73X) heterogeneousMapA002.A00(C73X.A01)) == null) ? false : c73x2.A00;
                    ImmutableList immutableList2 = c60x.A04;
                    boolean zA00 = (immutableList2 == null || (c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList2)) == null || (capabilities2 = c5w0.A04) == null) ? false : capabilities2.A00(64);
                    if (z4 && !immutableList2.isEmpty()) {
                        z = false;
                        if (zA00) {
                        }
                        if (!anonymousClass7162.A03) {
                        }
                    }
                } else if (obj instanceof C60X) {
                    if (!this.A01) {
                        this.A01 = true;
                    }
                    ThreadKey threadKey2 = this.A04;
                    AnonymousClass716 anonymousClass7163 = (AnonymousClass716) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass716.class);
                    C146906tL c146906tL = this.A05;
                    C24750yX.A0G(obj, 0);
                    AbstractC93764aE.A0k(1, threadKey2, anonymousClass7163, c146906tL);
                    c146906tL.A00 = obj;
                    if (threadKey2.A1J()) {
                        anonymousClass716 = new AnonymousClass716(anonymousClass7163.A00, null, null, false);
                    } else {
                        if (!threadKey2.A1B() && !ThreadKey.A0q(threadKey2)) {
                            return;
                        }
                        C60X c60x2 = (C60X) c146906tL.A00;
                        if (c60x2 != null && (heterogeneousMapA00 = c60x2.A00()) != null && (c73x = (C73X) heterogeneousMapA00.A00(C73X.A01)) != null && c73x.A00) {
                            return;
                        } else {
                            anonymousClass716 = new AnonymousClass716(null, null, null, false);
                        }
                    }
                } else if (composerEvent instanceof OverrideQuickReplyEvent) {
                    A00(this);
                    OverrideQuickReplyEvent overrideQuickReplyEvent = (OverrideQuickReplyEvent) composerEvent;
                    AnonymousClass716 anonymousClass7164 = (AnonymousClass716) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass716.class);
                    int iA04 = AbstractC93754aD.A04(overrideQuickReplyEvent, anonymousClass7164, 1);
                    List list2 = overrideQuickReplyEvent.A01;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                    int i4 = 0;
                    for (Object obj2 : list2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        arrayListA1R.add(new C9HX(null, null, C9YZ.A0F, null, (String) obj2, null, null, null, null, null, i4, i4));
                        i4 = i5;
                    }
                    anonymousClass716 = new AnonymousClass716(new C186398pv(arrayListA1R, iA04), anonymousClass7164.A01, anonymousClass7164.A02, true);
                } else {
                    if (!(composerEvent instanceof ClearQuickReplyOverrideEvent)) {
                        if (!(composerEvent instanceof QuickReplySendEvent)) {
                            if (composerEvent instanceof QuickReplyLoggingEvent) {
                                A00(this);
                                QuickReplyLoggingEvent quickReplyLoggingEvent = (QuickReplyLoggingEvent) composerEvent;
                                FbUserSession fbUserSession = this.A03;
                                ThreadKey threadKey3 = this.A04;
                                C18Q.A0W(quickReplyLoggingEvent, fbUserSession, threadKey3);
                                EBF ebf = quickReplyLoggingEvent.A00;
                                String str3 = quickReplyLoggingEvent.A01;
                                C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00((C139736gO) ebf));
                                if (!C0JZ.A00(c56332fOA04) || (strA00 = AbstractC139746gP.A00(threadKey3)) == null) {
                                    return;
                                }
                                HashMap mapA03 = C05A.A03(AbstractC93754aD.A1b("action", str3));
                                if (threadKey3.A15()) {
                                    ((C5QX) C1C7.A05(fbUserSession, 100890)).A06(new Ns8(c56332fOA04, threadKey3, mapA03, strA00, 6), threadKey3.A01);
                                    return;
                                }
                                AbstractC165637oT.A17(c56332fOA04, threadKey3, "quick_replies_interactions");
                                c56332fOA04.A0C(TraceFieldType.TransportType, strA00);
                                c56332fOA04.A0E(null);
                                AbstractC165637oT.A16(c56332fOA04, threadKey3, null);
                                c56332fOA04.A0F(mapA03);
                                c56332fOA04.Beo();
                                return;
                            }
                            if (composerEvent instanceof QuickReplyImpressionLoggingEvent) {
                                A00(this);
                                QuickReplyImpressionLoggingEvent quickReplyImpressionLoggingEvent = (QuickReplyImpressionLoggingEvent) composerEvent;
                                ThreadKey threadKey4 = this.A04;
                                C18P.A1I(quickReplyImpressionLoggingEvent, threadKey4);
                                if (threadKey4.A16()) {
                                    C206449qk c206449qk = (C206449qk) AbstractC272018e.A05(69314);
                                    List list3 = quickReplyImpressionLoggingEvent.A00;
                                    boolean z5 = quickReplyImpressionLoggingEvent.A02;
                                    boolean z6 = quickReplyImpressionLoggingEvent.A01;
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c206449qk.A00), "ls_bot_composer_quick_reply_displayed");
                                    if (c62112rgA0A.isSampled()) {
                                        C193439Au c193439Au = new C193439Au();
                                        c193439Au.A07("id", AbstractC93734aB.A15(threadKey4));
                                        c62112rgA0A.A7h(c193439Au, "page");
                                        AbstractC09640Lv c193429At = new C193429At();
                                        ArrayList arrayListA1R2 = AnonymousClass177.A1R(list3);
                                        Iterator it = list3.iterator();
                                        while (it.hasNext()) {
                                            arrayListA1R2.add(String.valueOf(((C9HX) it.next()).A01));
                                        }
                                        c193429At.A08("item_ids", arrayListA1R2);
                                        c193429At.A06("num_items", C18N.A0l(list3.size()));
                                        if (z6) {
                                            i3 = 70;
                                        } else {
                                            i3 = 58;
                                            if (z5) {
                                                i3 = 59;
                                            }
                                        }
                                        AbstractC165607oQ.A1I(c193429At, "type", i3);
                                        C9HX c9hx2 = (C9HX) AbstractC12100Xa.A0V(list3);
                                        c193429At.A07("prev_bot_response_id", c9hx2 != null ? c9hx2.A0A : null);
                                        c62112rgA0A.A7h(c193429At, "displayed_quick_reply");
                                        C193449Av c193449Av = new C193449Av();
                                        c193449Av.A01(EnumC77263iL.A01, "type");
                                        c193449Av.A06("id", Long.valueOf(threadKey4.A0x()));
                                        c62112rgA0A.A7h(c193449Av, "thread");
                                        c62112rgA0A.Beo();
                                    }
                                }
                                i = 283775198;
                                str = "icebreaker_impression";
                            } else if (composerEvent instanceof QuickReplyTapLoggingEvent) {
                                A00(this);
                                QuickReplyTapLoggingEvent quickReplyTapLoggingEvent = (QuickReplyTapLoggingEvent) composerEvent;
                                ThreadKey threadKey5 = this.A04;
                                C18P.A1I(quickReplyTapLoggingEvent, threadKey5);
                                if (!threadKey5.A16()) {
                                    return;
                                }
                                C206449qk c206449qk2 = (C206449qk) AbstractC272018e.A05(69314);
                                C9HX c9hx3 = quickReplyTapLoggingEvent.A00;
                                boolean z7 = quickReplyTapLoggingEvent.A03;
                                boolean z8 = quickReplyTapLoggingEvent.A01;
                                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c206449qk2.A00), "ls_bot_composer_quick_reply_tapped");
                                if (c62112rgA0A2.isSampled()) {
                                    C193459Ax c193459Ax = new C193459Ax();
                                    c193459Ax.A07("id", AbstractC93734aB.A15(threadKey5));
                                    c62112rgA0A2.A7h(c193459Ax, "page");
                                    C193469Ay c193469Ay = new C193469Ay();
                                    c193469Ay.A07("id", String.valueOf(c9hx3.A00));
                                    AbstractC165607oQ.A1I(c193469Ay, "type", 38);
                                    c193469Ay.A07(AbstractC93724aA.A00(445), String.valueOf(c9hx3.A01));
                                    c193469Ay.A07("prev_bot_response_id", c9hx3.A0A);
                                    c62112rgA0A2.A7h(c193469Ay, "quick_reply");
                                    C9Aw c9Aw = new C9Aw();
                                    if (z8) {
                                        i2 = 70;
                                    } else {
                                        i2 = 58;
                                        if (z7) {
                                            i2 = 59;
                                        }
                                    }
                                    AbstractC165607oQ.A1I(c9Aw, "type", i2);
                                    c62112rgA0A2.A7h(c9Aw, "display");
                                    C193479Az c193479Az = new C193479Az();
                                    c193479Az.A01(EnumC77263iL.A01, "type");
                                    c193479Az.A06("id", Long.valueOf(threadKey5.A0x()));
                                    c62112rgA0A2.A7h(c193479Az, "thread");
                                    c62112rgA0A2.Beo();
                                }
                                i = 283775198;
                                str = "icebreaker_clicked";
                            } else {
                                if (!(composerEvent instanceof QuickReplyMenuSelectedEvent)) {
                                    return;
                                }
                                A00(this);
                                QuickReplyMenuSelectedEvent quickReplyMenuSelectedEvent = (QuickReplyMenuSelectedEvent) composerEvent;
                                FbUserSession fbUserSession2 = this.A03;
                                ThreadKey threadKey6 = this.A04;
                                C24750yX.A0G(c137236bs, 0);
                                C18Q.A0W(quickReplyMenuSelectedEvent, fbUserSession2, threadKey6);
                                String str4 = quickReplyMenuSelectedEvent.A01;
                                if (str4 == null && quickReplyMenuSelectedEvent.A02 == null) {
                                    AbstractC199639c9 abstractC199639c9 = (AbstractC199639c9) C1C7.A05(fbUserSession2, 69318);
                                    Context context = c137236bs.A00;
                                    int iOrdinal2 = quickReplyMenuSelectedEvent.A00.ordinal();
                                    if (iOrdinal2 == 8) {
                                        String strA152 = AbstractC93734aB.A15(threadKey6);
                                        C273418w c273418wA02 = AbstractC29061Hl.A02(abstractC199639c9.A00, 67360);
                                        Long lA0g = AbstractC18180ln.A0g(strA152);
                                        if (lA0g != null) {
                                            AbstractC202289ih.A00(C273418w.A03(((C8AU) C273418w.A0D(c273418wA02)).A02), "not_applicable", "click", "pn_cart_action_pill", lA0g.longValue());
                                        }
                                        AbstractC272018e.A05(69329);
                                        C209729yT.A00(context, strA152);
                                        return;
                                    }
                                    if (iOrdinal2 != 9) {
                                        if (iOrdinal2 == 10) {
                                            strA15 = AbstractC93734aB.A15(threadKey6);
                                            AbstractC272018e.A05(69330);
                                            enumC198309Yl = EnumC198309Yl.BOOK_NOW;
                                        } else if (iOrdinal2 != 11) {
                                            if (iOrdinal2 == 12) {
                                                AbstractC10200Or.A09(context, ((G6x) C273418w.A0D(C273318u.A00(69331))).A00(context, threadKey6, ParcelableSecondaryData.A01, null, null, 0, false));
                                                return;
                                            }
                                            return;
                                        } else {
                                            strA15 = AbstractC93734aB.A15(threadKey6);
                                            AbstractC272018e.A05(69330);
                                            enumC198309Yl = EnumC198309Yl.GET_QUOTE;
                                        }
                                        C209779yY.A00(context, strA15, C24750yX.A03(enumC198309Yl), "messenger_persistent_navigation");
                                        return;
                                    }
                                    String strA153 = AbstractC93734aB.A15(threadKey6);
                                    C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                                    C273418w c273418wA022 = AbstractC29061Hl.A02(abstractC199639c9.A00, 67360);
                                    Long lA0g2 = AbstractC18180ln.A0g(strA153);
                                    if (lA0g2 != null) {
                                        AbstractC202289ih.A00(C273418w.A03(((C8AU) C273418w.A0D(c273418wA022)).A02), "not_applicable", "click", AbstractC22351AkC.A00(178), lA0g2.longValue());
                                    }
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                    HashMap mapA0w3 = AnonymousClass001.A0w();
                                    BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                                    mapA0w.put("page_id", strA153);
                                    bitSetA1D.set(0);
                                    mapA0w.put("referrer", AbstractC22351AkC.A00(178));
                                    AbstractC204349mt.A00(context, c49946O5fA0M, bitSetA1D, mapA0w3, mapA0w2, mapA0w);
                                    return;
                                }
                                AbstractC199629c8 abstractC199629c8 = (AbstractC199629c8) C1C7.A02(null, fbUserSession2, 69319);
                                String str5 = quickReplyMenuSelectedEvent.A02;
                                if (C24750yX.areEqual(str5, "prompt")) {
                                    C22369AkV.A00.A0E("prompt", AbstractC165607oQ.A12(threadKey6));
                                    activatePollCreation = ActivatePromptCreationEvent.A03;
                                } else if (C24750yX.areEqual(str5, "poll")) {
                                    C22369AkV.A00.A0E("poll", AbstractC165607oQ.A12(threadKey6));
                                    activatePollCreation = new ActivatePollCreation(null, null);
                                } else {
                                    if (!C24750yX.areEqual(str5, "theme")) {
                                        if (C24750yX.areEqual(str5, "insights")) {
                                            C22369AkV c22369AkV = C22369AkV.A00;
                                            long j = threadKey6.A04;
                                            c22369AkV.A0E("insights", Long.valueOf(j));
                                            AbstractC10200Or.A08(c137236bs.A00, new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(AbstractC10760Rg.A0W("fb://channels_insight/?thread_id=", j))));
                                            return;
                                        }
                                        if (C24750yX.areEqual(str5, "best_practices")) {
                                            C22369AkV.A00.A0E("best_practices", AbstractC165607oQ.A12(threadKey6));
                                            HTL htl = (HTL) AbstractC272018e.A05(477);
                                            C24750yX.A0C(new Intent().setAction("android.intent.action.VIEW").putExtra("thread_key_for_settings", threadKey6).putExtra(AbstractC76793hO.A00(522), threadKey6));
                                            htl.A14(c137236bs.A00, abstractC199629c8.A00, new C35535Gty(c137236bs, 2)).DAf(threadKey6, 1028, true);
                                            return;
                                        }
                                        if (str4 != null) {
                                            C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                                            AbstractC272018e.A05(69385);
                                            FbUserSession fbUserSession3 = abstractC199629c8.A00;
                                            Context context2 = c137236bs.A00;
                                            if (!GQO.A00(context2, fbUserSession3)) {
                                                C22369AkV.A00.A0F("fb_app_uninstalled", AbstractC165607oQ.A12(threadKey6));
                                                c45611zV.A0J(context2, fbUserSession3);
                                                return;
                                            } else {
                                                Intent intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(str4));
                                                C22369AkV.A00.A0F(str4, AbstractC165607oQ.A12(threadKey6));
                                                AbstractC10200Or.A08(context2, intent);
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    C22369AkV.A00.A0E("theme", AbstractC165607oQ.A12(threadKey6));
                                    Integer num = C0RG.A0N;
                                    C24750yX.A0G(num, 0);
                                    OpenThemeCustomizationEvent openThemeCustomizationEvent = new OpenThemeCustomizationEvent();
                                    openThemeCustomizationEvent.A00 = num;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    activatePollCreation = openThemeCustomizationEvent;
                                }
                                composerEventA00 = (ComposerEvent) activatePollCreation;
                            }
                            DAQ.A01(str, i);
                            return;
                        }
                        A00(this);
                        QuickReplySendEvent quickReplySendEvent = (QuickReplySendEvent) composerEvent;
                        ThreadKey threadKey7 = this.A04;
                        FbUserSession fbUserSession4 = this.A03;
                        boolean z9 = this.A0A;
                        String str6 = this.A06;
                        int i6 = this.A02;
                        String str7 = this.A07;
                        C24750yX.A0G(c137236bs, 0);
                        C18Q.A0J(1, quickReplySendEvent, interfaceC1518978u, threadKey7, fbUserSession4);
                        interfaceC1518978u.Cvj(new AnonymousClass716(null, null, null, false));
                        String strA0j = AbstractC93744aC.A0j();
                        String str8 = quickReplySendEvent.A03;
                        String str9 = str8;
                        if (z9) {
                            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC10760Rg.A0b(str6, str8, ' '));
                            str9 = spannableStringBuilderA0A;
                            if (str6 != null) {
                                spannableStringBuilderA0A.setSpan(new C5WC(EnumC134246Ry.A03, Integer.valueOf(Integer.parseInt(ConstantsKt.CAMERA_ID_FRONT)), i6), 0, str6.length(), 33);
                                str9 = spannableStringBuilderA0A;
                            }
                        }
                        C113905Vz c113905Vz = new C113905Vz();
                        c113905Vz.A02 = str9;
                        c113905Vz.A0A = strA0j;
                        c113905Vz.A09 = null;
                        c113905Vz.A01(C28484Dba.A00, new C9IS(quickReplySendEvent.A01, quickReplySendEvent.A04, 0));
                        composerEventA00 = AbstractC1519979g.A00(c113905Vz, str7, quickReplySendEvent.A05);
                        AbstractC167517se.A02(c137236bs, composerEventA00);
                        return;
                    }
                    A00(this);
                    AnonymousClass716 anonymousClass7165 = (AnonymousClass716) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass716.class);
                    C24750yX.A0G(anonymousClass7165, 1);
                    if (!anonymousClass7165.A03) {
                        return;
                    } else {
                        anonymousClass716 = new AnonymousClass716(null, null, null, false);
                    }
                }
            }
        }
        interfaceC1518978u.Cvj(anonymousClass716);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
