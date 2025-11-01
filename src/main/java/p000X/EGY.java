package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class EGY implements C4G2 {

    /* renamed from: $t */
    public final int f1658$t;
    public final Object A00;
    public final Object A01;

    public EGY(Object obj, Object obj2, int i) {
        this.f1658$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) throws Resources.NotFoundException {
        Throwable th;
        C4G2 c4g2;
        switch (this.f1658$t) {
            case 0:
                return;
            case 1:
                FeedbackReportFragment feedbackReportFragment = ((GSA) this.A01).A09;
                if (feedbackReportFragment != null) {
                    feedbackReportFragment.A1W((FbUserSession) this.A00);
                    return;
                }
                return;
            case 2:
                th = (Throwable) obj2;
                Go1 go1 = (Go1) this.A00;
                C18N.A0I(go1.A01).softReport("NeueContactPickerChatCreateLoader", "Load failed", th);
                c4g2 = go1.A00;
                break;
            case 3:
                th = (Throwable) obj2;
                Go2 go2 = (Go2) this.A00;
                C18N.A0I(go2.A01).softReport("TopFriendsLoader failure", "", th);
                c4g2 = go2.A00;
                break;
            case 4:
                C18960nH.A02(C32191F4q.class, "onLoadFailed");
                ((AbstractC62992t9) this.A01).setException((Throwable) obj2);
                return;
            case 5:
                GKV gkv = (GKV) obj;
                C32870Fdi c32870Fdi = (C32870Fdi) obj2;
                C24750yX.A0I(gkv, c32870Fdi);
                C180658ec c180658ec = (C180658ec) this.A00;
                String str = gkv.A08;
                boolean zA1W = C18O.A1W(gkv.A06, FKI.MORE_MESSAGES);
                boolean z = gkv.A0B;
                ServiceException serviceException = c32870Fdi.A00;
                C24750yX.A0B(serviceException);
                c180658ec.A00(serviceException, str, zA1W, z, c32870Fdi.A01);
                return;
            default:
                C24750yX.A0G(obj2, 1);
                C78343kV.A03.A06(AbstractC22351AkC.A00(37), AnonymousClass001.A0Z(obj2, "Failed to load thread list ", AnonymousClass001.A0k()), C18N.A1Z());
                ((InterfaceC89104Dm) this.A00).CsZ(HLI.A00, C17700kr.A00);
                return;
        }
        if (c4g2 != null) {
            c4g2.CCM(this.A01, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x02a4  */
    @Override // p000X.C4G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) throws Resources.NotFoundException {
        MarketplaceFeedbackPage marketplaceFeedbackPage;
        MarketplaceThreadData marketplaceThreadData;
        String string;
        String strA0l;
        C4G2 c4g2;
        ImmutableList immutableListCopyOf;
        Object obj3;
        MessagesCollection messagesCollection;
        ImmutableList immutableList;
        ParticipantInfo participantInfo;
        String str;
        switch (this.f1658$t) {
            case 0:
                return;
            case 1:
                C0CW c0cw = (C0CW) obj2;
                boolean zA0Q = C24750yX.A0Q(0, obj, c0cw);
                Object obj4 = c0cw.A00;
                if (obj4 == null) {
                    FeedbackReportFragment feedbackReportFragment = ((GSA) this.A01).A09;
                    if (feedbackReportFragment != null) {
                        feedbackReportFragment.A1W((FbUserSession) this.A00);
                        return;
                    }
                    return;
                }
                C32981Fge c32981Fge = (C32981Fge) obj4;
                String str2 = c32981Fge.A02;
                C24750yX.A0C(str2);
                GSA gsa = (GSA) this.A01;
                gsa.A0H = str2;
                FeedbackReportFragment feedbackReportFragment2 = gsa.A09;
                if (feedbackReportFragment2 != null) {
                    feedbackReportFragment2.A0U = str2;
                }
                C32986Fgj c32986Fgj = gsa.A05;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C30653EZo c30653EZo = new C30653EZo();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "rapid_reporting_prompt_node_token"), ((C84783ws) c30653EZo).A00, "input");
                C99824lL c99824lL = new C99824lL(c30653EZo);
                C273418w.A0G(c32986Fgj.A03);
                C1O9.A02(fbUserSession).A04(c99824lL);
                String strA00 = GSA.A00(gsa);
                FRXParams fRXParams = gsa.A03;
                Integer numA00 = fRXParams.A00();
                String str3 = numA00 != C0RG.A00 ? null : c32981Fge.A01;
                FeedbackReportFragment feedbackReportFragment3 = gsa.A09;
                if (feedbackReportFragment3 != null) {
                    int iIntValue = numA00.intValue();
                    if (iIntValue == zA0Q) {
                        if (feedbackReportFragment3.A0E == null) {
                            throw AnonymousClass001.A0O();
                        }
                        HashSet hashSetA12 = ECH.A12();
                        String str4 = c32981Fge.A05;
                        String str5 = c32981Fge.A04;
                        ImmutableList immutableList2 = c32981Fge.A00;
                        C2N6.A07(immutableList2, "feedbackTags");
                        marketplaceFeedbackPage = new MarketplaceFeedbackPage(immutableList2, null, null, strA00, null, null, str5, str4, hashSetA12, false, false, false);
                    } else {
                        if (iIntValue != 4) {
                            if (iIntValue != 2) {
                                if (iIntValue == 5) {
                                    strA0l = EnumC113315Th.A0A == fRXParams.A09 ? C18O.A0l(C1CO.A08(), "", 36876322916926189L) : null;
                                    string = c32981Fge.A03;
                                } else {
                                    if (iIntValue != 0) {
                                        feedbackReportFragment3.A1b(c32981Fge, strA00, str3, null, null);
                                        return;
                                    }
                                    EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0M;
                                    EnumC113335Tj enumC113335Tj2 = fRXParams.A00;
                                    string = enumC113335Tj == enumC113335Tj2 ? gsa.A0F.getString(2132026210) : c32981Fge.A03;
                                    if (EnumC113335Tj.A0O == enumC113335Tj2 || EnumC113335Tj.A0Y == enumC113335Tj2) {
                                        strA0l = C18O.A0l(C1CO.A08(), "", 36876322916729580L);
                                    }
                                }
                            } else {
                                string = gsa.A0F.getString(2132026243);
                                strA0l = null;
                            }
                            feedbackReportFragment3.A1b(c32981Fge, strA00, str3, string, strA0l);
                            return;
                        }
                        ThreadSummary threadSummary = feedbackReportFragment3.A0N;
                        if (threadSummary != null && (marketplaceThreadData = threadSummary.A0l) != null) {
                            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A01;
                            String str6 = marketplaceThreadData.A05;
                            if (marketplaceThreadUserData != null && str6 != null) {
                                String str7 = marketplaceThreadUserData.A07;
                                HashSet hashSetA122 = ECH.A12();
                                String str8 = c32981Fge.A05;
                                String str9 = c32981Fge.A04;
                                ImmutableList immutableList3 = c32981Fge.A00;
                                C2N6.A07(immutableList3, "feedbackTags");
                                marketplaceFeedbackPage = new MarketplaceFeedbackPage(immutableList3, null, null, strA00, str6, str7, str9, str8, hashSetA122, false, false, zA0Q);
                            }
                        }
                    }
                    FRXPage fRXPage = new FRXPage(marketplaceFeedbackPage.A00(), marketplaceFeedbackPage.A03);
                    fRXPage.A07 = marketplaceFeedbackPage;
                    FeedbackReportFragment.A0A(fRXPage, feedbackReportFragment3);
                    return;
                }
                return;
            case 2:
                C36061h6 c36061h6 = (C36061h6) obj2;
                Go1 go1 = (Go1) this.A00;
                c4g2 = go1.A00;
                if (c4g2 != null) {
                    if (c36061h6 != C36061h6.A0F) {
                        ImmutableList immutableList4 = c36061h6.A07;
                        immutableListCopyOf = immutableList4 != null ? ImmutableList.copyOf(AbstractC53412Zr.A01(go1.A06, immutableList4)) : ImmutableList.m410of();
                        c4g2 = go1.A00;
                        obj3 = this.A01;
                        c4g2.CCl(obj3, new C33847Fwp(immutableListCopyOf));
                        return;
                    }
                    obj3 = this.A01;
                    immutableListCopyOf = ImmutableList.m410of();
                    c4g2.CCl(obj3, new C33847Fwp(immutableListCopyOf));
                    return;
                }
                return;
            case 3:
                C36061h6 c36061h62 = (C36061h6) obj2;
                Go2 go2 = (Go2) this.A00;
                c4g2 = go2.A00;
                if (c4g2 != null) {
                    if (c36061h62 != C36061h6.A0F) {
                        immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A01(go2.A06, c36061h62.A09));
                        c4g2 = go2.A00;
                        obj3 = this.A01;
                        c4g2.CCl(obj3, new C33847Fwp(immutableListCopyOf));
                        return;
                    }
                    obj3 = this.A01;
                    immutableListCopyOf = ImmutableList.m410of();
                    c4g2.CCl(obj3, new C33847Fwp(immutableListCopyOf));
                    return;
                }
                return;
            case 4:
                C36061h6 c36061h63 = (C36061h6) obj2;
                if (c36061h63 == null || (immutableList = c36061h63.A03) == null) {
                    C18960nH.A02(C32191F4q.class, "Received null result or null contacts list");
                    ((AbstractC62992t9) this.A01).setException(new FQ7("Received null result or null contacts list"));
                    return;
                } else {
                    immutableList.size();
                    ECF.A1Z(this.A01, immutableList);
                    return;
                }
            case 5:
                GKV gkv = (GKV) obj;
                C24750yX.A0G(gkv, 0);
                C180658ec c180658ec = (C180658ec) this.A00;
                C24750yX.A0B(gkv.A05);
                C1277760e c1277760e = c180658ec.A00.A08;
                if (c1277760e != null) {
                    C34231dc c34231dc = c1277760e.A00;
                    c34231dc.A0F.A07(C18M.A00(394), false);
                    if (c34231dc.A0r) {
                        c34231dc.A0r = false;
                        c34231dc.A1c(true);
                    }
                    C6SR c6sr = c34231dc.A0b;
                    C60Y c60yA03 = C6SR.A03(c6sr);
                    Bundle bundleA0G = C18N.A0G();
                    if (c60yA03 != null && (messagesCollection = c60yA03.A01) != null) {
                        Iterator it = AbstractC53412Zr.A01(ECW.A00(c6sr, 69), messagesCollection.A01).iterator();
                        ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                        AbstractC29311Iu.A04(arrayListA0t, it);
                        bundleA0G.putStringArrayList("loaded_message_ids", arrayListA0t);
                        Activity activityA1Q = c6sr.A1Q();
                        if (activityA1Q != null && activityA1Q.getIntent() != null) {
                            bundleA0G.putParcelable(AbstractC165597oP.A00(402), activityA1Q.getIntent().getExtras());
                        }
                    }
                    c6sr.A3B.get();
                    return;
                }
                return;
            default:
                C37091iv c37091iv = (C37091iv) obj2;
                C24750yX.A0G(c37091iv, 1);
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                long j = C40818JTt.A06;
                ImmutableList immutableList5 = c37091iv.A02.A01;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableList5.iterator();
                while (it2.hasNext()) {
                    ThreadSummary threadSummary2 = (ThreadSummary) it2.next();
                    C24750yX.A0F(threadSummary2);
                    String strA0j = threadSummary2.A1s;
                    if (strA0j == null) {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        ImmutableList immutableList6 = threadSummary2.A1B;
                        C24750yX.A0C(immutableList6);
                        Iterator<E> it3 = immutableList6.iterator();
                        while (it3.hasNext()) {
                            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it3);
                            if (threadParticipantA0j != null) {
                                C18N.A1L(threadParticipantA0j.A05.A0A, arrayListA0t3);
                            }
                        }
                        if (!arrayListA0t3.isEmpty()) {
                            strA0j = C18O.A0j(", ", arrayListA0t3, null);
                        }
                    }
                    if (strA0j != null && strA0j.length() != 0) {
                        ImmutableList immutableList7 = threadSummary2.A1B;
                        if (immutableList7.size() > 1) {
                            ThreadKey threadKey = threadSummary2.A0i;
                            if (!threadKey.A13() && threadKey.A1C()) {
                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                Iterator<E> it4 = immutableList7.iterator();
                                while (it4.hasNext()) {
                                    ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(it4);
                                    if (threadParticipantA0j2 != null && (participantInfo = threadParticipantA0j2.A05) != null && (str = participantInfo.A0G.f3830id) != null) {
                                        arrayListA0t4.add(str);
                                    }
                                }
                                arrayListA0t2.add(new BTE(threadSummary2, strA0j, AbstractC12100Xa.A0l(arrayListA0t4), 4));
                            }
                        }
                    }
                }
                interfaceC89104Dm.CsZ(HLJ.A00, AbstractC12100Xa.A0i(arrayListA0t2));
                return;
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        C4G2 c4g2;
        switch (this.f1658$t) {
            case 1:
                GSA gsa = (GSA) this.A01;
                FeedbackReportFragment feedbackReportFragment = gsa.A09;
                if (feedbackReportFragment != null) {
                    String strA00 = GSA.A00(gsa);
                    if (feedbackReportFragment.A0E == null) {
                        throw AnonymousClass001.A0O();
                    }
                    FeedbackPage feedbackPage = new FeedbackPage(ImmutableList.m410of(), null, null, strA00, null, null, null, null, AnonymousClass001.A0x(), true, false);
                    FRXPage fRXPage = new FRXPage(feedbackPage.A00(), feedbackPage.A03);
                    fRXPage.A05 = feedbackPage;
                    FeedbackReportFragment.A0C(fRXPage, feedbackReportFragment);
                    return;
                }
                return;
            case 2:
                c4g2 = ((Go1) this.A00).A00;
                break;
            case 3:
                c4g2 = ((Go2) this.A00).A00;
                break;
            case 4:
            default:
                return;
            case 5:
                GKV gkv = (GKV) obj;
                C24750yX.A0I(gkv, listenableFuture);
                if (gkv.A0C) {
                    ((C180658ec) this.A00).A02(listenableFuture, C18O.A1W(gkv.A06, FKI.MORE_MESSAGES), gkv.A0B);
                    return;
                }
                return;
        }
        if (c4g2 != null) {
            c4g2.CD3(listenableFuture, this.A01);
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        ImmutableList immutableList;
        switch (this.f1658$t) {
            case 0:
                EGX egx = (EGX) obj2;
                EGS egs = (EGS) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (egs.A03 != null) {
                    if (!egx.A07 && egx.A02 == null) {
                        User user = egx.A04;
                        if (user != null) {
                            C1C7.A04(fbUserSession, 65584);
                            C5TN c5tnA03 = C5TM.A03(user);
                            Preconditions.checkNotNull(c5tnA03);
                            EGS.A03(egs, egs.A06.A01(c5tnA03, -1).toString());
                            EGS.A02(egs, ((C36571hz) C1C7.A04(fbUserSession, 16670)).A0Q(user));
                            break;
                        }
                    } else {
                        EGS.A00(fbUserSession, egs, egx.A02);
                        break;
                    }
                }
                break;
            case 4:
                C36061h6 c36061h6 = (C36061h6) obj2;
                if (c36061h6 != null && (immutableList = c36061h6.A03) != null) {
                    immutableList.size();
                    break;
                } else {
                    C18960nH.A02(C32191F4q.class, "Received null result or null contacts list");
                    break;
                }
                break;
            case 5:
                EGX egx2 = (EGX) obj2;
                C24750yX.A0G(egx2, 1);
                C35544Gu7 c35544Gu7 = (C35544Gu7) this.A01;
                boolean z = c35544Gu7.A01;
                boolean z2 = egx2.A07;
                if (z) {
                    if (z2) {
                    }
                } else if (!z2) {
                    c35544Gu7.A01 = true;
                }
                C180658ec c180658ec = (C180658ec) this.A00;
                DataFetchDisposition dataFetchDisposition = egx2.A00;
                C24750yX.A0B(dataFetchDisposition);
                c180658ec.A01(new C60P(dataFetchDisposition, egx2.A01, egx2.A02, C60Q.A03, egx2.A04, egx2.A05, z2));
                break;
        }
    }
}
