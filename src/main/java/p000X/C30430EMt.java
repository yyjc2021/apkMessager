package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.notify.type.MessageRequestNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.EMt */
/* loaded from: classes7.dex */
public final class C30430EMt implements C4LW {

    /* renamed from: $t */
    public final int f1693$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C30430EMt(Pair pair, C89764Gp c89764Gp, C4KG c4kg, C32268F8t c32268F8t, Integer num, int i) {
        this.f1693$t = i;
        this.A04 = c89764Gp;
        this.A03 = c32268F8t;
        this.A01 = pair;
        if (7 - i != 0) {
            this.A02 = c4kg;
            this.A00 = num;
        } else {
            this.A00 = num;
            this.A02 = c4kg;
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        AbstractC62992t9 abstractC62992t9;
        String strError;
        switch (this.f1693$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A06("EffectRemoveMutator", AnonymousClass001.A0Z(th, "Failed to save effect, throwable: ", AnonymousClass001.A0k()), new Object[0]);
                AbstractC22352AkD.A1V(this.A02, th);
                break;
            case 1:
                C18960nH.A0F("MontageShareUtil", AnonymousClass001.A0Z(th, "resolve thread key error:", ECI.A13(th)));
                abstractC62992t9 = (AbstractC62992t9) this.A03;
                strError = null;
                abstractC62992t9.set(strError);
                break;
            case 2:
                C18960nH.A0F("ThreadCutoverViewOpenHelper", "failed to resolve one to one thread key");
                break;
            case 3:
                str = "ThreadCutoverViewOpenHelper";
                str2 = "failed to resolve one to one thread key";
                C18960nH.A0E(str, str2);
                break;
            case 4:
                G9R g9r = (G9R) this.A04;
                ((C179708cY) C273418w.A0D(g9r.A00)).A02();
                ((C179708cY) C273418w.A0D(g9r.A00)).A0C("error_connection");
                ((HQ0) this.A01).DAY(EnumC32447FKp.A02);
                break;
            case 6:
                C24750yX.A0G(th, 0);
                C34820Gfu.A01(this.A03);
                ((HPB) this.A01).Bpv();
                break;
            case 7:
                str = "MsysPushNotificationHandler";
                str2 = "Unable to create message object for new message notification";
                C18960nH.A0E(str, str2);
                break;
            case 8:
                str = "MsysPushNotificationHandler";
                str2 = "Unable to create message object for message request notification";
                C18960nH.A0E(str, str2);
                break;
            case 10:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(AbstractC165597oP.A00(387), "OpFetchUserByKey future onFailure", th);
                break;
            case 11:
                C18960nH.A0H(C32194F4t.__redex_internal_original_name, "Failed to find thread key", th);
                abstractC62992t9 = (AbstractC62992t9) this.A04;
                strError = GSH.error(FN3.A0D);
                abstractC62992t9.set(strError);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws ExecutionException, InterruptedException, Resources.NotFoundException {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0K;
        HT4 ht4A0J2;
        Integer numA00;
        HT4 ht42;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0K2;
        String strA0v;
        HT4 ht43;
        HT4 ht4A0J5;
        C1CI c1ciA0N;
        Runnable hcw;
        ThreadKey threadKey;
        HQ0 hq0;
        EnumC32447FKp enumC32447FKp;
        SecretString secretString;
        String str;
        Object obj2;
        switch (this.f1693$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                FYR fyr = (FYR) this.A04;
                BaseItem baseItem = (BaseItem) this.A00;
                String strA0m = null;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C30682EaH.class, -1032287472, -212462530)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J, C30681EaG.class, -1615118409, -201971462)) != null && (ht4A0J2 = C18N.A0J(ht4A0K, C30680EaF.class, -1306084975, -1883631555)) != null) {
                    strA0m = ht4A0J2.A0m();
                }
                if (C24750yX.areEqual(strA0m, baseItem.A09)) {
                    ((C175178Fp) C273418w.A0D(fyr.A02)).A00(true);
                    AbstractC22352AkD.A1V(this.A03, baseItem);
                    return;
                } else {
                    C78343kV.A03.A06("EffectRemoveMutator", "Remove mutation response null or effect id in response does not match effect item to be removed", C18N.A1Z());
                    ((Function1) this.A02).invoke(ECF.A1I("Remove mutation response null or effect id in response does not match effect item to be removed"));
                    return;
                }
            case 1:
                C32974FgS c32974FgS = (C32974FgS) this.A04;
                C273418w.A0G(c32974FgS.A01);
                if (!C112695Px.A02((C7JK) obj)) {
                    ECF.A1Z(this.A03, null);
                    return;
                }
                C5Q4 c5q4 = (C5Q4) AbstractC165617oR.A0o(this.A01);
                ImmutableSet immutableSetA03 = ImmutableSet.A03(this.A02, this.A00);
                C24750yX.A0C(immutableSetA03);
                C273418w.A0J(c32974FgS.A03, EDM.A00(this.A03, 7), c5q4.A08(immutableSetA03, null));
                return;
            case 2:
                ThreadKey threadKey2 = (ThreadKey) obj;
                if (threadKey2 != null) {
                    ThreadSummary threadSummary = (ThreadSummary) this.A02;
                    if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                        C34442GSc c34442GSc = (C34442GSc) AbstractC165617oR.A0o(this.A00);
                        FbUserSession fbUserSession = (FbUserSession) this.A03;
                        C34234GDz c34234GDz = (C34234GDz) this.A04;
                        Context context = c34234GDz.A00;
                        if (c34442GSc.A08(context, fbUserSession, threadKey2, threadKey)) {
                            C1285563v c1285563v = (C1285563v) C272118f.A01(98382);
                            C1285363s c1285363s = (C1285363s) C273318u.A05(context, 98383);
                            C63y c63yA01 = c1285563v.A01(threadKey);
                            ThreadSummary threadSummaryA06 = ((C5Q4) AbstractC93754aD.A0m(((C112695Px) C273418w.A0D(c34234GDz.A05)).A03, fbUserSession, 68027)).A06(threadKey2);
                            if (c63yA01 == null || threadSummaryA06 == null) {
                                C18960nH.A0F("ThreadCutoverViewOpenHelper", "failed to update bubble shortcut");
                                return;
                            } else {
                                c1285363s.A01(context, fbUserSession, c63yA01, threadSummaryA06);
                                return;
                            }
                        }
                    }
                    C34234GDz c34234GDz2 = (C34234GDz) this.A04;
                    Uri uriA09 = c34234GDz2.A08.A09(threadKey2);
                    C24750yX.A0C(uriA09);
                    c1ciA0N = C273418w.A07(c34234GDz2.A06);
                    hcw = new HEV(uriA09, (Bundle) this.A01, (FbUserSession) this.A03, c34234GDz2);
                    break;
                } else {
                    return;
                }
            case 3:
                ThreadKey threadKey3 = (ThreadKey) obj;
                if (threadKey3 != null) {
                    ((C03G) this.A03).element = ((C34234GDz) this.A04).A08.A09(threadKey3);
                }
                ((C34234GDz) this.A04).A01(C34234GDz.A00((Uri) ((C03G) this.A03).element, (ThreadViewParams) this.A02), (Bundle) this.A00);
                return;
            case 4:
                FQT fqt = (FQT) obj;
                G9R g9r = (G9R) this.A04;
                C179708cY c179708cY = (C179708cY) C273418w.A0D(g9r.A00);
                if (C179708cY.A00(c179708cY).isMarkerOn(947008942)) {
                    C179708cY.A00(c179708cY).markerPoint(947008942, "retrieving_channel_metadata_ended");
                }
                if (!(fqt instanceof C32158F0b)) {
                    if (fqt instanceof C32157F0a) {
                        ((C179708cY) C273418w.A0D(g9r.A00)).A02();
                        ((C179708cY) C273418w.A0D(g9r.A00)).A0C("error_server");
                        hq0 = (HQ0) this.A00;
                        enumC32447FKp = EnumC32447FKp.A03;
                    } else if (!(fqt instanceof F0Z)) {
                        if (fqt != null) {
                            throw C18N.A16();
                        }
                        return;
                    } else {
                        ((C179708cY) C273418w.A0D(g9r.A00)).A02();
                        ((C179708cY) C273418w.A0D(g9r.A00)).A0C("error_connection");
                        hq0 = (HQ0) this.A00;
                        enumC32447FKp = EnumC32447FKp.A02;
                    }
                    hq0.DAY(enumC32447FKp);
                    return;
                }
                GroupInviteLinkData groupInviteLinkData = ((C32158F0b) fqt).A00;
                HQ0 hq02 = (HQ0) this.A00;
                ThreadKey threadKey4 = groupInviteLinkData.A05;
                C179708cY c179708cY2 = (C179708cY) C273418w.A0D(g9r.A00);
                FLX flx = groupInviteLinkData.A04;
                C179708cY.A00(c179708cY2).markerAnnotate(947009982, C18M.A00(75), flx == FLX.A06 ? "social" : flx == FLX.A05 ? "broadcast" : "default");
                C179708cY.A00(c179708cY2).markerAnnotate(947009982, AbstractC165597oP.A00(711), groupInviteLinkData.A0N);
                C179708cY c179708cY3 = (C179708cY) C273418w.A0D(g9r.A00);
                if (C179708cY.A00(c179708cY3).isMarkerOn(947008942) && (threadKey4 == null || !threadKey4.A18())) {
                    C179708cY.A00(c179708cY3).markerDrop(947008942);
                }
                boolean z = groupInviteLinkData.A0L;
                C179708cY c179708cY4 = (C179708cY) C273418w.A0D(g9r.A00);
                if (z) {
                    c179708cY4.A03();
                    C179708cY c179708cY5 = (C179708cY) C273418w.A0D(g9r.A00);
                    if (C179708cY.A00(c179708cY5).isMarkerOn(947008942)) {
                        C179708cY.A00(c179708cY5).markerAnnotate(947008942, "user_action", "user_joined_previously");
                        C179708cY.A00(c179708cY5).markerEnd(947008942, (short) 2);
                    }
                } else {
                    c179708cY4.A08(threadKey4, "load_thread_view_started");
                }
                if (ThreadKey.A0b(threadKey4) || (z && threadKey4 != null)) {
                    hq02.Bkz(groupInviteLinkData);
                    return;
                } else {
                    hq02.Cfn(groupInviteLinkData);
                    return;
                }
            case 5:
                C03R c03r = (C03R) obj;
                if (c03r != null) {
                    C28061Ce c28061CeA06 = GI1.A0N.A06((String) c03r.first);
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A02;
                    if (fbSharedPreferences.Ac7(c28061CeA06, false) || ((List) c03r.second).isEmpty()) {
                        return;
                    }
                    C32951Fft c32951Fft = (C32951Fft) this.A00;
                    c32951Fft.A0D.setVisibility(0);
                    LithoView lithoView = c32951Fft.A0D;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                    List list = (List) c03r.second;
                    MigColorScheme migColorScheme = c32951Fft.A0G;
                    Object obj3 = this.A01;
                    EMM emm = new EMM(2, obj3, fbUserSession2, this);
                    C59828TyK c59828TyK = new C59828TyK(8, this.A04, obj3, fbUserSession2, this);
                    EMZ emz = new EMZ(0, this, fbSharedPreferences, c28061CeA06);
                    C18O.A1L(list, 2, migColorScheme);
                    C24635Biy c24635Biy = new C24635Biy();
                    c24635Biy.A00 = fbUserSession2;
                    c24635Biy.A02 = list;
                    c24635Biy.A01 = migColorScheme;
                    c24635Biy.A05 = emm;
                    c24635Biy.A04 = c59828TyK;
                    c24635Biy.A03 = emz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24635Biy);
                    return;
                }
                return;
            case 6:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                EnumC32498FMq enumC32498FMq = null;
                if (abstractC1519679d2 != null && (ht43 = (HT4) abstractC1519679d2.A03) != null && (ht4A0J5 = C18N.A0J(ht43, Eh6.class, -76375773, 1718851307)) != null) {
                    enumC32498FMq = (EnumC32498FMq) ht4A0J5.A0h(EnumC32498FMq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 932952525);
                }
                C34640Gcq c34640Gcq = (C34640Gcq) this.A04;
                if (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J3 = C18N.A0J(ht42, Eh6.class, -76375773, 1718851307)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, C31102Eh5.class, -374028873, -908713904)) == null || (ht4A0K2 = AbstractC165647oU.A0K(ht4A0J4, C30664EZz.class, -489420056, -1825626676)) == null || (strA0v = ht4A0K2.A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoriesAudienceMode", -2015581442)) == null) {
                    numA00 = C0RG.A00;
                } else {
                    try {
                        numA00 = AbstractC28071Cf.A00(strA0v);
                    } catch (IllegalArgumentException unused) {
                        numA00 = C0RG.A00;
                    }
                }
                Integer num = (Integer) this.A02;
                if (numA00 == num || enumC32498FMq == EnumC32498FMq.FULL_ACCESS) {
                    AnonymousClass497 anonymousClass497 = c34640Gcq.A01;
                    User userAwz = anonymousClass497.Awz();
                    if (userAwz == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C1CP c1cpA0j = ECH.A0j(userAwz);
                    c1cpA0j.A0r = num;
                    anonymousClass497.Ctk(ECF.A11(c1cpA0j));
                } else {
                    AnonymousClass497 anonymousClass4972 = c34640Gcq.A01;
                    User userAwz2 = anonymousClass4972.Awz();
                    if (userAwz2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C1CP c1cpA0j2 = ECH.A0j(userAwz2);
                    c1cpA0j2.A0r = numA00;
                    anonymousClass4972.Ctk(ECF.A11(c1cpA0j2));
                }
                C34820Gfu.A01(this.A03);
                ((HPB) this.A01).Bpw(enumC32498FMq);
                return;
            case 7:
                Message message = (Message) obj;
                C24750yX.A0G(message, 0);
                C89764Gp c89764Gp = (C89764Gp) this.A04;
                C90104Ii c90104IiA00 = C89764Gp.A00(c89764Gp);
                C32268F8t c32268F8t = (C32268F8t) this.A03;
                Pair pair = (Pair) this.A01;
                Object obj4 = pair.first;
                C24750yX.A0B(obj4);
                c90104IiA00.A02(c32268F8t, AnonymousClass001.A01(obj4));
                Object obj5 = pair.first;
                C24750yX.A0B(obj5);
                NewMessageNotification newMessageNotificationA02 = ((C90254Jb) C273418w.A0D(c89764Gp.A0G)).A02(message, ThreadCustomization.A03, ServerMessageAlertFlags.A04, new PushProperty(GFF.A00(c32268F8t, AnonymousClass001.A01(obj5)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false));
                newMessageNotificationA02.A0E = C18O.A1W(this.A00, C0RG.A0Y);
                newMessageNotificationA02.A02 = Long.valueOf(((C4KG) this.A02).A01);
                C48L c48l = c89764Gp.A0O;
                FbUserSession fbUserSession3 = c89764Gp.A00;
                c48l.A01(fbUserSession3, newMessageNotificationA02);
                c48l.A03(newMessageNotificationA02);
                c48l.A00(fbUserSession3, newMessageNotificationA02);
                return;
            case 8:
                Message message2 = (Message) obj;
                C24750yX.A0G(message2, 0);
                C89764Gp c89764Gp2 = (C89764Gp) this.A04;
                C90104Ii c90104IiA002 = C89764Gp.A00(c89764Gp2);
                C32268F8t c32268F8t2 = (C32268F8t) this.A03;
                Pair pair2 = (Pair) this.A01;
                Object obj6 = pair2.first;
                C24750yX.A0B(obj6);
                c90104IiA002.A02(c32268F8t2, AnonymousClass001.A01(obj6));
                Object obj7 = pair2.first;
                C24750yX.A0B(obj7);
                EnumC110885Ia enumC110885IaA00 = GFF.A00(c32268F8t2, AnonymousClass001.A01(obj7));
                String str2 = ((C4KG) this.A02).A0A;
                C33848Fwr c33848Fwr = (C33848Fwr) C273418w.A0D(c89764Gp2.A09);
                FbUserSession fbUserSession4 = c89764Gp2.A00;
                String strA0f = null;
                PushProperty pushProperty = new PushProperty(enumC110885IaA00, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false);
                boolean zA1W = C18O.A1W(this.A00, C0RG.A0Y);
                C18O.A1L(fbUserSession4, 0, str2);
                Context context2 = c33848Fwr.A00;
                String strA0t = C18N.A0t(context2, 2132018603);
                ThreadKey threadKey5 = message2.A0V;
                ParticipantInfo participantInfo = message2.A0L;
                if (participantInfo != null && (secretString = participantInfo.A0A) != null && (str = secretString.A00) != null) {
                    strA0f = C18O.A0f(context2, str, 2132025924);
                }
                if (threadKey5 == null || strA0f == null) {
                    return;
                }
                String str3 = message2.A1f;
                String str4 = message2.A1q;
                String str5 = message2.A1p;
                MessageRequestNotification messageRequestNotification = new MessageRequestNotification(EnumC83273tb.A1q, pushProperty);
                messageRequestNotification.A06 = strA0t;
                messageRequestNotification.A02 = strA0f;
                messageRequestNotification.A00 = threadKey5;
                messageRequestNotification.A01 = str3;
                messageRequestNotification.A04 = str2;
                messageRequestNotification.A05 = str4;
                messageRequestNotification.A03 = str5;
                messageRequestNotification.A07 = zA1W;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c89764Gp2.A0O.A02(messageRequestNotification);
                return;
            case 9:
                if (obj != null) {
                    ((C34234GDz) AbstractC165627oS.A12((Context) this.A01, 100213)).A04(null, (FbUserSession) this.A02, (ThreadViewParams) this.A03, (User) this.A04);
                    return;
                } else {
                    c1ciA0N = AbstractC165627oS.A0N();
                    hcw = new HCW((C34041dG) this.A00, (ThreadViewParams) this.A03);
                    break;
                }
            case 10:
                if (obj != null) {
                    ((ImmutableList.Builder) this.A03).add(obj);
                }
                C0CN c0cn = (C0CN) this.A02;
                int i = c0cn.element + 1;
                c0cn.element = i;
                if (i == ((AnonymousClass644) this.A01).A00.A00.size()) {
                    FXz fXz = (FXz) this.A04;
                    FZt fZt = (FZt) this.A00;
                    ImmutableList immutableListA01 = C1C4.A01((ImmutableList.Builder) this.A03);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    C4GG c4ggA0e = C18N.A0e(immutableListA01);
                    while (c4ggA0e.hasNext()) {
                        User userA0Z = C18N.A0Z(c4ggA0e);
                        mapA0w.put(userA0Z.A0n, userA0Z);
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator itA0z = C18N.A0z(fXz.A02);
                    while (itA0z.hasNext()) {
                        Object objA0o = C18N.A0o(itA0z);
                        if (mapA0w.containsKey(objA0o) && (obj2 = mapA0w.get(objA0o)) != null) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
                    ImmutableList immutableList = fZt.A03;
                    int i2 = fZt.A00;
                    int i3 = fZt.A01;
                    C33902Fxr c33902Fxr = fZt.A02;
                    if (i3 < immutableListA0d.size()) {
                        immutableListA0d = immutableListA0d.subList(0, i3);
                    }
                    int size = immutableListA0d.size();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(size);
                    for (int i4 = 0; i4 < size; i4++) {
                        arrayListA0u.add(((User) immutableListA0d.get(i4)).A17);
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int size2 = immutableList.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        if (!arrayListA0u.contains(((User) immutableList.get(i5)).A17)) {
                            ECF.A1V(builder, immutableList, i5);
                        }
                        if (i5 == i2) {
                            builder.addAll(immutableListA0d);
                        }
                    }
                    ImmutableList immutableListA012 = C1C4.A01(builder);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA012);
                    while (c4ggA0e2.hasNext()) {
                        User userA0Z2 = C18N.A0Z(c4ggA0e2);
                        C51b c51b = C51b.A07;
                        ClientDataSourceIdentifier clientDataSourceIdentifier = "MSYSContact".equals(userA0Z2.A1F) ? ClientDataSourceIdentifier.A0j : ClientDataSourceIdentifier.A0n;
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        C30242EEp c30242EEp = c33902Fxr.A00;
                        String str6 = c30242EEp.A0Q;
                        Number numberA0m = C18N.A0m(userA0Z2.A17, c30242EEp.A0R);
                        builder2.add((Object) C30246EEu.A03(new RankingLoggingItem(immutableListM410of, str6, numberA0m != null ? numberA0m.floatValue() : 0.0f), clientDataSourceIdentifier, c51b, userA0Z2));
                    }
                    C30242EEp c30242EEp2 = c33902Fxr.A00;
                    ImmutableList immutableListA013 = C1C4.A01(builder2);
                    C34222GDf c34222GDf = c30242EEp2.A0O;
                    G4C g4c = new G4C(EL0.A0l, immutableListA013, c34222GDf != null ? Integer.valueOf(c34222GDf.A01) : null, null, c34222GDf != null ? AbstractC165627oS.A1V(c34222GDf.A05 ? 1 : 0) : false);
                    if (g4c.A01.isEmpty()) {
                        return;
                    }
                    ((C32961Fg5) c30242EEp2.A05.get()).A01(c30242EEp2.A0O, g4c, "SuggestedSectionDataSource");
                    c30242EEp2.A0M.BzG(ECI.A0V(g4c), c30242EEp2, null, c30242EEp2.A0O);
                    return;
                }
                return;
            case 11:
                ThreadKey threadKey6 = (ThreadKey) obj;
                if (threadKey6 == null) {
                    C18960nH.A0E(C32194F4t.__redex_internal_original_name, "ThreadKeyUtil.resolveThreadKeyFromThreadId returned successfully with null");
                    GSH.A02(FN3.A0D, (AbstractC62992t9) this.A04);
                    return;
                } else {
                    threadKey6.A0z();
                    C32194F4t.A00((Context) this.A01, (FbUserSession) this.A02, threadKey6, (C32194F4t) this.A00, (SettableFuture) this.A04, (JSONObject) this.A03);
                    return;
                }
            default:
                return;
        }
        c1ciA0N.A06(hcw);
    }

    public C30430EMt(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1693$t = i;
        this.A01 = obj;
        this.A04 = obj5;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A00 = obj3;
    }
}
