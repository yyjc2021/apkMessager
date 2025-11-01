package p000X;

import android.R;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.blocking.HideMontageDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.GSt */
/* loaded from: classes7.dex */
public final class C34445GSt {
    public Context A00;
    public FbUserSession A01;
    public HTL A02;
    public C273418w A03;
    public C273418w A04;
    public C30299EHe A05;
    public C113355Tl A06;
    public C135286Vy A07;
    public C33115FkE A08;
    public EnumC113335Tj A09;
    public FRXParams A0A;
    public GQ8 A0B;
    public G9W A0C;
    public GE3 A0D;
    public FeedbackReportFragment A0E;
    public C32883Fdx A0F;
    public ThreadKey A0G;
    public ThreadSummary A0H;
    public C57772iK A0I;
    public C4HN A0J;
    public C40321pS A0K;
    public C34447GSv A0L;
    public C33417FpI A0M;
    public GR6 A0N;
    public GBl A0O;
    public UserKey A0P;
    public String A0Q;

    public static EnumC113315Th A00(C34445GSt c34445GSt) {
        EnumC113315Th enumC113315Th = c34445GSt.A0A.A09;
        C24750yX.A0C(enumC113315Th);
        return enumC113315Th;
    }

    public static final void A01(C34445GSt c34445GSt) {
        FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        UserKey userKey = c34445GSt.A0P;
        if (userKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = feedbackReportFragment.A0U;
        if (str != null) {
            FbUserSession fbUserSession = c34445GSt.A01;
            C34215GCx c34215GCx = new C34215GCx(c34445GSt.A00, fbUserSession, c34445GSt.A0A, userKey.f3830id);
            ThreadKey threadKey = c34445GSt.A0G;
            String str2 = userKey.f3830id;
            C24750yX.A0C(str2);
            c34215GCx.A01(fbUserSession, new C35156GlW(feedbackReportFragment, 0), threadKey, str2, str);
            feedbackReportFragment.A1Y(FLF.A0I);
        }
    }

    public static final void A02(C34445GSt c34445GSt, FLF flf) {
        Message message;
        User user;
        String str;
        C62112rg c62112rgA0A;
        String str2;
        String str3;
        switch (flf.ordinal()) {
            case 5:
            case 6:
                FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
                if (feedbackReportFragment == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKey = c34445GSt.A0G;
                if ((threadKey.A1L() || threadKey.A1P() || ThreadKey.A0a(threadKey) || ThreadKey.A0b(threadKey) || threadKey.A11()) && c34445GSt.A0H != null) {
                    ImmutableList immutableList = feedbackReportFragment.A0R;
                    if (immutableList != null) {
                        ((GE3) C273418w.A0D(feedbackReportFragment.A0j)).A03("report_group_member_picker_shown");
                        GSC gsc = feedbackReportFragment.A0E;
                        if (gsc == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ArrayList arrayList = feedbackReportFragment.A0W;
                        C24750yX.A0G(arrayList, 1);
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        ImmutableList.m410of();
                        ImmutableList.m410of();
                        ImmutableList immutableListA04 = GSC.A04(gsc, immutableList);
                        C2N6.A07(immutableListA04, "members");
                        Integer num = C0RG.A0C;
                        HashSet hashSetA0m = ECJ.A0m(num, Property.SYMBOL_Z_ORDER_SOURCE, hashSetA0x, hashSetA0x);
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                        C2N6.A07(immutableListCopyOf, "reportedUserIds");
                        GroupMembersPage groupMembersPage = new GroupMembersPage(immutableListA04, immutableListCopyOf, null, num, null, hashSetA0m);
                        FRXPage fRXPage = new FRXPage(groupMembersPage.A00(), groupMembersPage.A04);
                        fRXPage.A06 = groupMembersPage;
                        FeedbackReportFragment.A0A(fRXPage, feedbackReportFragment);
                    }
                    C135286Vy c135286Vy = c34445GSt.A07;
                    FbUserSession fbUserSession = c34445GSt.A01;
                    EnumC113335Tj enumC113335Tj = c34445GSt.A09;
                    AbstractC93754aD.A1K(fbUserSession, enumC113335Tj);
                    c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_report_someone_in_group_tapped");
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    c62112rgA0A.A7f("thread_id", String.valueOf(AbstractC34432GRn.A00(threadKey)));
                    c62112rgA0A.A7f("thread_type", C135296Vz.A00(fbUserSession, enumC113335Tj, threadKey));
                    C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
                } else {
                    if (threadKey.A1Q()) {
                        ((GE3) C273418w.A0D(feedbackReportFragment.A0j)).A03("report_confirmation_shown");
                        GUS gusA00 = GUS.A00(feedbackReportFragment, 45);
                        GUS gusA002 = GUS.A00(feedbackReportFragment, 46);
                        ThreadKey threadKey2 = feedbackReportFragment.A0M;
                        if (threadKey2 != null) {
                            C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment, 100133);
                            Context contextRequireContext = feedbackReportFragment.requireContext();
                            MigColorScheme migColorScheme = c34203GCg.A03;
                            C24750yX.A0I(contextRequireContext, migColorScheme);
                            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                            boolean zA1Q = threadKey2.A1Q();
                            c23061AwO.A0M(zA1Q ? 2132026240 : 2132026238);
                            c23061AwO.A05(zA1Q ? 2132026239 : 2132026236);
                            c23061AwO.A0D(gusA00, 2132026237);
                            c23061AwO.A08(gusA002);
                            c23061AwO.A03();
                        }
                    } else {
                        if (threadKey.A12()) {
                            ThreadSummary threadSummary = c34445GSt.A0H;
                            if (threadSummary != null) {
                                C4GG c4ggA0m = ECI.A0m(threadSummary.A1B);
                                while (true) {
                                    if (c4ggA0m.hasNext()) {
                                        ParticipantInfo participantInfo = AbstractC93734aB.A0j(c4ggA0m).A05;
                                        String str4 = participantInfo.A0G.f3830id;
                                        if (str4 != null && !str4.equals(ECH.A0i(c34445GSt.A03).A17)) {
                                            str2 = participantInfo.A0D.A00;
                                            if (str2 == null) {
                                            }
                                        }
                                    }
                                }
                                str2 = "";
                            } else {
                                str2 = "";
                            }
                        } else {
                            str2 = "";
                            User user2 = feedbackReportFragment.A0Q;
                            if (user2 != null && (str3 = user2.A0a.displayName) != null) {
                                str2 = str3;
                            }
                        }
                        feedbackReportFragment.A1V(new GUR(flf, c34445GSt, 6), GUS.A00(c34445GSt, 38), str2, ThreadKey.A0a(ECI.A0O(c34445GSt.A0H)));
                    }
                    String str5 = c34445GSt.A0Q;
                    if (str5 == null) {
                        return;
                    }
                    C135286Vy c135286Vy2 = c34445GSt.A07;
                    FbUserSession fbUserSession2 = c34445GSt.A01;
                    EnumC113335Tj enumC113335Tj2 = c34445GSt.A09;
                    EnumC113315Th enumC113315ThA00 = A00(c34445GSt);
                    AbstractC93754aD.A1K(fbUserSession2, enumC113335Tj2);
                    c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_report_1_1_conversation_tapped");
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    AbstractC34432GRn.A03(c62112rgA0A, fbUserSession2, enumC113335Tj2, threadKey);
                    C135286Vy.A01(c62112rgA0A, fbUserSession2, c135286Vy2);
                    AbstractC34432GRn.A04(c62112rgA0A, fbUserSession2, threadKey, str5);
                    AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA00.serverEntryPoint);
                }
                c62112rgA0A.Beo();
                return;
            case 11:
                FeedbackReportFragment feedbackReportFragment2 = c34445GSt.A0E;
                if (feedbackReportFragment2 == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKey3 = c34445GSt.A0G;
                if (threadKey3.A1L() || threadKey3.A1P() || threadKey3.A18()) {
                    c34445GSt.A08();
                } else {
                    C273418w.A0G(c34445GSt.A04);
                    if (C18N.A1X(C1CO.A0A(c34445GSt.A01), 36313372963380336L)) {
                        FeedbackReportFragment feedbackReportFragment3 = c34445GSt.A0E;
                        String str6 = "";
                        if (feedbackReportFragment3 != null && (user = feedbackReportFragment3.A0Q) != null && (str = user.A0a.displayName) != null) {
                            str6 = str;
                        }
                        feedbackReportFragment2.A1V(GUS.A00(c34445GSt, 39), GUS.A00(c34445GSt, 40), str6, ThreadKey.A0a(ECI.A0O(c34445GSt.A0H)));
                    } else {
                        Context context = feedbackReportFragment2.getContext();
                        FRXParams fRXParams = feedbackReportFragment2.A0F;
                        if (context != null && fRXParams != null && fRXParams.A04 != null) {
                            ((GE3) C273418w.A0D(feedbackReportFragment2.A0j)).A03("report_confirmation_shown");
                            GUS gusA003 = GUS.A00(feedbackReportFragment2, 49);
                            GUS gusA004 = GUS.A00(feedbackReportFragment2, 48);
                            GUR gur = new GUR(fRXParams, feedbackReportFragment2, 13);
                            C34203GCg c34203GCg2 = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment2, 100133);
                            if (feedbackReportFragment2.A00 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            MigColorScheme migColorScheme2 = c34203GCg2.A03;
                            C24750yX.A0I(context, migColorScheme2);
                            C23061AwO c23061AwO2 = new C23061AwO(context, migColorScheme2);
                            c23061AwO2.A0M(2132032788);
                            c23061AwO2.A05(2132032785);
                            c23061AwO2.A0C(gusA003, 2132032787);
                            c23061AwO2.A0D(gur, R.string.cancel);
                            c23061AwO2.A0B(gusA004, 2132032786);
                            c23061AwO2.A03();
                        }
                    }
                }
                c34445GSt.A07.A08(c34445GSt.A01, c34445GSt.A09, threadKey3, A00(c34445GSt), c34445GSt.A0Q);
                return;
            case 18:
                A01(c34445GSt);
                return;
            case 21:
            case 22:
                FeedbackReportFragment feedbackReportFragment4 = c34445GSt.A0E;
                if (feedbackReportFragment4 == null) {
                    throw AnonymousClass001.A0O();
                }
                FRXParams fRXParams2 = c34445GSt.A0A;
                Message message2 = fRXParams2.A03;
                if (message2 == null || message2.A1f == null) {
                    C18960nH.A0G("AdditionalActionsComponentHandler", "Message to report is null or has null id on handleReportMessageFromLongPress");
                }
                Context context2 = feedbackReportFragment4.getContext();
                FRXParams fRXParams3 = feedbackReportFragment4.A0F;
                if (context2 != null && fRXParams3 != null && fRXParams3.A04 != null && (message = fRXParams3.A03) != null && message.A1f != null) {
                    ((GE3) C273418w.A0D(feedbackReportFragment4.A0j)).A03("report_confirmation_shown");
                    GUR gur2 = new GUR(flf, feedbackReportFragment4, 12);
                    GUR gur3 = new GUR(fRXParams3, feedbackReportFragment4, 11);
                    C34203GCg c34203GCg3 = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment4, 100133);
                    if (feedbackReportFragment4.A00 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MigColorScheme migColorScheme3 = c34203GCg3.A03;
                    C24750yX.A0I(context2, migColorScheme3);
                    C23061AwO c23061AwO3 = new C23061AwO(context2, migColorScheme3);
                    c23061AwO3.A0M(2132024917);
                    c23061AwO3.A05(2132024915);
                    c23061AwO3.A0D(gur3, R.string.cancel);
                    c23061AwO3.A0B(gur2, 2132024916);
                    c23061AwO3.A03();
                }
                C135286Vy c135286Vy3 = c34445GSt.A07;
                FbUserSession fbUserSession3 = c34445GSt.A01;
                ThreadKey threadKey4 = c34445GSt.A0G;
                EnumC113335Tj enumC113335Tj3 = c34445GSt.A09;
                String str7 = c34445GSt.A0Q;
                EnumC113315Th enumC113315Th = fRXParams2.A09;
                C24750yX.A0C(enumC113315Th);
                c135286Vy3.A08(fbUserSession3, enumC113335Tj3, threadKey4, enumC113315Th, str7);
                return;
            default:
                return;
        }
    }

    public static final void A03(C34445GSt c34445GSt, FLF flf) {
        ThreadSummary threadSummary;
        ImmutableList immutableList;
        long j;
        Long lA0c;
        String str;
        FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
        String str2 = null;
        if (feedbackReportFragment != null) {
            String str3 = feedbackReportFragment.A0U;
            ImmutableList immutableList2 = feedbackReportFragment.A0S;
            if (str3 == null || immutableList2 == null || (threadSummary = c34445GSt.A0H) == null || (immutableList = threadSummary.A1B) == null) {
                return;
            }
            ThreadKey threadKey = c34445GSt.A0G;
            long j2 = Long.parseLong(AbstractC93744aC.A0n(threadKey));
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (true) {
                if (!c4ggA0e.hasNext()) {
                    j = -1;
                    break;
                }
                String strA11 = ECI.A11(c4ggA0e);
                if (strA11 != null && !strA11.equals(ECH.A0i(c34445GSt.A03).A17)) {
                    j = Long.parseLong(strA11);
                    break;
                }
            }
            Message message = c34445GSt.A0A.A03;
            if (message == null || (str = message.A1f) == null) {
                lA0c = null;
                if (message != null) {
                }
                if (threadKey.A11() && str2 != null) {
                    j = Long.parseLong(str2);
                }
                GQ8 gq8 = c34445GSt.A0B;
                FbUserSession fbUserSession = c34445GSt.A01;
                String str4 = feedbackReportFragment.A0V;
                AbstractC22360AkL.A1B(c34445GSt.A04, fbUserSession);
                gq8.A02(fbUserSession, EDK.A01(flf, c34445GSt, 24), new C35646Gwv(20, j, c34445GSt, flf, feedbackReportFragment), immutableList2, lA0c, str3, str4, C18N.A08(C1CO.A08(), 36596351177854135L), j2, j);
            }
            lA0c = C18O.A0c(str);
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo != null) {
                str2 = participantInfo.A0G.f3830id;
            }
            if (threadKey.A11()) {
                j = Long.parseLong(str2);
            }
            GQ8 gq82 = c34445GSt.A0B;
            FbUserSession fbUserSession2 = c34445GSt.A01;
            String str42 = feedbackReportFragment.A0V;
            AbstractC22360AkL.A1B(c34445GSt.A04, fbUserSession2);
            gq82.A02(fbUserSession2, EDK.A01(flf, c34445GSt, 24), new C35646Gwv(20, j, c34445GSt, flf, feedbackReportFragment), immutableList2, lA0c, str3, str42, C18N.A08(C1CO.A08(), 36596351177854135L), j2, j);
        }
    }

    public static final void A04(C34445GSt c34445GSt, FLF flf, Throwable th) {
        FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
        if (feedbackReportFragment == null) {
            C18960nH.A0G("AdditionalActionsComponentHandler", "mFeedbackReportView is null on handleReportConversationFailure");
            return;
        }
        c34445GSt.A0D.A04("report_failed", th != null ? th.getMessage() : null);
        feedbackReportFragment.A1X(flf);
        feedbackReportFragment.A1Z(flf);
    }

    public static final void A05(C34445GSt c34445GSt, FLF flf, boolean z) {
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        String str;
        FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = feedbackReportFragment.A0U;
        if (str2 != null) {
            C35159GlZ c35159GlZ = new C35159GlZ(c34445GSt, flf);
            UserKey userKey = c34445GSt.A0P;
            String str3 = userKey != null ? userKey.f3830id : null;
            FRXParams fRXParams = c34445GSt.A0A;
            Message message = fRXParams.A03;
            ParticipantInfo participantInfo = message != null ? message.A0L : null;
            if (str3 == null && (participantInfo == null || (str3 = participantInfo.A0G.f3830id) == null)) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            GIU giuA0W = c34445GSt.A02.A0W(c34445GSt.A00, fRXParams, str3);
            if (message == null || (str = message.A1f) == null) {
                fbUserSession = c34445GSt.A01;
                threadKey = c34445GSt.A0G;
                C24750yX.A0I(fbUserSession, threadKey);
                C34084G3x c34084G3x = (C34084G3x) C273318u.A05(giuA0W.A00, 99581);
                c34084G3x.A04.add(new C35173Gln(fbUserSession, c35159GlZ, giuA0W, threadKey, str2));
                c34084G3x.A03.A0K(new GKV(C34084G3x.A00(c34084G3x, C2PZ.A00(threadKey))));
            } else {
                fbUserSession = c34445GSt.A01;
                threadKey = c34445GSt.A0G;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(message);
                ImmutableList immutableListA0y2 = AbstractC93734aB.A0y(str);
                C24750yX.A0I(fbUserSession, threadKey);
                GIU.A01(fbUserSession, c35159GlZ, giuA0W, threadKey, immutableListA0y2, str2, GIU.A00(immutableListA0y));
            }
            feedbackReportFragment.A1Y(flf);
            C135286Vy c135286Vy = c34445GSt.A07;
            if (!z) {
                EnumC113335Tj enumC113335Tj = c34445GSt.A09;
                EnumC113315Th enumC113315Th = fRXParams.A09;
                C24750yX.A0C(enumC113315Th);
                c135286Vy.A0B(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, str3, str3);
                return;
            }
            EnumC113335Tj enumC113335Tj2 = c34445GSt.A09;
            EnumC113315Th enumC113315Th2 = fRXParams.A09;
            C24750yX.A0C(enumC113315Th2);
            AbstractC93754aD.A1K(fbUserSession, enumC113335Tj2);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_submit_recent_messages_tapped");
            if (!c62112rgA0A.isSampled() || threadKey == null) {
                return;
            }
            C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
            AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj2, threadKey);
            C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th2, str3);
        }
    }

    public static final void A06(C34445GSt c34445GSt, User user) throws NumberFormatException {
        FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        feedbackReportFragment.A1c(user);
        C135286Vy c135286Vy = c34445GSt.A07;
        FbUserSession fbUserSession = c34445GSt.A01;
        ThreadKey threadKey = c34445GSt.A0G;
        EnumC113335Tj enumC113335Tj = c34445GSt.A09;
        String str = user.A17;
        EnumC113315Th enumC113315ThA00 = A00(c34445GSt);
        AbstractC93754aD.A1K(fbUserSession, enumC113335Tj);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1339));
        if (c62112rgA0A.isSampled() && threadKey != null && str != null) {
            c62112rgA0A.A7f("thread_type", C135296Vz.A00(fbUserSession, enumC113335Tj, threadKey));
            c62112rgA0A.A6X("other_user_id", AbstractC34432GRn.A01(threadKey, str));
            c62112rgA0A.A6X("thread_id", AbstractC34432GRn.A00(threadKey));
            c62112rgA0A.A5N("is_other_user_mo", C135286Vy.A00(fbUserSession, threadKey, str));
            C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
            AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA00.serverEntryPoint);
            c62112rgA0A.Beo();
        }
        C34447GSv c34447GSv = c34445GSt.A0L;
        C24750yX.A0C(str);
        FNA fna = FNA.A0C;
        ThreadSummary threadSummary = c34445GSt.A0H;
        c34447GSv.A0C(GR6.A01(threadSummary), threadKey, fna, c34445GSt.A0O.A01(fbUserSession, threadKey), threadSummary != null ? threadSummary.A1Y : null, str);
    }

    private final void A07(String str) {
        C24750yX.A0G(str, 0);
        FeedbackReportFragment feedbackReportFragment = this.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        HideMontageDialogFragment hideMontageDialogFragment = new HideMontageDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("other_user_name_key", str);
        hideMontageDialogFragment.setArguments(bundleA0G);
        hideMontageDialogFragment.A00 = feedbackReportFragment.A0r;
        hideMontageDialogFragment.A1R(AbstractC22355AkG.A0C(feedbackReportFragment));
    }

    public final void A08() {
        C32879Fdt c32879FdtA00;
        FeedbackReportFragment feedbackReportFragment = this.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        if (AbstractC272018e.A05(100167) == null) {
            C18960nH.A0G(C03T.A00(feedbackReportFragment.getClass()), "Trying to access select messages but SelectMessagesController is null");
        } else {
            FRXParams fRXParams = feedbackReportFragment.A0F;
            String str = feedbackReportFragment.A0U;
            if (fRXParams != null && str != null) {
                C34122G7y c34122G7y = feedbackReportFragment.A0t;
                Bundle bundleA0C = AbstractC22356AkH.A0C(c34122G7y, 3);
                bundleA0C.putParcelable("frx_params_key", fRXParams);
                bundleA0C.putString("prompt_token_id_key", str);
                if (feedbackReportFragment.mParentFragment == null) {
                    c32879FdtA00 = new C32879Fdt();
                    c32879FdtA00.A02 = -1;
                    c32879FdtA00.A01 = -1;
                    c32879FdtA00.A00 = -1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c32879FdtA00 = AbstractC33083Fjf.A00(feedbackReportFragment.requireParentFragment());
                }
                c32879FdtA00.A00(bundleA0C);
                SelectMessagesFragment selectMessagesFragment = new SelectMessagesFragment();
                selectMessagesFragment.setArguments(bundleA0C);
                selectMessagesFragment.A05 = c34122G7y;
                selectMessagesFragment.A0x(feedbackReportFragment.getChildFragmentManager(), C03T.A00(selectMessagesFragment.getClass()));
            }
        }
        C135286Vy c135286Vy = this.A07;
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A0G;
        EnumC113335Tj enumC113335Tj = this.A09;
        String str2 = this.A0Q;
        EnumC113315Th enumC113315ThA00 = A00(this);
        AbstractC93754aD.A1K(fbUserSession, enumC113335Tj);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_select_messages_launched");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
        AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315ThA00, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:401:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09(AdditionalAction additionalAction) {
        ThreadKey threadKey;
        String str;
        FeedbackReportFragment feedbackReportFragment;
        String str2;
        Uri uriA04;
        FbUserSession fbUserSession;
        ThreadKey threadKey2;
        String str3;
        EnumC113315Th enumC113315ThA00;
        C62112rg c62112rgA0A;
        String str4;
        FeedbackReportFragment feedbackReportFragment2;
        EnumC113315Th enumC113315ThA002;
        Boolean boolA00;
        String str5;
        C113355Tl c113355Tl;
        ThreadSummary threadSummary;
        C135286Vy c135286Vy;
        FbUserSession fbUserSession2;
        ThreadSummary threadSummary2;
        ThreadSummary threadSummary3;
        FLF flfA01 = additionalAction.A01();
        switch (flfA01.ordinal()) {
            case 1:
                FeedbackReportFragment feedbackReportFragment3 = this.A0E;
                if (feedbackReportFragment3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C40321pS c40321pS = this.A0K;
                fbUserSession = this.A01;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                threadKey2 = this.A0G;
                if (c40321pS.A0A(fbUserSession, threadKey2.A06)) {
                    ThreadSummary threadSummary4 = this.A0H;
                    EnumC28011By enumC28011By = threadSummary4 != null ? threadSummary4.A0c : null;
                    C4HN c4hn = this.A0J;
                    EnumC32452FKu enumC32452FKu = EnumC32452FKu.A04;
                    Integer num = C0RG.A0j;
                    if (c4hn.Bkv(fbUserSession, enumC28011By, threadKey2, FL9.A04, enumC32452FKu, num)) {
                        A0B(num);
                    }
                } else {
                    ThreadKey threadKey3 = feedbackReportFragment3.A0M;
                    if (threadKey3 != null) {
                        ((C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment3, 100133)).A02(AbstractC22355AkG.A0C(feedbackReportFragment3), threadKey3, EnumC32452FKu.A03, null, "FeedbackReportFragment");
                    }
                }
                C135286Vy c135286Vy2 = this.A07;
                EnumC113335Tj enumC113335Tj = this.A09;
                str3 = this.A0Q;
                enumC113315ThA00 = A00(this);
                c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(enumC113335Tj, 2), C18M.A00(1338));
                if (c62112rgA0A.isSampled()) {
                    AbstractC34432GRn.A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey2);
                    C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy2);
                    AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA00.serverEntryPoint);
                    AbstractC34432GRn.A04(c62112rgA0A, fbUserSession, threadKey2, str3);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 2:
                FeedbackReportFragment feedbackReportFragment4 = this.A0E;
                if (feedbackReportFragment4 == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadSummary threadSummary5 = feedbackReportFragment4.A0N;
                if (threadSummary5 != null) {
                    C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment4, 100133);
                    if (feedbackReportFragment4.A00 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    HP1 hp1 = feedbackReportFragment4.A0p;
                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(feedbackReportFragment4);
                    C24750yX.A0G(hp1, 2);
                    if (c34203GCg.A01 == null) {
                        MigColorScheme migColorScheme = c34203GCg.A03;
                        IgnoreMessagesDialogFragment ignoreMessagesDialogFragment = new IgnoreMessagesDialogFragment();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("arg_thread_key", threadSummary5.A0i);
                        bundleA0G.putInt("arg_entry_point", 16);
                        bundleA0G.putParcelable("arg_color_scheme", migColorScheme);
                        ignoreMessagesDialogFragment.setArguments(bundleA0G);
                        c34203GCg.A01 = ignoreMessagesDialogFragment;
                    }
                    UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                    long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(57147395);
                    C18O.A1I(userFlowLogger, "frx", jGenerateNewFlowId, false);
                    IgnoreMessagesDialogFragment ignoreMessagesDialogFragment2 = c34203GCg.A01;
                    if (ignoreMessagesDialogFragment2 != null) {
                        ignoreMessagesDialogFragment2.A01 = hp1;
                        ignoreMessagesDialogFragment2.A06 = false;
                        ignoreMessagesDialogFragment2.A1R(c0x0A0C, jGenerateNewFlowId);
                    }
                }
                C135286Vy c135286Vy3 = this.A07;
                FbUserSession fbUserSession3 = this.A01;
                ThreadKey threadKey4 = this.A0G;
                EnumC113335Tj enumC113335Tj2 = this.A09;
                String str6 = this.A0Q;
                EnumC113315Th enumC113315ThA003 = A00(this);
                AbstractC93754aD.A1K(fbUserSession3, enumC113335Tj2);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_ignore_tapped");
                if (!c62112rgA0A2.isSampled() || threadKey4 == null) {
                    return;
                }
                AbstractC34432GRn.A02(c62112rgA0A2, fbUserSession3, enumC113335Tj2, threadKey4);
                C135286Vy.A01(c62112rgA0A2, fbUserSession3, c135286Vy3);
                C135286Vy.A03(c62112rgA0A2, fbUserSession3, threadKey4, enumC113315ThA003, str6);
                return;
            case 3:
            case 4:
                FeedbackReportFragment feedbackReportFragment5 = this.A0E;
                if (feedbackReportFragment5 == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKey5 = this.A0G;
                if ((!threadKey5.A1L() && !threadKey5.A1P() && !threadKey5.A11() && !ThreadKey.A0a(threadKey5) && !ThreadKey.A0b(threadKey5)) || (threadSummary2 = this.A0H) == null || threadSummary2.A0l != null) {
                    if (this.A0P != null || (threadSummary3 = this.A0H) == null || threadSummary3.A0l == null) {
                        User user = feedbackReportFragment5.A0Q;
                        if (user != null) {
                            A06(this, user);
                            return;
                        }
                        return;
                    }
                    UserKey userKey = ECH.A0i(this.A03).A0n;
                    C35065Gjw c35065Gjw = new C35065Gjw(this, 3);
                    ThreadSummary threadSummary6 = this.A0H;
                    C30299EHe c30299EHe = this.A05;
                    C24750yX.A0F(userKey);
                    GF1.A01(c35065Gjw, c30299EHe, threadSummary6, userKey);
                    return;
                }
                ImmutableList immutableList = feedbackReportFragment5.A0R;
                if (immutableList != null) {
                    GSC gsc = feedbackReportFragment5.A0E;
                    if (gsc == null) {
                        throw AnonymousClass001.A0O();
                    }
                    FeedbackReportFragment.A0A(gsc.A07(immutableList), feedbackReportFragment5);
                }
                c135286Vy = this.A07;
                fbUserSession2 = this.A01;
                EnumC113335Tj enumC113335Tj3 = this.A09;
                enumC113315ThA002 = A00(this);
                AbstractC93754aD.A1K(fbUserSession2, enumC113335Tj3);
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_block_someone_in_group_tapped");
                if (c62112rgA0A.isSampled()) {
                    AbstractC34432GRn.A03(c62112rgA0A, fbUserSession2, enumC113335Tj3, threadKey5);
                    boolA00 = Boolean.valueOf(c135286Vy.A00.A01(fbUserSession2));
                    str5 = "is_viewer_mo";
                    c62112rgA0A.A5N(str5, boolA00);
                    AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA002.serverEntryPoint);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 5:
            case 6:
            case 11:
            case 18:
            case 21:
            case 22:
                FeedbackReportFragment feedbackReportFragment6 = this.A0E;
                if (feedbackReportFragment6 == null) {
                    throw AnonymousClass001.A0O();
                }
                FeedbackSubmissionResult feedbackSubmissionResult = feedbackReportFragment6.A0G;
                if (feedbackSubmissionResult != null) {
                    FRXReportConfirmationPrompt fRXReportConfirmationPrompt = feedbackSubmissionResult.A01;
                    if (fRXReportConfirmationPrompt == null) {
                        A02(this, flfA01);
                        return;
                    }
                    Context context = feedbackReportFragment6.getContext();
                    FRXParams fRXParams = feedbackReportFragment6.A0F;
                    if (context == null || fRXParams == null || (threadKey = fRXParams.A04) == null) {
                        return;
                    }
                    if (feedbackReportFragment6.A06 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FbUserSession fbUserSession4 = feedbackReportFragment6.A00;
                    if (fbUserSession4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    EnumC113335Tj enumC113335Tj4 = fRXParams.A00;
                    C24750yX.A0C(enumC113335Tj4);
                    EnumC113315Th enumC113315Th = fRXParams.A09;
                    C24750yX.A0C(enumC113315Th);
                    String strName = flfA01.name();
                    C62112rg c62112rgA0A3 = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_or_report_action_interstitial_displayed");
                    if (c62112rgA0A3.isSampled()) {
                        AbstractC34432GRn.A02(c62112rgA0A3, fbUserSession4, enumC113335Tj4, threadKey);
                        AbstractC93734aB.A1M(c62112rgA0A3, enumC113315Th.serverEntryPoint);
                        c62112rgA0A3.A7f("additional_action_type", strName);
                        c62112rgA0A3.Beo();
                    }
                    DialogC39082Ift dialogC39082Ift = feedbackReportFragment6.A02;
                    if (dialogC39082Ift != null && dialogC39082Ift.isShowing()) {
                        dialogC39082Ift.dismiss();
                    }
                    C34203GCg c34203GCg2 = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment6, 100133);
                    FbUserSession fbUserSession5 = feedbackReportFragment6.A00;
                    if (fbUserSession5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str7 = fRXReportConfirmationPrompt.A03;
                    C24750yX.A0C(str7);
                    String str8 = fRXReportConfirmationPrompt.A00;
                    C24750yX.A0C(str8);
                    String str9 = fRXReportConfirmationPrompt.A02;
                    C24750yX.A0C(str9);
                    String str10 = fRXReportConfirmationPrompt.A01;
                    C24750yX.A0C(str10);
                    EnumC34141dR enumC34141dR = EnumC34141dR.A0n;
                    Gv3 gv3 = new Gv3(6, flfA01, fRXParams, feedbackReportFragment6);
                    Gv2 gv2 = new Gv2(fRXParams, feedbackReportFragment6, 12);
                    C34836GgD c34836GgD = new C34836GgD(fRXParams, feedbackReportFragment6);
                    DialogC39082Ift dialogC39082Ift2 = new DialogC39082Ift(context, 0);
                    C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                    MigColorScheme migColorScheme2 = c34203GCg2.A03;
                    C35568GuV c35568GuV = new C35568GuV();
                    c35568GuV.A01 = gv2;
                    c35568GuV.A00 = dialogC39082Ift2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C35568GuV c35568GuV2 = new C35568GuV();
                    c35568GuV2.A01 = gv3;
                    c35568GuV2.A00 = dialogC39082Ift2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24750yX.A0G(migColorScheme2, 6);
                    C24765Bl4 c24765Bl4 = new C24765Bl4();
                    c24765Bl4.A00 = fbUserSession5;
                    c24765Bl4.A08 = str7;
                    c24765Bl4.A07 = str8;
                    c24765Bl4.A06 = str9;
                    c24765Bl4.A05 = str10;
                    c24765Bl4.A04 = migColorScheme2;
                    c24765Bl4.A01 = enumC34141dR;
                    c24765Bl4.A03 = c35568GuV2;
                    c24765Bl4.A02 = c35568GuV;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    dialogC39082Ift2.A0B(true);
                    dialogC39082Ift2.setCancelable(true);
                    dialogC39082Ift2.setCanceledOnTouchOutside(true);
                    dialogC39082Ift2.setContentView(LithoView.A03(c24765Bl4, c41681s6A0L));
                    dialogC39082Ift2.A06 = c34836GgD;
                    feedbackReportFragment6.A02 = dialogC39082Ift2;
                    dialogC39082Ift2.show();
                    return;
                }
                return;
            case 7:
            case 8:
                FeedbackReportFragment feedbackReportFragment7 = this.A0E;
                if (feedbackReportFragment7 == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadSummary threadSummary7 = this.A0H;
                if (threadSummary7 == null) {
                    return;
                }
                ThreadKey threadKey6 = this.A0G;
                boolean z = false;
                if (threadKey6.A1L() || threadKey6.A1P() || ThreadKey.A0a(threadKey6) || ThreadKey.A0b(threadKey6)) {
                    c113355Tl = this.A06;
                    if (c113355Tl.A07(threadSummary7)) {
                    }
                    threadSummary = feedbackReportFragment7.A0N;
                    if (threadSummary != null) {
                        throw AnonymousClass001.A0O();
                    }
                    ((C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment7, 100133)).A01(feedbackReportFragment7.requireContext(), GUS.A00(feedbackReportFragment7, 43), ECF.A1b(threadSummary), z);
                    c135286Vy = this.A07;
                    fbUserSession2 = this.A01;
                    EnumC113335Tj enumC113335Tj5 = this.A09;
                    enumC113315ThA002 = A00(this);
                    AbstractC93754aD.A1K(fbUserSession2, enumC113335Tj5);
                    c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_leave_group_tapped");
                    if (c62112rgA0A.isSampled()) {
                        AbstractC34432GRn.A02(c62112rgA0A, fbUserSession2, enumC113335Tj5, threadKey6);
                        boolA00 = Boolean.valueOf(c135286Vy.A00.A01(fbUserSession2));
                        str5 = "is_viewer_mo";
                        c62112rgA0A.A5N(str5, boolA00);
                        AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA002.serverEntryPoint);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                if (!threadKey6.A11()) {
                    return;
                } else {
                    c113355Tl = this.A06;
                }
                if (c113355Tl.A08(threadSummary7) && C2P5.A04(threadSummary7).size() > 1) {
                    z = true;
                }
                threadSummary = feedbackReportFragment7.A0N;
                if (threadSummary != null) {
                }
                break;
            case 9:
                if (this.A0P == null || (feedbackReportFragment2 = this.A0E) == null) {
                    A07("");
                    return;
                }
                User user2 = feedbackReportFragment2.A0Q;
                String strA03 = user2 != null ? user2.A0a.A03() : "";
                C24750yX.A0F(strA03);
                A07(strA03);
                C135286Vy c135286Vy4 = this.A07;
                FbUserSession fbUserSession6 = this.A01;
                ThreadKey threadKey7 = this.A0G;
                EnumC113335Tj enumC113335Tj6 = this.A09;
                String str11 = this.A0Q;
                enumC113315ThA002 = A00(this);
                AbstractC93754aD.A1K(fbUserSession6, enumC113335Tj6);
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_mute_story_tapped");
                if (!c62112rgA0A.isSampled() || threadKey7 == null || str11 == null) {
                    return;
                }
                AbstractC34432GRn.A03(c62112rgA0A, fbUserSession6, enumC113335Tj6, threadKey7);
                C135286Vy.A01(c62112rgA0A, fbUserSession6, c135286Vy4);
                c62112rgA0A.A6X("other_user_id", AbstractC34432GRn.A01(threadKey7, str11));
                boolA00 = C135286Vy.A00(fbUserSession6, threadKey7, str11);
                str5 = "is_other_user_mo";
                c62112rgA0A.A5N(str5, boolA00);
                AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA002.serverEntryPoint);
                c62112rgA0A.Beo();
                return;
            case 10:
                FeedbackReportFragment feedbackReportFragment8 = this.A0E;
                if (feedbackReportFragment8 == null) {
                    throw AnonymousClass001.A0O();
                }
                if (EnumC113335Tj.A0M == this.A0A.A00) {
                    str4 = additionalAction.A06;
                    if (str4 == null) {
                        return;
                    }
                } else {
                    str4 = "https://www.facebook.com/help/1156544111079919";
                }
                feedbackReportFragment8.A1e(str4);
                return;
            case 12:
                FeedbackReportFragment feedbackReportFragment9 = this.A0E;
                if (feedbackReportFragment9 == null) {
                    throw AnonymousClass001.A0O();
                }
                feedbackReportFragment9.A1e(AbstractC22351AkC.A00(551));
                C135286Vy c135286Vy5 = this.A07;
                fbUserSession = this.A01;
                threadKey2 = this.A0G;
                EnumC113335Tj enumC113335Tj7 = this.A09;
                str3 = this.A0Q;
                enumC113315ThA00 = A00(this);
                AbstractC93754aD.A1K(fbUserSession, enumC113335Tj7);
                c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_community_standards_tapped");
                if (!c62112rgA0A.isSampled() || threadKey2 == null) {
                    return;
                }
                AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj7, threadKey2);
                C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy5);
                AbstractC93734aB.A1M(c62112rgA0A, enumC113315ThA00.serverEntryPoint);
                AbstractC34432GRn.A04(c62112rgA0A, fbUserSession, threadKey2, str3);
                c62112rgA0A.Beo();
                return;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                str = additionalAction.A06;
                feedbackReportFragment = this.A0E;
                if (feedbackReportFragment == null) {
                    throw AnonymousClass001.A0O();
                }
                if (str == null) {
                    return;
                }
                feedbackReportFragment.A1e(str);
                return;
            case 19:
            case 20:
                String str12 = additionalAction.A06;
                if (str12 == null || str12.length() == 0) {
                    str2 = "Empty url passed to handleChatWithSomeone";
                } else {
                    try {
                        uriA04 = C0C4.A04(str12);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null) {
                        List<String> pathSegments = uriA04.getPathSegments();
                        if (!pathSegments.isEmpty()) {
                            Object objA0p = C18N.A0p(pathSegments);
                            C24750yX.A0C(objA0p);
                            long j = Long.parseLong((String) objA0p);
                            FeedbackReportFragment feedbackReportFragment10 = this.A0E;
                            if (feedbackReportFragment10 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            String strA0i = C18P.A0i();
                            C273418w.A0G(feedbackReportFragment10.A0g);
                            ThreadSummary threadSummary8 = feedbackReportFragment10.A0N;
                            if (threadSummary8 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ThreadKey threadKey8 = threadSummary8.A0i;
                            C24750yX.A0G(threadKey8, 2);
                            C271818c c271818cA00 = C271818c.A00(67132);
                            if (feedbackReportFragment10.A00 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ImmutableList immutableList2 = feedbackReportFragment10.A0S;
                            c271818cA00.get();
                            if (C18N.A1X(C1CO.A08(), 2342157885415891893L)) {
                                C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A00(), "ufix_support_resources_csom_event"), 218);
                                if (C0JZ.A00(c56332fOA0I)) {
                                    EU6 eu6 = new EU6();
                                    AbstractC22358AkJ.A16(eu6, threadKey8.A02);
                                    eu6.A03("is_fbid", true);
                                    EU4 eu4 = new EU4();
                                    eu4.A07("session_id", strA0i);
                                    eu4.A01(EnumC46650MKc.EXECUTION_DONE, AbstractC36434HSp.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                                    eu4.A01(EnumC32511FNn.SUPPORT_RESOURCES_CSOM, AbstractC93724aA.A00(149));
                                    eu4.A07(AbstractC36434HSp.A00(43), String.valueOf(threadKey8.A05));
                                    c56332fOA0I.A09(eu4, "core");
                                    EU5 eu5 = new EU5();
                                    AbstractC165607oQ.A1I(eu5, "event", 1);
                                    eu5.A02(eu6, "other_user");
                                    eu5.A06("thread_id", AbstractC165617oR.A0j(threadKey8));
                                    eu5.A01(AbstractC77253iK.A00(threadKey8), "thread_type");
                                    eu5.A01(MKR.FRX, "entry_point");
                                    eu5.A08("feedback_tags", immutableList2);
                                    eu5.A06("partner_id", Long.valueOf(j));
                                    c56332fOA0I.A09(eu5, "support_resources_csom");
                                    c56332fOA0I.Beo();
                                }
                            }
                            c271818cA00.get();
                            if (C18N.A1X(C1CO.A08(), 36314876202263478L)) {
                                C56332fO c56332fOA0I2 = ECF.A0I(C18O.A0A(AbstractC187008qz.A00(), "support_resources_csom_logs"), 216);
                                if (C0JZ.A00(c56332fOA0I2)) {
                                    c56332fOA0I2.A0B("actor_id", Long.valueOf(threadKey8.A02));
                                    c56332fOA0I2.A08(MKR.FRX, "entry_point");
                                    c56332fOA0I2.A00.A69(TraceFieldType.AdhocEventName, 1);
                                    c56332fOA0I2.A0C("partner_id", String.valueOf(j));
                                    c56332fOA0I2.A0C("problem_type_tags", immutableList2 == null ? null : AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList2));
                                    c56332fOA0I2.A0C("thread_id", C18O.A0g(threadKey8));
                                    c56332fOA0I2.A08(AbstractC77253iK.A00(threadKey8), "thread_type");
                                    c56332fOA0I2.A0B("user_id", Long.valueOf(threadKey8.A05));
                                    c56332fOA0I2.Beo();
                                }
                            }
                            C48255My7 c48255My7 = (C48255My7) C273418w.A0D(feedbackReportFragment10.A0h);
                            FbUserSession fbUserSession7 = feedbackReportFragment10.A00;
                            if (fbUserSession7 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Context context2 = feedbackReportFragment10.getContext();
                            if (context2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ThreadSummary threadSummary9 = feedbackReportFragment10.A0N;
                            ImmutableList immutableList3 = feedbackReportFragment10.A0S;
                            if (immutableList3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c48255My7.A00(context2, fbUserSession7, threadSummary9, immutableList3, C0RG.A00, strA0i, j);
                            return;
                        }
                        str2 = "Empty pathSegments passed to handleChatWithSomeone";
                    } else {
                        str2 = "Invalid url passed to handleChatWithSomeone";
                    }
                }
                C18960nH.A0E("AdditionalActionsComponentHandler", str2);
                return;
            case 23:
                str = additionalAction.A06;
                if (str == null || (feedbackReportFragment = this.A0E) == null || str.length() <= 0) {
                    return;
                }
                feedbackReportFragment.A1e(str);
                return;
            case 24:
                FeedbackReportFragment feedbackReportFragment11 = this.A0E;
                if (feedbackReportFragment11 == null) {
                    throw AnonymousClass001.A0O();
                }
                C271918d c271918dA0J = AbstractC22352AkD.A0J(feedbackReportFragment11.requireContext(), 65790);
                C271918d c271918dA00 = C271918d.A00(68277);
                User user3 = feedbackReportFragment11.A0Q;
                if (user3 != null) {
                    c271918dA00.get();
                    FbUserSession fbUserSession8 = feedbackReportFragment11.A00;
                    if (fbUserSession8 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (C5UL.A00(fbUserSession8, user3.A0n)) {
                        return;
                    }
                    ContextualProfileLoggingData contextualProfileLoggingDataA0g = ECG.A0g(feedbackReportFragment11.A0M, RegularImmutableMap.A03, "thread_setting_view_profile", "button");
                    C8VI c8vi = (C8VI) c271918dA0J.get();
                    FbUserSession fbUserSession9 = feedbackReportFragment11.A00;
                    if (fbUserSession9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c8vi.A03(feedbackReportFragment11.getContext(), feedbackReportFragment11.getChildFragmentManager(), fbUserSession9, feedbackReportFragment11.A0M, user3, contextualProfileLoggingDataA0g);
                    return;
                }
                return;
            default:
                throw AnonymousClass001.A0L("Invalid action type");
        }
    }

    public final void A0A(FLF flf) {
        ThreadKey threadKey;
        String str;
        this.A0D.A03("report_started");
        this.A0C.A00(this.A01);
        ThreadKey threadKey2 = this.A0G;
        if (threadKey2.A15()) {
            A03(this, flf);
            return;
        }
        if (ThreadKey.A0k(threadKey2)) {
            A05(this, flf, false);
            return;
        }
        FeedbackReportFragment feedbackReportFragment = this.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        UserKey userKey = this.A0P;
        if (userKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = feedbackReportFragment.A0U;
        if (str2 != null) {
            C35155GlV c35155GlV = new C35155GlV(this, flf);
            FbUserSession fbUserSession = this.A01;
            Context context = this.A00;
            String str3 = userKey.f3830id;
            FRXParams fRXParams = this.A0A;
            C34215GCx c34215GCx = new C34215GCx(context, fbUserSession, fRXParams, str3);
            Message message = fRXParams.A03;
            if (message == null || (str = message.A1f) == null) {
                threadKey = this.A0G;
                String str4 = userKey.f3830id;
                C24750yX.A0C(str4);
                c34215GCx.A01(fbUserSession, c35155GlV, threadKey, str4, str2);
            } else {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                GDX gdx = new GDX(FLV.A03, ImmutableList.m411of((Object) str), ImmutableList.m411of((Object) str), "", AbstractC93764aE.A0e("evidenceType", hashSetA0x, hashSetA0x));
                threadKey = this.A0G;
                c34215GCx.A00(fbUserSession, c35155GlV, gdx, threadKey, userKey.f3830id, str2);
            }
            feedbackReportFragment.A1Y(flf);
            C135286Vy c135286Vy = this.A07;
            String str5 = userKey.f3830id;
            EnumC113335Tj enumC113335Tj = this.A09;
            EnumC113315Th enumC113315Th = fRXParams.A09;
            C24750yX.A0C(enumC113315Th);
            c135286Vy.A0B(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, str5, str5);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x0031. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0036 A[PHI: r1
      0x0036: PHI (r1v15 java.lang.String) = (r1v10 java.lang.String), (r1v11 java.lang.String), (r1v13 java.lang.String), (r1v16 java.lang.String) binds: [B:104:0x00d9, B:103:0x00d5, B:110:0x00f6, B:73:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0B(Integer num) {
        FRXPage fRXPageA06;
        AdditionalActionsPage additionalActionsPage;
        TimeUnit timeUnit;
        String strValueOf;
        FeedbackReportFragment feedbackReportFragment = this.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        C135286Vy c135286Vy = this.A07;
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A0G;
        EnumC113335Tj enumC113335Tj = this.A09;
        String str = this.A0Q;
        EnumC113315Th enumC113315ThA00 = A00(this);
        AbstractC93754aD.A1L(fbUserSession, enumC113335Tj);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1337));
        if (c62112rgA0A.isSampled() && threadKey != null) {
            long j = 1;
            switch (num.intValue()) {
                case 0:
                    timeUnit = TimeUnit.MINUTES;
                    j = 15;
                    strValueOf = String.valueOf(timeUnit.toSeconds(j));
                    if (strValueOf != null) {
                        if (strValueOf.length() != 0) {
                            c62112rgA0A.A7f(C18M.A00(508), strValueOf);
                            AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
                            C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
                            C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315ThA00, str);
                            break;
                        }
                    }
                    break;
                case 1:
                    timeUnit = TimeUnit.HOURS;
                    strValueOf = String.valueOf(timeUnit.toSeconds(j));
                    if (strValueOf != null) {
                    }
                    break;
                case 2:
                    timeUnit = TimeUnit.HOURS;
                    j = 8;
                    strValueOf = String.valueOf(timeUnit.toSeconds(j));
                    if (strValueOf != null) {
                    }
                    break;
                case 3:
                    timeUnit = TimeUnit.HOURS;
                    j = 24;
                    strValueOf = String.valueOf(timeUnit.toSeconds(j));
                    if (strValueOf != null) {
                    }
                    break;
                case 4:
                    strValueOf = "until_alarm";
                    if (strValueOf.length() != 0) {
                    }
                    break;
                case 5:
                    strValueOf = "forever";
                    if (strValueOf.length() != 0) {
                    }
                    break;
                case 6:
                    timeUnit = TimeUnit.DAYS;
                    strValueOf = String.valueOf(timeUnit.toSeconds(j));
                    if (strValueOf != null) {
                    }
                    break;
                case 7:
                    timeUnit = TimeUnit.DAYS;
                    j = 7;
                    strValueOf = String.valueOf(timeUnit.toSeconds(j));
                    if (strValueOf != null) {
                    }
                    break;
                default:
                    strValueOf = "one_month";
                    if (strValueOf.length() != 0) {
                    }
                    break;
            }
        }
        if (this.A0K.A0B(fbUserSession, threadKey)) {
            return;
        }
        C32883Fdx c32883Fdx = this.A0F;
        C24750yX.A0G(threadKey, 1);
        C40321pS c40321pS = c32883Fdx.A01;
        if (c40321pS.A0B(fbUserSession, threadKey)) {
            return;
        }
        String string = c40321pS.A0A(fbUserSession, threadKey.A06) ? c32883Fdx.A02.getString(2132026201) : c40321pS.A06(c40321pS.A02(threadKey));
        if (string == null || (fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment)) == null || (additionalActionsPage = fRXPageA06.A01) == null) {
            return;
        }
        GSC gsc = feedbackReportFragment.A0E;
        if (gsc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (feedbackReportFragment.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList = additionalActionsPage.A01;
        C24750yX.A0C(immutableList);
        C273418w.A0G(gsc.A03);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            AdditionalAction additionalAction = (AdditionalAction) c4ggA0e.next();
            if (additionalAction.A01() == FLF.A0C) {
                GL8 gl8 = new GL8(additionalAction);
                gl8.A02 = string;
                gl8.A09 = false;
                additionalAction = new AdditionalAction(gl8);
            }
            builderA0x.add((Object) additionalAction);
        }
        FeedbackReportFragment.A0B(GSC.A00(additionalActionsPage, C1C4.A01(builderA0x)), feedbackReportFragment);
    }
}
