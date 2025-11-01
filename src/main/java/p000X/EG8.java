package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.attribution.InlineReplyFragment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.stickers.service.models.FetchStickersByPackIdsResult;
import com.facebook.user.model.UserKey;
import com.facebook.workchat.tagbots.loader.TagBotsLoader;
import com.facebook.xapp.messaging.composer.emoji.event.UpdateRecentEmojis;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EG8 implements C4LW {

    /* renamed from: $t */
    public final int f1647$t;
    public final Object A00;

    @NeverInline
    public EG8(C136096Zp c136096Zp) {
        this.f1647$t = 6;
        this.A00 = c136096Zp;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f1647$t) {
            case 0:
                C24750yX.A0G(th, 0);
                str = "FBAvatarStatusAppJob";
                str2 = "Failed to fetch avatar assets config";
                break;
            case 1:
                C24750yX.A0G(th, 0);
                str = "InlineReplyFragment";
                str2 = "Unable to prefetch ContentAppAttribution";
                break;
            case 2:
                C24750yX.A0G(th, 0);
                str = C124065sl.A00;
                str2 = "Failure while fetching stories badge setting";
                break;
            case 3:
            case 4:
            case 6:
            default:
                return;
            case 5:
                C24750yX.A0G(th, 0);
                C18960nH.A06(C138176dZ.class, "Thumbnail generation failure", th);
                return;
            case 7:
                C24750yX.A0G(th, 0);
                ((InterfaceC36353HPe) this.A00).onFailure(th);
                return;
            case 8:
                C24750yX.A0G(th, 0);
                str = "TagBotsLoader";
                str2 = "failed to load bots";
                break;
            case 9:
                C24750yX.A0G(th, 0);
                C18960nH.A0I("EmojiPluginSpec", "Couldn't get recent emojis", th);
                return;
            case 10:
                C24750yX.A0G(th, 0);
                C18960nH.A0R(AbstractC93724aA.A00(853), th, "Fetching selected sticker pack failed");
                return;
            case 11:
                C137236bs c137236bs = (C137236bs) ((Reference) this.A00).get();
                if (c137236bs != null) {
                    AbstractC167517se.A02(c137236bs, C7VQ.A00(C0RG.A0j, null, "sticker_search_id"));
                    return;
                }
                return;
            case 12:
                C2D2.A04((C2D2) this.A00);
                return;
        }
        C18960nH.A0H(str, str2, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.HPe] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C137236bs c137236bs;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        ?? A1S;
        HT4 ht42;
        C22571Anq c22571Anq;
        HT4 ht43;
        HT4 ht4A0F;
        TreeJNI treeJNIA0L;
        HT4 ht44;
        HT4 ht4A0J3;
        String strA0t;
        ParticipantInfo participantInfo;
        ImmutableMap immutableMap;
        Object obj2;
        FetchStickersByPackIdsResult fetchStickersByPackIdsResult;
        ImmutableMap immutableMap2;
        ComposerEvent composerEventA00;
        switch (this.f1647$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                String strA0t2 = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C30687EaM.class, -1755069057, 817020317)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C30686EaL.class, -664008627, 2111781341)) == null) ? null : ht4A0J2.A0t(17149931);
                C6XW c6xw = (C6XW) AbstractC93754aD.A0l(132832);
                c6xw.A01(AnonymousClass001.A1S(strA0t2));
                c6xw.A02();
                return;
            case 1:
                ((InlineReplyFragment) this.A00).A05 = (ContentAppAttribution) obj;
                return;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht43 = (HT4) abstractC1519679d2.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht43, C124575tl.class, -71408111)) == null || (treeJNIA0L = ht4A0F.A0L(-374028873, C124585tm.class, -1554615731)) == null) {
                    return;
                }
                AbstractC165617oR.A1Z((Function1) this.A00, !treeJNIA0L.getBooleanValue(-756033178));
                return;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht44 = (HT4) abstractC1519679d3.A03) == null || (ht4A0J3 = C18N.A0J(ht44, C1080855o.class, -2085467097, -1553182861)) == null || (strA0t = ht4A0J3.A0t(601564825)) == null || AbstractC18130li.A0Q(strA0t)) {
                    return;
                }
                ((C101684om) this.A00).A00 = strA0t;
                return;
            case 4:
                Message message = (Message) obj;
                if (message != null) {
                    C5QQ c5qq = (C5QQ) this.A00;
                    GIA gia = (GIA) c5qq.A0Y.get();
                    String str = message.A1q;
                    C273418w.A0C(gia.A01).markerPoint(481238019, C18P.A06(str), "retry");
                    GSn gSn = (GSn) c5qq.A0Z.get();
                    HashMap map = gSn.A04;
                    if (map.containsKey(str) || (participantInfo = message.A0L) == null || (immutableMap = message.A1B) == null) {
                        return;
                    }
                    String strA1A = AbstractC165607oQ.A1A(immutableMap, "entry_point");
                    String str2 = (String) immutableMap.get("composition_session_id");
                    UserKey userKey = participantInfo.A0G;
                    if (strA1A == null || str2 == null || userKey == null || str == null) {
                        return;
                    }
                    GSn.A04(message, null, gSn, userKey, str2, 0);
                    MontagePostReliabilityLogging montagePostReliabilityLoggingA00 = GSn.A00(gSn);
                    new HashSet();
                    C2N6.A06(montagePostReliabilityLoggingA00);
                    gSn.A03 = new MontagePostReliabilityLogging(montagePostReliabilityLoggingA00.A00, montagePostReliabilityLoggingA00.A01, montagePostReliabilityLoggingA00.A02, montagePostReliabilityLoggingA00.A03, montagePostReliabilityLoggingA00.A04, montagePostReliabilityLoggingA00.A05, strA1A, str, montagePostReliabilityLoggingA00.A08, montagePostReliabilityLoggingA00.A09, montagePostReliabilityLoggingA00.A0A, montagePostReliabilityLoggingA00.A0B, C18N.A0y(montagePostReliabilityLoggingA00.A0C));
                    map.put(str, montagePostReliabilityLoggingA00);
                    return;
                }
                return;
            case 5:
                if (obj != null) {
                    ((Object[]) this.A00)[0] = obj;
                    return;
                }
                return;
            case 6:
                HO6 ho6 = ((C136096Zp) this.A00).A01;
                if (ho6 != null) {
                    ho6.CJ3();
                    return;
                }
                return;
            case 7:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (ht42 = (HT4) abstractC1519679d4.A03) == null) {
                    A1S = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht42, En8.class, 966576963, -1946893740);
                    A1S = AnonymousClass177.A1S(immutableListA0x);
                    Iterator it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        String strA0t3 = ht4A0V.A0t(1753008747);
                        if (strA0t3 == null) {
                            strA0t3 = "";
                        }
                        String strA0r = AbstractC22356AkH.A0r(ht4A0V, 756285279);
                        ht4A0V.getIntValue(1635686852);
                        HT4 ht4A0J4 = C18N.A0J(ht4A0V, En7.class, -1019793001, 1213492691);
                        if (ht4A0J4 != null) {
                            ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0J4, C31467En6.class, -257111303, -918096008);
                            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x2);
                            Iterator it2 = immutableListA0x2.iterator();
                            while (it2.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                                arrayListA1S.add(new BT1(AbstractC22356AkH.A0r(ht4A0V2, -768546338), AbstractC22356AkH.A0r(ht4A0V2, 960023506), 12));
                            }
                            c22571Anq = new C22571Anq((List) arrayListA1S, 21);
                        } else {
                            c22571Anq = null;
                        }
                        A1S.add(new BTO(c22571Anq, strA0t3, strA0r));
                    }
                }
                if (A1S.isEmpty()) {
                    onFailure(ECF.A1I("Empty GraphQL results"));
                    return;
                } else {
                    ((InterfaceC36353HPe) this.A00).CYB(A1S);
                    return;
                }
            case 8:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                List list = (abstractC1519679d5 == null || (obj2 = abstractC1519679d5.A03) == null) ? null : (List) ((C36158HGw) C273418w.A0D(((TagBotsLoader) this.A00).A00)).invoke(obj2);
                ((TagBotsLoader) this.A00).A03 = list;
                if (list == null) {
                    C18960nH.A0F("TagBotsLoader", "loaded bots are empty");
                    return;
                }
                return;
            case 9:
                List list2 = (List) obj;
                c137236bs = (C137236bs) this.A00;
                if (list2 == null) {
                    list2 = C17700kr.A00;
                }
                C24750yX.A0G(list2, 0);
                UpdateRecentEmojis updateRecentEmojis = new UpdateRecentEmojis();
                updateRecentEmojis.A00 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                composerEventA00 = updateRecentEmojis;
                break;
            case 10:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null || (fetchStickersByPackIdsResult = (FetchStickersByPackIdsResult) operationResult.A09()) == null || (immutableMap2 = fetchStickersByPackIdsResult.A01) == null) {
                    return;
                }
                C137236bs c137236bs2 = (C137236bs) this.A00;
                Iterator itA15 = ECH.A15(immutableMap2);
                while (itA15.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    Object value = entryA13.getValue();
                    C24750yX.A0F(strA0j);
                    AbstractC167517se.A02(c137236bs2, C7VQ.A00(C0RG.A01, value, strA0j));
                }
                return;
            case 11:
                c137236bs = (C137236bs) ((Reference) this.A00).get();
                if (c137236bs != null) {
                    composerEventA00 = C7VQ.A00(C0RG.A0j, obj, "sticker_search_id");
                    break;
                } else {
                    return;
                }
            default:
                C2D2.A04((C2D2) this.A00);
                return;
        }
        AbstractC167517se.A02(c137236bs, composerEventA00);
    }

    @NeverInline
    public EG8(Object obj, int i) {
        this.f1647$t = i;
        this.A00 = obj;
    }
}
