package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.psi.util.PsiUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.psi.event.OnOptInRenderedEvent;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;
import com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessagesUpdated;
import com.facebook.xapp.messaging.composer.send.metadata.PSIQueryDataMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.PSIQueryPlan;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.KHu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42702KHu implements InterfaceC30531Og {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;
    public EnumC28021Bz A06;
    public C4H5 A07;
    public InterfaceC90084Ig A08;
    public Set A09;

    public static final void A00(C42702KHu c42702KHu, OnPSIQueryResultShared onPSIQueryResultShared) {
        Context context = c42702KHu.A00;
        FbUserSession fbUserSession = c42702KHu.A01;
        BTO bto = onPSIQueryResultShared.A01;
        C24750yX.A0G(context, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA12 = AnonymousClass001.A12((Map) bto.A00);
        while (true) {
            if (!itA12.hasNext()) {
                String str = bto.A02;
                MetaAIPsiQueryModel metaAIPsiQueryModel = new MetaAIPsiQueryModel();
                metaAIPsiQueryModel.A03 = null;
                metaAIPsiQueryModel.A01 = null;
                metaAIPsiQueryModel.A00 = str;
                metaAIPsiQueryModel.A02 = arrayListA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC41147Jcw.A01(context, null, null, new KOO(c42702KHu, onPSIQueryResultShared, 2), new C39669Isx(fbUserSession, metaAIPsiQueryModel), "META_AI_PSI_MESSAGES_IMPLEMENTATION", true);
                return;
            }
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            entryA13.getKey();
            List<Map> list = (List) entryA13.getValue();
            Map map = (Map) AbstractC12100Xa.A0V(list);
            String str2 = (String) (map != null ? map.get(AbstractC93724aA.A00(159)) : null);
            if (str2 == null) {
                str2 = "";
            }
            Map map2 = (Map) AbstractC12100Xa.A0V(list);
            String str3 = (String) (map2 != null ? map2.get(ECE.A00(174)) : null);
            if (str3 == null) {
                str3 = "";
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Map map3 : list) {
                String strA0c = AnonymousClass001.A0c(AbstractC44809L6o.A00(56), map3);
                if (strA0c == null) {
                    strA0c = "";
                }
                String strA0c2 = AnonymousClass001.A0c(ECE.A00(173), map3);
                if (strA0c2 == null) {
                    strA0c2 = "";
                }
                String strA0c3 = AnonymousClass001.A0c(AbstractC93724aA.A00(88), map3);
                if (strA0c3 == null) {
                    strA0c3 = "";
                }
                Object obj = map3.get(AbstractC93724aA.A00(160));
                C24750yX.A0K(obj, AbstractC44809L6o.A00(0));
                arrayListA0t2.add(new MetaAiPsiMessageModel(strA0c, strA0c2, strA0c3, AbstractC41142Jcr.A01(context, AnonymousClass001.A07(obj))));
            }
            MetaAIPsiConversationModel metaAIPsiConversationModel = new MetaAIPsiConversationModel();
            metaAIPsiConversationModel.A00 = str2;
            metaAIPsiConversationModel.A01 = str3;
            metaAIPsiConversationModel.A02 = arrayListA0t2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(metaAIPsiConversationModel);
        }
    }

    public static final void A01(C42702KHu c42702KHu, OnPSIQueryResultShared onPSIQueryResultShared) {
        CharSequence charSequence = onPSIQueryResultShared.A02;
        BTO bto = onPSIQueryResultShared.A01;
        String str = bto.A02;
        String str2 = onPSIQueryResultShared.A04;
        Map map = (Map) bto.A00;
        Long lValueOf = Long.valueOf(onPSIQueryResultShared.A00);
        String str3 = onPSIQueryResultShared.A03;
        String upperCase = onPSIQueryResultShared.A06 ? bto.A01.toUpperCase(Locale.ROOT) : MaG.A00(C0RG.A01);
        C24750yX.A0C(upperCase);
        A02(c42702KHu, charSequence, lValueOf, str, str2, str3, upperCase, map);
        C141616ju c141616ju = (C141616ju) C273418w.A0D(c42702KHu.A03);
        String str4 = onPSIQueryResultShared.A05;
        C9Xo.A00(C141616ju.A01(c141616ju)).markerPoint(544418043, C141616ju.A00(c141616ju, str4, null, null), AbstractC22351AkC.A00(705));
    }

    public static final void A02(C42702KHu c42702KHu, CharSequence charSequence, Long l, String str, String str2, String str3, String str4, Map map) {
        C113905Vz c113905Vz = new C113905Vz();
        c113905Vz.A02 = charSequence;
        C7e2 c7e2 = C7e2.A00;
        C24750yX.A0J(str2, str);
        PSIQueryDataMetadata pSIQueryDataMetadata = new PSIQueryDataMetadata();
        pSIQueryDataMetadata.A05 = map;
        pSIQueryDataMetadata.A01 = str2;
        pSIQueryDataMetadata.A03 = str;
        pSIQueryDataMetadata.A00 = l;
        pSIQueryDataMetadata.A02 = str3;
        pSIQueryDataMetadata.A04 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c113905Vz.A01(c7e2, pSIQueryDataMetadata);
        C5WY c5wy = C5WY.A00;
        List listA07 = C24750yX.A07(AnonymousClass001.A0K());
        C17700kr c17700kr = C17700kr.A00;
        c113905Vz.A01(c5wy, new AIGeneratedMetadata(listA07, c17700kr, C24750yX.A07(C6HJ.HIDDEN_METADATA.toString()), c17700kr, c17700kr));
        c42702KHu.A07.ARf(AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A00), null));
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        BotResponseMetadata botResponseMetadata;
        Integer num;
        BotResponseMetadata botResponseMetadata2;
        C24750yX.A0I(interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode != -670956085) {
            if (iHashCode != -240075422) {
                if (iHashCode == 1873366592 && str.equals(AbstractC93724aA.A00(1049))) {
                    OnBotMessagesUpdated onBotMessagesUpdated = (OnBotMessagesUpdated) interfaceC872644c;
                    C24750yX.A0G(onBotMessagesUpdated, 0);
                    for (InterfaceC164647mX interfaceC164647mX : onBotMessagesUpdated.A00) {
                        PSIQueryPlan pSIQueryPlan = (interfaceC164647mX == null || (botResponseMetadata2 = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) ? null : botResponseMetadata2.A03;
                        String str2 = ((AbstractC187088rA) interfaceC164647mX).A0A;
                        BWN bwn = (BWN) interfaceC164647mX.B09(C28483DbZ.A00);
                        String str3 = bwn != null ? bwn.A02 : null;
                        String strA05 = C6EI.A05(interfaceC164647mX);
                        if (strA05 == null) {
                            strA05 = "";
                        }
                        if (str2 != null && pSIQueryPlan != null && str3 != null && (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) != null && (num = botResponseMetadata.A05) != null && num.intValue() == 60) {
                            C6CP c6cp = (C6CP) C273418w.A0D(this.A04);
                            if (!c6cp.A01.contains(str2) && !c6cp.A00.containsKey(str2)) {
                                ((C6CP) C273418w.A0D(this.A04)).A01.add(str2);
                                C141616ju c141616ju = (C141616ju) C273418w.A0D(this.A03);
                                AnonymousClass001.A1J(c141616ju.A02, C141616ju.A00(c141616ju, strA05, null, null));
                                C9Xo.A00(C141616ju.A01(c141616ju)).markerPoint(544418043, C141616ju.A00(c141616ju, strA05, null, null), AbstractC22351AkC.A00(695));
                                PsiUtil.A07(this.A01, pSIQueryPlan.A00, pSIQueryPlan.A04, pSIQueryPlan.A05, pSIQueryPlan.A07, pSIQueryPlan.A01, pSIQueryPlan.A02, pSIQueryPlan.A03, pSIQueryPlan.A06, pSIQueryPlan.A09, pSIQueryPlan.A08, pSIQueryPlan.A0A, pSIQueryPlan.A0B, pSIQueryPlan.A0C, new C21746AZh(this, pSIQueryPlan, strA05, str2, str3, 2));
                            }
                        }
                    }
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared")) {
                OnPSIQueryResultShared onPSIQueryResultShared = (OnPSIQueryResultShared) interfaceC872644c;
                C24750yX.A0G(onPSIQueryResultShared, 0);
                if (onPSIQueryResultShared.A07) {
                    A00(this, onPSIQueryResultShared);
                    return;
                }
                if (!onPSIQueryResultShared.A06) {
                    A01(this, onPSIQueryResultShared);
                    return;
                }
                C166767qn c166767qn = (C166767qn) AbstractC29061Hl.A06(this.A01, 68006);
                C0X0 c0x0BjJ = this.A08.BjJ();
                if (c0x0BjJ != null) {
                    c166767qn.A01(this.A00, c0x0BjJ, AbstractC70593Md.A00(this.A06), EnumC25928CKa.A0G, this.A05, EnumC170477xf.A07, C43454Kfj.A00, new C29676DwV(43, this, onPSIQueryResultShared), new C29676DwV(44, this, onPSIQueryResultShared), new C22403Al3(47, this, onPSIQueryResultShared), false);
                    return;
                }
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.aibot.psi.event.OnOptInRenderedEvent")) {
            OnOptInRenderedEvent onOptInRenderedEvent = (OnOptInRenderedEvent) interfaceC872644c;
            C24750yX.A0G(onOptInRenderedEvent, 0);
            Set set = this.A09;
            String str4 = onOptInRenderedEvent.A00;
            if (set.contains(str4)) {
                return;
            }
            C141616ju c141616ju2 = (C141616ju) C273418w.A0D(this.A03);
            C24750yX.A0G(str4, 0);
            C9Xo c9XoA01 = C141616ju.A01(c141616ju2);
            int iA00 = C141616ju.A00(c141616ju2, str4, null, null);
            if (((AbstractC56275RzR) c9XoA01).A00.isMarkerOn(544418043, iA00, false)) {
                C9Xo.A00(c9XoA01).markerPoint(544418043, iA00, AbstractC22351AkC.A00(499));
            }
            set.add(str4);
            return;
        }
        throw AbstractC10760Rg.A04("Internal error, event not handled by this handler: ", str);
    }
}
