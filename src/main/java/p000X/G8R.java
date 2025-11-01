package p000X;

import android.content.Context;
import android.os.CountDownTimer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G8R {
    public final Set A00 = new CopyOnWriteArraySet();

    /* JADX WARN: Removed duplicated region for block: B:196:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, InterfaceC36419HRz interfaceC36419HRz, Integer num) {
        String str;
        ThreadSummary threadSummary;
        ThreadRtcCallInfoData threadRtcCallInfoDataBJ5;
        String str2;
        boolean zA0Q = C24750yX.A0Q(0, context, num);
        for (GPr gPr : this.A00) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                FbUserSession fbUserSession = gPr.A02;
                InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) AbstractC29061Hl.A04(gPr.A00, fbUserSession, 65971);
                C273418w.A0G(gPr.A04);
                boolean z = interfaceC36419HRz instanceof EYC;
                String strA0Z = AbstractC10760Rg.A0Z("trigger_add_participant_scrim_", z ? "suggestion" : "unset");
                C24750yX.A0G(strA0Z, 0);
                ((C191188zH) interfaceC22288Aj8).BfQ("SCRIM_ADD_PEOPLE", ImmutableMap.m424of((Object) "trigger", (Object) strA0Z));
                GIW giw = (GIW) C273418w.A0D(gPr.A08);
                RtcListItemTrackableItem rtcListItemTrackableItem = null;
                if (z && (str2 = ((EYC) interfaceC36419HRz).A06.A17) != null) {
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    rtcListItemTrackableItem = new RtcListItemTrackableItem(FKU.A03, str2, "suggestion", -1, -1);
                }
                if (rtcListItemTrackableItem != null) {
                    AbstractC62122ri abstractC62122riA0G = ECF.A0G(EQ0.A00(ECH.A08(giw.A01)), C18M.A00(1805));
                    if (abstractC62122riA0G.A0C()) {
                        AbstractC33254FmU.A00(abstractC62122riA0G, rtcListItemTrackableItem);
                        abstractC62122riA0G.A09("surface", "video_tab");
                        abstractC62122riA0G.A08("session_id", GIW.A00(giw));
                        abstractC62122riA0G.A09("conversion_type", "video");
                        abstractC62122riA0G.A03();
                    }
                    rtcListItemTrackableItem.toString();
                }
                if (z && (str = ((EYC) interfaceC36419HRz).A06.A17) != null) {
                    C40531pn c40531pn = (C40531pn) ((C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713));
                    if (!c40531pn.A0N && c40531pn.A00 != 0 && (threadSummary = c40531pn.A06) != null) {
                        ImmutableList immutableListA01 = C5T5.A01(threadSummary);
                        if (immutableListA01 != null) {
                            C4GG c4ggA0e = C18N.A0e(immutableListA01);
                            while (c4ggA0e.hasNext()) {
                                if (str.equals(c4ggA0e.next())) {
                                    break;
                                }
                            }
                            if (!((C113355Tl) C273418w.A0D(gPr.A05)).A06(threadSummary)) {
                                boolean z2 = ECI.A1a(gPr.A05, threadSummary) ? false : true;
                                C2N7 c2n7 = (C2N7) AbstractC29061Hl.A04(context, fbUserSession, 66053);
                                ThreadKey threadKey = threadSummary.A0i;
                                C2N8 c2n8 = (C2N8) c2n7.A04.get(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
                                if (z2) {
                                    C23061AwO c23061AwOA0Q = ECJ.A0Q(context, gPr.A07);
                                    c23061AwOA0Q.A0M(2132032646);
                                    c23061AwOA0Q.A0A(new GTO(11));
                                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0Q.A0L();
                                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = gPr.A01;
                                    if (dialogInterfaceC37358Hog != null) {
                                        dialogInterfaceC37358Hog.dismiss();
                                        gPr.A01 = null;
                                    }
                                    gPr.A01 = dialogInterfaceC37358HogA0L;
                                    dialogInterfaceC37358HogA0L.show();
                                } else if (ThreadKey.A0q(threadKey) || ((c2n8 != null && c2n8.A02 == zA0Q) || ((threadRtcCallInfoDataBJ5 = threadSummary.BJ5()) != null && threadRtcCallInfoDataBJ5.A04 == zA0Q))) {
                                    ((C8p4) AbstractC93754aD.A0l(67089)).A03(((C191188zH) ((InterfaceC22288Aj8) AbstractC29061Hl.A04(context, fbUserSession, 65971))).A01, "EXPANSION_ADD_NEW_PARTICIPANT_WARNING_NOT_SHOWN");
                                } else {
                                    C23061AwO c23061AwOA0Q2 = ECJ.A0Q(context, gPr.A07);
                                    c23061AwOA0Q2.A0M(2132032645);
                                    c23061AwOA0Q2.A0A(new GTc(4, context, fbUserSession, interfaceC36419HRz, gPr));
                                    c23061AwOA0Q2.A07(new GTO(10));
                                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L2 = c23061AwOA0Q2.A0L();
                                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = gPr.A01;
                                    if (dialogInterfaceC37358Hog2 != null) {
                                        dialogInterfaceC37358Hog2.dismiss();
                                        gPr.A01 = null;
                                    }
                                    gPr.A01 = dialogInterfaceC37358HogA0L2;
                                    dialogInterfaceC37358HogA0L2.show();
                                    ((C8p4) AbstractC93754aD.A0l(67089)).A03(((C191188zH) ((InterfaceC22288Aj8) AbstractC29061Hl.A04(context, fbUserSession, 65971))).A01, "ADD_NEW_PARTICIPANT_WARNING_SHOWN");
                                }
                            }
                        } else if (!((C113355Tl) C273418w.A0D(gPr.A05)).A06(threadSummary)) {
                        }
                    }
                }
                GPr.A00(context, fbUserSession, interfaceC36419HRz, gPr);
            } else if (iIntValue != zA0Q) {
                FbUserSession fbUserSession2 = gPr.A02;
                if (!(interfaceC36419HRz instanceof EYC)) {
                    throw C18N.A0k();
                }
                String str3 = ((EYC) interfaceC36419HRz).A06.A17;
                if (str3 != null) {
                    List listA07 = C24750yX.A07(str3);
                    Context context2 = gPr.A00;
                    C8JM c8jm = (C8JM) AbstractC29061Hl.A04(context2, fbUserSession2, 68187);
                    C40611px c40611px = (C40611px) AbstractC29061Hl.A04(context2, fbUserSession2, 66479);
                    C199969cq c199969cq = (C199969cq) C273418w.A0D(gPr.A06);
                    String strA09 = c40611px.A09();
                    if (strA09 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String strA02 = c8jm.A08.A02();
                    C24750yX.A0G(fbUserSession2, 0);
                    if (AbstractC18130li.A0Q(strA09)) {
                        new FJ2().setException(AnonymousClass001.A0L(AbstractC165597oP.A00(585)));
                    } else {
                        EZI ezi = new EZI(70);
                        ezi.A0A("meetup_uri", strA09);
                        ezi.A0B("invited_participant_ids", listA07);
                        if (strA02 != null) {
                            ezi.A0A("funnel_session_id", strA02);
                        }
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A01(ezi, "data");
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31274Eju.class, "InviteParticipantsToMeetupMutation", null, "data", "fbandroid", -1375019854, 192, 1255853998L, 1255853998L, false, zA0Q));
                        AbstractC272018e.A09(c199969cq.A00.A00.A00, 66026);
                        C2AA.A02(ECW.A01(new ECX(4), 35), ECI.A0p(C1O9.A02(fbUserSession2), c99824lLA02, 322006035685628L), C273418w.A0E(c199969cq.A01));
                    }
                    GPr.A02(fbUserSession2, interfaceC36419HRz, gPr, 3);
                } else {
                    continue;
                }
            } else {
                FbUserSession fbUserSession3 = gPr.A02;
                InterfaceC22288Aj8 interfaceC22288Aj82 = (InterfaceC22288Aj8) AbstractC29061Hl.A04(gPr.A00, fbUserSession3, 65971);
                C273418w.A0G(gPr.A04);
                String strA0Z2 = AbstractC10760Rg.A0Z("trigger_cancel_add_participant_scrim_", interfaceC36419HRz instanceof EYC ? "suggestion" : "unset");
                C24750yX.A0G(strA0Z2, 0);
                ((C191188zH) interfaceC22288Aj82).BfQ("SCRIM_CANCEL_ADD", ImmutableMap.m424of((Object) "trigger", (Object) strA0Z2));
                GPr.A01(fbUserSession3, interfaceC36419HRz, gPr);
                C273418w.A0G(gPr.A04);
                FXq fXq = (FXq) gPr.A0A.remove(C18O.A0g(GFZ.A00(fbUserSession3, interfaceC36419HRz)));
                if (fXq != null) {
                    CountDownTimer countDownTimer = fXq.A01;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    fXq.A01 = null;
                }
                GPr.A02(fbUserSession3, interfaceC36419HRz, gPr, zA0Q ? 1 : 0);
            }
        }
    }
}
