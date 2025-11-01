package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: X.DcM */
/* loaded from: classes6.dex */
public final class C28532DcM implements C4LW {

    /* renamed from: $t */
    public final int f1393$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C28532DcM(Object obj, Object obj2, String str, int i) {
        this.f1393$t = i;
        this.A01 = obj2;
        this.A02 = str;
        this.A00 = obj;
    }

    private void A00() {
        FriendsTabFragment friendsTabFragment = ((C22647Ap9) this.A00).A00;
        EA8 ea8 = friendsTabFragment.mListener;
        if (ea8 != null) {
            C51S c51s = (C51S) friendsTabFragment.A17.get();
            UserKey userKey = (UserKey) this.A01;
            C24750yX.A0G(userKey, 0);
            ea8.CIR(C51S.A00(c51s, userKey), NavigationTrigger.A06(AbstractC93724aA.A00(84), this.A02));
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        switch (this.f1393$t) {
            case 0:
                D4Z d4z = (D4Z) this.A01;
                ((C27800D4x) C273418w.A0D(d4z.A05)).A02(d4z.A00, d4z.A01, String.valueOf(this.A02), AbstractC93754aD.A0s(((CommunityMessagingInviteLinkData) this.A00).A0C));
                return;
            case 1:
                A00();
                return;
            case 2:
                B67.A03((B67) this.A01, "FAILED", this.A02, (List) this.A00);
                return;
            case 3:
                C24750yX.A0G(th, 0);
                boolean z = th instanceof CancellationException;
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                C27021CnX c27021CnX = (C27021CnX) this.A00;
                String str2 = graphQLErrorFromException != null ? graphQLErrorFromException.description : null;
                C25716C6n c25716C6n = c27021CnX.A00;
                C25716C6n.A04(c25716C6n);
                if (!z) {
                    if (c25716C6n.A05 == null) {
                        str = "fbUserSession";
                    } else if ((!C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151897318L) || str2 == null) && (str2 = c25716C6n.A0F) == null) {
                        str = "simpleGenericErrorMessageStr";
                    } else {
                        c25716C6n.A0E = str2;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c25716C6n.A0G = false;
                c25716C6n.A1d();
                return;
            case 4:
                C24750yX.A0G(th, 0);
                C273418w.A0E(((C40734JQd) this.A01).A01).execute(new RunnableC28775Dga((J8U) this.A00, th));
                return;
            default:
                return;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4A0J;
        String strA0t;
        String str;
        C25716C6n c25716C6n;
        String str2;
        boolean z;
        switch (this.f1393$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.booleanValue()) {
                    D4Z d4z = (D4Z) this.A01;
                    ((C27800D4x) C273418w.A0D(d4z.A05)).A02(d4z.A00, d4z.A01, String.valueOf(this.A02), AbstractC93754aD.A0s(((CommunityMessagingInviteLinkData) this.A00).A0C));
                    return;
                }
                return;
            case 1:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                if (threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    EA8 ea8 = ((C22647Ap9) this.A00).A00.mListener;
                    if (ea8 == null) {
                        return;
                    }
                    if (threadKey != null) {
                        ea8.CIR(threadKey, NavigationTrigger.A06(AbstractC93724aA.A00(84), this.A02));
                        return;
                    }
                }
                A00();
                return;
            case 2:
                List<List> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (List list2 : list) {
                            if (list2 == null || list2.isEmpty()) {
                            }
                        }
                    }
                    B67 b67 = (B67) this.A01;
                    Integer num = C0RG.A00;
                    List list3 = (List) this.A00;
                    String str3 = this.A02;
                    B67.A02(b67, num, null, str3, list3);
                    str = "fbUserSession";
                    if (b67.A00 != null) {
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36324123266208973L);
                        b67.A08 = true;
                        if (!zA1X) {
                            FbUserSession fbUserSession = b67.A00;
                            if (fbUserSession != null) {
                                C1XD c1xd = (C1XD) C1C7.A02(null, fbUserSession, 81934);
                                C27591CyC c27591CyC = b67.A03;
                                if (c27591CyC != null) {
                                    C273418w.A0C(c27591CyC.A01).markerStart(976892663);
                                    C273418w.A0C(c27591CyC.A01).markerPoint(976892663, "start_key_verification");
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                                    Iterator it = list3.iterator();
                                    while (it.hasNext()) {
                                        C18N.A1R(arrayListA1R, Long.parseLong(AnonymousClass001.A0h(it)));
                                    }
                                    C24750yX.A0F(c1xd.A00(new C28286DTg(list3, b67, str3, 5), arrayListA1R));
                                    return;
                                }
                                str = "keyVerificationLogger";
                                break;
                            }
                        } else {
                            C27554CxP c27554CxP = b67.A02;
                            if (c27554CxP != null) {
                                C27521Cwd c27521Cwd = new C27521Cwd(b67, str3, list3);
                                C24750yX.A0G(list3, 0);
                                if (c27554CxP.A09 == null) {
                                    CJ0 cj0 = CJ0.A03;
                                    CKA cka = CKA.A04;
                                    C03R c03rA17 = C18N.A17(cj0, cka);
                                    CJ0 cj02 = CJ0.A02;
                                    c27554CxP.A09 = C05A.A03(AbstractC22356AkH.A1b(cj02, cka, c03rA17));
                                    if (c27554CxP.A06 == null) {
                                        c27554CxP.A06 = c27521Cwd;
                                    }
                                    C27591CyC c27591CyC2 = c27554CxP.A07;
                                    C273418w.A0C(c27591CyC2.A01).markerStart(976894884);
                                    C273418w.A0C(c27591CyC2.A01).markerPoint(976894884, "start_verification");
                                    C273418w.A0C(c27591CyC2.A01).markerAnnotate(976894884, "userids_in_thread", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list3, null));
                                    if (C18N.A1X(C1CO.A08(), 36315726624729201L)) {
                                        C22463Am3 c22463Am3A00 = C22463Am3.A00(list3, c27554CxP, 59);
                                        C25730CAu c25730CAu = c27554CxP.A02;
                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c25730CAu, 0);
                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C22570Anp(18, c25730CAu, mailboxFutureImplA04, list3), false);
                                        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
                                    } else {
                                        c27591CyC2.A00("minos_ui_not_enabled");
                                        c27554CxP.A01(CKA.A02, cj02);
                                    }
                                    C27591CyC c27591CyC3 = c27554CxP.A07;
                                    C273418w.A0C(c27591CyC3.A01).markerStart(976892663);
                                    C273418w.A0C(c27591CyC3.A01).markerPoint(976892663, "start_key_verification");
                                    C1XD c1xd2 = (C1XD) C273418w.A0D(c27554CxP.A05);
                                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(list3);
                                    Iterator it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        C18N.A1R(arrayListA1R2, Long.parseLong(AnonymousClass001.A0h(it2)));
                                    }
                                    c1xd2.A00(C22388Ako.A00(c27554CxP, 100), arrayListA1R2);
                                    return;
                                }
                                return;
                            }
                            str = "requestsController";
                            break;
                        }
                    }
                }
                B67.A03((B67) this.A01, "FAILURE", this.A02, (List) this.A00);
                return;
            case 3:
                if (obj != null) {
                    String str4 = this.A02;
                    C273418w.A0G(((C26159CUp) this.A01).A02);
                    boolean zAreEqual = C24750yX.areEqual(str4, C27825D8f.A00());
                    c25716C6n = ((C27021CnX) this.A00).A00;
                    C25716C6n.A04(c25716C6n);
                    c25716C6n.A00++;
                    str2 = null;
                    if (!zAreEqual) {
                        c25716C6n.A0E = null;
                        z = true;
                    }
                    c25716C6n.A0G = z;
                    c25716C6n.A1d();
                    return;
                }
                c25716C6n = ((C27021CnX) this.A00).A00;
                C25716C6n.A04(c25716C6n);
                c25716C6n.A00++;
                if (c25716C6n.A05 != null) {
                    if (C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151897318L)) {
                        str2 = c25716C6n.A0D;
                        if (str2 == null) {
                            str = "moreSpecificGenericErrorMessageStr";
                            break;
                        }
                    } else {
                        str2 = c25716C6n.A0F;
                        if (str2 == null) {
                            str = "simpleGenericErrorMessageStr";
                            break;
                        }
                    }
                    c25716C6n.A0G = z;
                    c25716C6n.A1d();
                    return;
                }
                str = "fbUserSession";
                break;
                c25716C6n.A0E = str2;
                z = false;
                c25716C6n.A0G = z;
                c25716C6n.A1d();
                return;
            case 4:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                C24750yX.A0G(interfaceC50532OXf, 0);
                HT4 ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I == null || (ht4A0J = C18N.A0J(ht4A0I, C23633BFu.class, 2004207564, 1163400676)) == null) {
                    ((J8U) this.A00).A00();
                    return;
                }
                HT4 ht4A0N = AbstractC22360AkL.A0N(ht4A0J, C23632BFt.class, 1097546742, 744501939);
                List listA0x = ht4A0N != null ? AbstractC165607oQ.A0x(ht4A0N, C23631BFs.class, 1097546742, 2137735219) : C17700kr.A00;
                String str5 = this.A02;
                J8U j8u = (J8U) this.A00;
                ArrayList arrayListA1R3 = AnonymousClass177.A1R(listA0x);
                Iterator it3 = listA0x.iterator();
                while (it3.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it3);
                    try {
                        C24750yX.A0F(ht4A0V);
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        TriState triState = TriState.YES;
                        StickerCapabilities stickerCapabilitiesA01 = AbstractC1718680i.A01(triState, null, triState, null, null, null, null);
                        Iterator<E> it4 = AbstractC165607oQ.A0x(ht4A0V, C23630BFr.class, 329624972, 1600183314).iterator();
                        Sticker stickerA00 = null;
                        while (it4.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                            if (ht4A0V2.A0o() != null) {
                                Uri uriA0F = AbstractC93734aB.A0F(new URL(ht4A0V2.A0o()).toString());
                                HT4 ht4A0J2 = C18N.A0J(ht4A0V, C23629BFq.class, -727706089, -52826658);
                                if (stickerA00 == null) {
                                    C143476nB c143476nB = new C143476nB();
                                    String strA0t2 = ht4A0V.A0t(-1819551619);
                                    if (strA0t2 == null) {
                                        strA0t2 = "";
                                    }
                                    c143476nB.A0D = strA0t2;
                                    if (ht4A0J2 == null || (strA0t = ht4A0J2.A0t(-609950006)) == null) {
                                        strA0t = "";
                                    }
                                    c143476nB.A0B = new AvatarStickerMetadata(null, 1, strA0t, null, false);
                                    c143476nB.A0F = "2191329907595522";
                                    c143476nB.A0A = EnumC143496nE.AVATAR;
                                    c143476nB.A01 = uriA0F;
                                    c143476nB.A08 = uriA0F;
                                    c143476nB.A03(stickerCapabilitiesA01);
                                    stickerA00 = c143476nB.A00();
                                }
                                C5VS c5vs = new C5VS();
                                c5vs.A0h = ht4A0V2.A0s();
                                c5vs.A0D = uriA0F;
                                c5vs.A0G = uriA0F;
                                c5vs.A0x = ht4A0V2.A0t(-196041627);
                                c5vs.A02();
                                if (ht4A0V2.hasFieldValue(113126854)) {
                                    c5vs.A04 = ht4A0V2.getIntValue(113126854);
                                }
                                if (ht4A0V2.hasFieldValue(-1221029593)) {
                                    c5vs.A00 = ht4A0V2.getIntValue(-1221029593);
                                }
                                builderA0x.add((Object) AbstractC93734aB.A0p(c5vs));
                            }
                        }
                        arrayListA1R3.add(new ExternalMediaGraphQLResult(stickerA00, null, EnumC39774Iuh.A04, builderA0x.build(), str5, ""));
                    } catch (MalformedURLException e) {
                        C18960nH.A0H("AvatarContentSearchUtil", "Failed to parse thumbnail url for avatar sticker query", e);
                        j8u.A00();
                        return;
                    }
                }
                C273418w.A0E(((C40734JQd) this.A01).A01).execute(new KVG(j8u, C18N.A0d(arrayListA1R3)));
                return;
            default:
                String str6 = this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str6, "prompt_id"), graphQlQueryParamSetA0U, "data");
                graphQlQueryParamSetA0U.A05("msgr_channel_prompt_submissions_paginating_first", 14);
                C1O9.A02(fbUserSession2).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BNK.class, null, "MessengerBroadcastChannelPromptFetchResponsesQuery", null, "fbandroid", null, 925031484, 0, 1578899676L, 1578899676L, false, true)));
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
