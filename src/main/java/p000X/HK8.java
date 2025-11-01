package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.DeliverySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsProposedChanges;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.state.gen.State;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderItem;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.sdk.mca.MailboxSDK$TamThreadCreationOptions;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HK8 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2087$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HK8(Object obj, Object obj2, String str, int i) {
        super(1);
        this.f2087$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0kr] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ?? A0y;
        HT4 ht4A0J;
        HT4 ht4;
        HT4 ht4A0J2;
        Uri uriA04;
        HT4 ht4A0J3;
        TreeJNI treeJNIA0S;
        HT4 ht42;
        HT4 ht4A0J4;
        C31438Emd c31438Emd;
        InterfaceC60216UDy interfaceC60216UDyA01;
        HT4 ht43;
        HT4 ht4A0J5;
        DeliverySetting deliverySetting;
        String strA0v;
        int i;
        int i2;
        String strA00;
        boolean z;
        D8d d8d;
        Activity activity;
        MigColorScheme migColorScheme;
        Function1 function1;
        Object obj2;
        String str;
        C62112rg c62112rgA0A;
        F3B f3b;
        HYT hyt;
        switch (this.f2087$t) {
            case 0:
                throw AnonymousClass001.A0R("getNamedCacheLookupResult");
            case 1:
                CZN czn = (CZN) this.A01;
                C23940BRr c23940BRr = (C23940BRr) this.A00;
                czn.A00(c23940BRr.A00, c23940BRr.A0C, this.A02);
                return C0Es.A00;
            case 2:
                C189608wU c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                E57 e57 = new C072509z() { // from class: X.E57
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return AbstractC22363AkO.A0j(obj3);
                    }
                };
                C22402Al2 c22402Al2 = new C22402Al2(this.A00, this.A01, this.A02, 0);
                C02M.A05(C18M.A00(850), 2142021901);
                try {
                    C28343DVm c28343DVm = new C28343DVm(c22402Al2, 0);
                    C06A c06a = c189608wU.A03;
                    Object obj3 = c06a.get(CallModel.class);
                    Object obj4 = obj3;
                    if (obj3 == null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        c06a.put(CallModel.class, arrayListA0t);
                        obj4 = arrayListA0t;
                    }
                    C07260Aa.A04(e57, 1);
                    ((List) obj4).add(e57);
                    C06A c06a2 = c189608wU.A05;
                    C07260Aa.A04(e57, 1);
                    c06a2.put(e57, c28343DVm);
                    i2 = 1377518369;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th) {
                    th = th;
                    i = -1887990838;
                    C02M.A00(i);
                    throw th;
                }
            case 3:
                EnumC25892CIm enumC25892CIm = (EnumC25892CIm) obj;
                if (enumC25892CIm != null) {
                    z = false;
                    if (enumC25892CIm.ordinal() == 0) {
                        d8d = (D8d) AbstractC272018e.A05(83070);
                        activity = (Activity) this.A00;
                        migColorScheme = ((SetCommunityNicknameDialogFragment) this.A01).A02;
                        if (migColorScheme == null) {
                            AbstractC22352AkD.A15();
                            throw C0RU.createAndThrow();
                        }
                        d8d.A02(activity, migColorScheme, this.A02, z);
                        return C0Es.A00;
                    }
                }
                strA00 = AbstractC22351AkC.A00(405);
                C18960nH.A0E(strA00, "Failure when editing nickname.");
                return C0Es.A00;
            case 4:
                EnumC25892CIm enumC25892CIm2 = (EnumC25892CIm) obj;
                if (enumC25892CIm2 != null) {
                    z = false;
                    if (enumC25892CIm2.ordinal() == 0) {
                        d8d = (D8d) AbstractC272018e.A05(83070);
                        activity = (Activity) this.A00;
                        migColorScheme = ((ResetCommunityNicknameMenuItemImplementation) this.A01).A08;
                        d8d.A02(activity, migColorScheme, this.A02, z);
                        return C0Es.A00;
                    }
                }
                strA00 = "ResetCommunityNicknameMenuItemImplementation";
                C18960nH.A0E(strA00, "Failure when editing nickname.");
                return C0Es.A00;
            case 5:
                EnumC32447FKp enumC32447FKp = (EnumC32447FKp) obj;
                if (enumC32447FKp == null || enumC32447FKp.ordinal() != 3) {
                    Function1 function12 = (Function1) this.A00;
                    C24750yX.A0F(enumC32447FKp);
                    obj2 = enumC32447FKp;
                    function1 = function12;
                } else {
                    Function1 function13 = (Function1) this.A01;
                    obj2 = this.A02;
                    function1 = function13;
                }
                function1.invoke(obj2);
                return C0Es.A00;
            case 6:
                C56332fO c56332fO = (C56332fO) obj;
                C24750yX.A0G(c56332fO, 0);
                C22710AqA.A03(c56332fO, null, (HighlightsFeedContent) this.A00);
                C22710AqA.A01(c56332fO, CO4.A0I, null, null, this.A02);
                return c56332fO;
            case 7:
                C9MH c9mh = (C9MH) this.A01;
                C33783Fve c33783Fve = c9mh.A02;
                String str2 = this.A02;
                boolean z2 = !c9mh.A08;
                C24750yX.A0G(str2, 1);
                SelectMessagesFragment selectMessagesFragment = c33783Fve.A00.A00;
                F0h f0h = selectMessagesFragment.A03;
                if (f0h == null) {
                    str = "presenter";
                } else {
                    FbUserSession fbUserSession = selectMessagesFragment.A00;
                    if (fbUserSession != null) {
                        List list = f0h.A09;
                        if (list.size() != 10) {
                            if (z2) {
                                list.add(str2);
                            }
                            F0h.A01(f0h, false);
                            return C0Es.A00;
                        }
                        if (z2) {
                            if (((EDI) f0h).A00 != null) {
                                SelectMessagesFragment selectMessagesFragment2 = (SelectMessagesFragment) f0h.A04();
                                C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(selectMessagesFragment2, 100133);
                                if (selectMessagesFragment2.A00 != null) {
                                    Context contextRequireContext = selectMessagesFragment2.requireContext();
                                    MigColorScheme migColorScheme2 = c34203GCg.A03;
                                    C24750yX.A0I(contextRequireContext, migColorScheme2);
                                    C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme2);
                                    c23061AwO.A0M(2132032779);
                                    c23061AwO.A05(2132032778);
                                    c23061AwO.A09(new GTN());
                                    c23061AwO.A03();
                                }
                            }
                            FRXParams fRXParams = f0h.A01;
                            if (fRXParams != null) {
                                C135286Vy c135286Vy = (C135286Vy) AbstractC93744aC.A0f(f0h.A00, 83189);
                                ThreadKey threadKey = fRXParams.A04;
                                EnumC113335Tj enumC113335Tj = fRXParams.A00;
                                C24750yX.A0C(enumC113335Tj);
                                String str3 = f0h.A07;
                                EnumC113315Th enumC113315Th = fRXParams.A09;
                                C24750yX.A0C(enumC113315Th);
                                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_select_messages_max_limit_reached");
                                if (c62112rgA0A.isSampled() && threadKey != null) {
                                    C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
                                    AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
                                    AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
                                    AbstractC34432GRn.A04(c62112rgA0A, fbUserSession, threadKey, str3);
                                    c62112rgA0A.Beo();
                                }
                            }
                            return C0Es.A00;
                        }
                        list.remove(str2);
                        F0h.A01(f0h, false);
                        return C0Es.A00;
                    }
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                String str4 = this.A02;
                if (str4 != null) {
                    try {
                        Uri uriA042 = C0C4.A04(str4);
                        if (uriA042 != null) {
                            c140926iVA0d.A0L(AbstractC480329m.A00((InterfaceC881248q) this.A01), uriA042, (FbUserSession) this.A00, EnumC93794aH.A09);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                return C0Es.A00;
            case 9:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                G3C g3c = (G3C) this.A01;
                String str5 = this.A02;
                HT4 ht44 = abstractC1519679d != null ? (HT4) abstractC1519679d.A03 : null;
                boolean zA1V = false;
                if (ht44 != null && (ht4A0J3 = C18N.A0J(ht44, C31554Eof.class, -401008135, -275560092)) != null && (treeJNIA0S = ht4A0J3.A0S(C31553Eoe.class, -1154204251)) != null) {
                    zA1V = AbstractC165627oS.A1V(AbstractC22353AkE.A1Y(treeJNIA0S) ? 1 : 0);
                }
                C273418w.A0G(g3c.A02);
                C8I3 c8i3 = C8I3.EFFECT;
                if (ht44 == null || (ht4A0J2 = C18N.A0J(ht44, C31554Eof.class, -401008135, -275560092)) == null) {
                    A0y = C17700kr.A00;
                } else {
                    ImmutableList immutableListA0a = ht4A0J2.A0a(-376145478, C31552Eod.class);
                    A0y = AbstractC22356AkH.A0y(immutableListA0a);
                    Iterator it = immutableListA0a.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        C273418w.A0G(g3c.A01);
                        String strA0o = ht4A0V.A0o();
                        String strA0m = ht4A0V.A0m();
                        String strA0s = ht4A0V.A0s();
                        ArtItem artItem = null;
                        if (strA0m != null && strA0o != null) {
                            try {
                                uriA04 = C0C4.A04(strA0o);
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                            if (uriA04 != null) {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                FZN fzn = new FZN();
                                fzn.A02 = uriA04;
                                fzn.A03 = false;
                                fzn.A01 = MapboxConstants.ANIMATION_DURATION;
                                fzn.A00 = MapboxConstants.ANIMATION_DURATION;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C40763JRi c40763JRi = new C40763JRi(uriA04, ECF.A14(builder, fzn), strA0s);
                                G64 g64 = new G64();
                                g64.A0F = strA0m;
                                g64.A04 = c40763JRi;
                                g64.A0B = str5;
                                g64.A0C = "SAVED STICKERS";
                                g64.A05 = c8i3;
                                artItem = new ArtItem(g64);
                                if (artItem != null) {
                                    A0y.add(artItem);
                                }
                            }
                        }
                    }
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) A0y);
                String strA0t = null;
                if (zA1V && (ht4A0J = C18N.A0J(ht44, C31554Eof.class, -401008135, -275560092)) != null && (ht4 = (HT4) ht4A0J.A0S(C31553Eoe.class, -1154204251)) != null) {
                    strA0t = ht4.A0t(-77796550);
                }
                C24750yX.A0F(immutableListCopyOf);
                return new BTR(immutableListCopyOf, strA0t);
            case 10:
                ((C24247Bci) this.A01).A00.A00(AbstractC480329m.A00((C120955my) this.A00), this.A02);
                return C0Es.A00;
            case 11:
                return C35561GuO.A00((C1XT) this.A00, Long.parseLong(this.A02));
            case 12:
                Function1 function14 = (Function1) obj;
                C24750yX.A0G(function14, 0);
                C877146l c877146l = (C877146l) C273418w.A0D(((CRO) this.A01).A00);
                List list2 = (List) this.A00;
                String str6 = this.A02;
                String strA002 = str6 != null ? C5Q9.A00(str6) : null;
                MailboxSDK$TamThreadCreationOptions mailboxSDK$TamThreadCreationOptions = new MailboxSDK$TamThreadCreationOptions();
                mailboxSDK$TamThreadCreationOptions.isPlaceholder = false;
                c877146l.A02(null, mailboxSDK$TamThreadCreationOptions, strA002, list2).addResultCallback(new ECr(function14, 69));
                return C0Es.A00;
            case 13:
                FYL fyl = (FYL) obj;
                Number number = fyl.A01;
                if (number == null || !fyl.A02) {
                    throw AnonymousClass001.A0T("Create group has failed for ACT");
                }
                ThreadKey threadKeyA01 = ThreadKey.A01(number.longValue());
                List list3 = (List) this.A00;
                String str7 = this.A02;
                C2MQ c2mqA0U = ECG.A0U(threadKeyA01);
                c2mqA0U.A0c = EnumC28011By.A0M;
                c2mqA0U.A2W = true;
                c2mqA0U.A29 = true;
                c2mqA0U.A1s = str7;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    User userA0Z = C18N.A0Z(it2);
                    C2ME c2me = new C2ME();
                    c2me.A05 = new ParticipantInfo(userA0Z);
                    ECG.A1I(c2me, arrayListA1R);
                }
                c2mqA0U.A0D(ImmutableList.copyOf((Collection) arrayListA1R));
                return ECF.A0q(c2mqA0U);
            case 14:
                if (C24750yX.areEqual(((C24625Bio) this.A01).A03, "qr_code")) {
                    GLO glo = (GLO) AbstractC165617oR.A0o(this.A00);
                    String str8 = this.A02;
                    C24750yX.A0G(str8, 1);
                    c62112rgA0A = C18O.A0A(C273418w.A03(glo.A00), "qr_code_camera_access_page_view");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("qr_unique_id", str8);
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 15:
                AbstractC1927697e abstractC1927697e = (AbstractC1927697e) obj;
                C24750yX.A0G(abstractC1927697e, 0);
                C78343kV.A03.A05(AbstractC165597oP.A00(380), AnonymousClass001.A0Z(abstractC1927697e, "Wait for ended result: ", AnonymousClass001.A0k()), new Object[0]);
                if (abstractC1927697e instanceof C184838mg) {
                    C8RR.A06((C8RR) this.A01, (InterfaceC186928qq) this.A00, "onCallAccepted: active call ended");
                } else {
                    AbstractC78323kT.A00(EnumC78313kS.A1D, null, ((InterfaceC186928qq) this.A00).Awk(), null, AbstractC93754aD.A0y("wait_for_call_condition_error", abstractC1927697e.A00, C18N.A17("active_call_local_call_id", this.A02)));
                }
                return C0Es.A00;
            case 16:
                Throwable th2 = (Throwable) obj;
                if (th2 == null) {
                    throw AnonymousClass001.A0O();
                }
                f3b = (F3B) this.A01;
                String message = th2.getMessage();
                String str9 = ((VideoChatLink) this.A00).A0P;
                C24750yX.A0C(str9);
                F3B.A03(f3b, message, str9, this.A02);
                C273418w.A0G(f3b.A03);
                return C0Es.A00;
            case 17:
                CallStartOutcome callStartOutcome = (CallStartOutcome) obj;
                if (callStartOutcome == null || C18O.A1W(callStartOutcome.A00, C8BI.A03)) {
                    f3b = (F3B) this.A01;
                    C273418w.A0G(f3b.A03);
                    return C0Es.A00;
                }
                F3B f3b2 = (F3B) this.A01;
                C273418w.A0G(f3b2.A03);
                String str10 = callStartOutcome.A01;
                String str11 = ((VideoChatLink) this.A00).A0P;
                C24750yX.A0C(str11);
                F3B.A03(f3b2, str10, str11, this.A02);
                return C0Es.A00;
            case 18:
                C32931FfM c32931FfM = (C32931FfM) this.A01;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                String str12 = this.A02;
                SettableFuture settableFutureA0f = C18N.A0f();
                GwZ gwZ = new GwZ(fbUserSession2, c32931FfM, settableFutureA0f, str12);
                InterfaceC76673fl interfaceC76673fl = c32931FfM.A00.A00.A00;
                C23K c23k = (C23K) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession2, 66145);
                c23k.A00(gwZ);
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession2, 65706);
                long j = Long.parseLong(str12);
                PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c32931FfM.A01).A00("3527223753976444");
                EDN edn = new EDN(29, gwZ, c23k, settableFutureA0f);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edn);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C35646Gwv(28, j, privacyContextA00, mailboxFeature, mailboxFutureImplA06), false);
                return C2AA.A02(ECW.A01(new C190528y9(obj, 6), 34), settableFutureA0f, C273418w.A0E(c32931FfM.A03));
            case 19:
                C30383EKq c30383EKq = (C30383EKq) obj;
                C24750yX.A0G(c30383EKq, 0);
                c30383EKq.A01(((G16) this.A01).A00, AnonymousClass001.A08(this.A02), (FbUserSession) this.A00, "MANAGE_CONTACTS");
                c30383EKq.getClass().toString();
                return C0Es.A00;
            case 20:
                AbstractC22359AkK.A0W().A0B(AbstractC480329m.A00((C2H4) this.A00).getApplicationContext(), AbstractC93734aB.A0H(this.A02), ((C24552Bhd) this.A01).A00);
                return C0Es.A00;
            case 21:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht43 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J5 = C18N.A0J(ht43, C31422EmN.class, 1467096053, 1681382755)) == null) {
                    return null;
                }
                ReachabilitySetting reachabilitySetting = (ReachabilitySetting) this.A00;
                String str13 = this.A02;
                String strA0t2 = ht4A0J5.A0t(-511516159);
                String strA0t3 = ht4A0J5.A0t(-1061090040);
                if (!(ht4A0J5.hasFieldValue(-1867169789) && ht4A0J5.getBooleanValue(-1867169789)) && (strA0t2 == null || strA0t3 == null)) {
                    return null;
                }
                if (strA0t2 == null) {
                    strA0t2 = "";
                }
                String strA01 = new C03L("  ").A01(new C03L("\n").A01(strA0t2, " "), "");
                if (strA0t3 == null) {
                    strA0t3 = "";
                }
                String strA012 = new C03L("  ").A01(new C03L("\n").A01(strA0t3, " "), "");
                C2N6.A06(reachabilitySetting);
                if (reachabilitySetting == null) {
                    throw AnonymousClass001.A0R("getAccessType");
                }
                String str14 = reachabilitySetting.A06;
                String str15 = reachabilitySetting.A07;
                ImmutableList immutableList = reachabilitySetting.A03;
                String str16 = reachabilitySetting.A08;
                ImmutableList immutableList2 = reachabilitySetting.A04;
                String str17 = reachabilitySetting.A09;
                String str18 = reachabilitySetting.A0A;
                MIL mil = reachabilitySetting.A00;
                String str19 = reachabilitySetting.A0B;
                HashSet hashSetA0y = C18N.A0y(reachabilitySetting.A0E);
                DeliverySetting deliverySetting2 = reachabilitySetting.A02;
                C24750yX.A0C(deliverySetting2);
                C4GG c4ggA0e = C18N.A0e(reachabilitySetting.A03);
                while (true) {
                    if (c4ggA0e.hasNext()) {
                        deliverySetting = (DeliverySetting) c4ggA0e.next();
                        if (C24750yX.areEqual(deliverySetting.A00, str13)) {
                        }
                    } else {
                        deliverySetting = deliverySetting2;
                    }
                }
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J5, C31421EmM.class, 957787882, 1919119238);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                if (!immutableListA0x.isEmpty()) {
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA0x);
                    while (c4ggA0e2.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e2);
                        String str20 = null;
                        HT4 ht4A0J6 = C18N.A0J(ht4A0V2, C31420EmL.class, 387585363, -562971655);
                        String strA0v2 = ht4A0V2.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsAudience", 975628804);
                        if (ht4A0J6 != null && (strA0v = ht4A0J6.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessagingReachabilitySettingsDeliveryOption", 374323620)) != null) {
                            str20 = strA0v;
                        }
                        ReachabilitySettingsProposedChanges reachabilitySettingsProposedChanges = new ReachabilitySettingsProposedChanges();
                        reachabilitySettingsProposedChanges.A00 = strA0v2;
                        reachabilitySettingsProposedChanges.A01 = null;
                        reachabilitySettingsProposedChanges.A02 = null;
                        reachabilitySettingsProposedChanges.A03 = str20;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x.add((Object) reachabilitySettingsProposedChanges);
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                C2N6.A07(strA01, "warningDialogueTitle");
                C2N6.A07(strA012, "warningDialogueDescription");
                return new ReachabilitySetting(mil, (EnumC32498FMq) ht4A0J5.A0h(EnumC32498FMq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 932952525), deliverySetting, immutableList, immutableList2, immutableListA01, str14, str15, str16, str17, str18, str19, strA012, strA01, AbstractC93764aE.A0e("accessType", hashSetA0y, hashSetA0y));
            case 22:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht42 = (HT4) abstractC1519679d3.A03) == null || (ht4A0J4 = C18N.A0J(ht42, C31439Eme.class, 768356679, -1414460724)) == null || (c31438Emd = (C31438Emd) ht4A0J4.A0L(-1087772684, C31438Emd.class, 260524500)) == null) {
                    return null;
                }
                return Qm2.A00((FbUserSession) this.A00, c31438Emd, this.A02);
            case 23:
                ThreadKey threadKey2 = (ThreadKey) obj;
                C24750yX.A0G(threadKey2, 0);
                C273418w.A0E(((C34156G9t) this.A01).A01).execute(new HEQ(threadKey2, (C1289265n) AbstractC165627oS.A12((Context) this.A00, 68269), this.A02));
                return C0Es.A00;
            case 24:
                try {
                    return new C6E0(new ZonedValue((ZonePolicy) this.A01, ((InterfaceC162707jE) this.A00).get(), this.A02));
                } catch (Exception e) {
                    C46390LzI c46390LzI = new C46390LzI();
                    c46390LzI.A00 = e;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c46390LzI;
                }
            case 25:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                C27600CyN c27600CyN = (C27600CyN) this.A01;
                VideoRenderSurface videoRenderSurfaceCreateRenderSurface = c27600CyN.A03;
                if (videoRenderSurfaceCreateRenderSurface == null) {
                    InterfaceC881448s interfaceC881448s = VideoRenderApi.CONVERTER;
                    C24750yX.A0D(interfaceC881448s);
                    Object objCrh = interfaceC186928qq.Crh(interfaceC881448s);
                    C24750yX.A0C(objCrh);
                    videoRenderSurfaceCreateRenderSurface = ((VideoRenderApi) objCrh).createRenderSurface();
                    c27600CyN.A03 = videoRenderSurfaceCreateRenderSurface;
                }
                if (videoRenderSurfaceCreateRenderSurface != null) {
                    videoRenderSurfaceCreateRenderSurface.addRenderItem(new VideoRenderItem(new StreamInfo(1, null), new P4S((InterfaceC55703Rn4) this.A00), this.A02, 0));
                }
                return C0Es.A00;
            case 26:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                C21846AbL c21846AbL = new C21846AbL((AbstractC186988qx) this.A00, (A1D) this.A01, this.A02);
                C02M.A05(AbstractC76793hO.A00(20), -2036186913);
                try {
                    c189608wU2.A04.put(State.class, new C190548yB(c21846AbL, 9));
                    i2 = -1445363931;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th3) {
                    th = th3;
                    i = -1444840081;
                    C02M.A00(i);
                    throw th;
                }
            case 27:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                AnonymousClass469 anonymousClass469 = (AnonymousClass469) this.A00;
                C273418w.A0G(((C8AN) this.A01).A02);
                String str21 = this.A02;
                C24750yX.A0G(str21, 2);
                HG8 hg8 = new HG8();
                hg8.A04 = mediaResource;
                hg8.A05 = str21;
                hg8.A00 = C273318u.A00(132641);
                hg8.A01 = C273518x.A00(49287);
                hg8.A03 = C273518x.A00(132645);
                hg8.A02 = C273518x.A00(114781);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ECG.A0k(anonymousClass469, hg8);
            case 28:
                AbstractC36886Hev abstractC36886Hev = (AbstractC36886Hev) obj;
                C24750yX.A0G(abstractC36886Hev, 0);
                HYP hyp = (HYP) this.A00;
                KK1 kk1 = (KK1) this.A01;
                C36738HcQ c36738HcQ = kk1.A00;
                synchronized (c36738HcQ.A0A) {
                    hyt = c36738HcQ.A00;
                }
                hyp.A0G(new C36547HYa(hyt), KK1.A00(abstractC36886Hev, kk1, C0RG.A01), "acq", this.A02);
                return C0Es.A00;
            case 29:
                C41974Jss c41974Jss = (C41974Jss) obj;
                C24750yX.A0G(c41974Jss, 0);
                C41974Jss c41974Jss2 = (C41974Jss) this.A00;
                return C41974Jss.A00(c41974Jss2.A00, c41974Jss2.A01, c41974Jss.A02, c41974Jss.A04, c41974Jss.A03, this.A02 != null ? C42021Jtx.A05(c41974Jss.A06, c41974Jss2.A06) : c41974Jss2.A06, c41974Jss.A05);
            case 30:
                C41974Jss c41974Jss3 = (C41974Jss) obj;
                C24750yX.A0G(c41974Jss3, 0);
                C41974Jss c41974Jss4 = (C41974Jss) this.A00;
                EnumC39956Ixd enumC39956Ixd = c41974Jss4.A00;
                if (this.A02 != null) {
                    InterfaceC60216UDy interfaceC60216UDy = c41974Jss3.A05;
                    InterfaceC60216UDy interfaceC60216UDy2 = c41974Jss4.A05;
                    int iA00 = C03S.A00(AnonymousClass177.A1Q(interfaceC60216UDy, 10));
                    if (iA00 < 16) {
                        iA00 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                    for (Object obj5 : interfaceC60216UDy) {
                        linkedHashMap.put(((C40315J9k) obj5).A00, obj5);
                    }
                    LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMap);
                    int iA002 = C03S.A00(AnonymousClass177.A1Q(interfaceC60216UDy2, 10));
                    if (iA002 < 16) {
                        iA002 = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA002);
                    for (Object obj6 : interfaceC60216UDy2) {
                        linkedHashMap2.put(((C40315J9k) obj6).A00, obj6);
                    }
                    linkedHashMapA04.putAll(linkedHashMap2);
                    interfaceC60216UDyA01 = TSj.A01(linkedHashMapA04.values());
                } else {
                    interfaceC60216UDyA01 = c41974Jss4.A05;
                }
                return C41974Jss.A00(enumC39956Ixd, c41974Jss4.A01, c41974Jss3.A02, c41974Jss3.A04, c41974Jss3.A03, c41974Jss3.A06, interfaceC60216UDyA01);
            case 31:
                C41626Jkh c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                C41741Jmm c41741Jmm = (C41741Jmm) this.A00;
                String strA0t4 = c41741Jmm.A00;
                if (strA0t4 == null) {
                    strA0t4 = C18N.A0t(((AbstractC41978Jt9) this.A01).A00, 2132026513);
                }
                c41626Jkh.A03 = strA0t4;
                c41626Jkh.A00 = EnumC39807IvE.A02;
                c41626Jkh.A02 = this.A02;
                c41626Jkh.A06 = c41741Jmm.A01;
                return C0Es.A00;
            case 32:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                ((C41719JmP) AbstractC165617oR.A0o(this.A01)).A00(context, new C34939Ghs((C2JG) this.A00), null, this.A02);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C25273Bta c25273Bta = (C25273Bta) this.A01;
                Object[] objArr = {c25273Bta.A02, Boolean.valueOf(c25273Bta.A03), c25273Bta.A00};
                String str22 = this.A02;
                c49412Fr.A02(new C22402Al2(this.A00, c25273Bta, str22, 3), objArr);
                c49412Fr.A02(new E43(str22, c25273Bta, 6), new Object[]{c25273Bta.A01});
                return C0Es.A00;
            default:
                ((Function2) this.A01).invoke(this.A02, this.A00);
                return C0Es.A00;
        }
    }
}
