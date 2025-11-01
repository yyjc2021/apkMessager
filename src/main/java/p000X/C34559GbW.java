package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.cutover.plugins.bottomsheet.CutoverEducationInterstitialBottomSheetFragment;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.messaging.profile.ProfilePopoverFragment;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.publicchats.plugins.logging.threadsettingslifecycle.ChannelsThreadSettingsLoggerImplementation;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.GbW */
/* loaded from: classes7.dex */
public final class C34559GbW implements Observer {

    /* renamed from: $t */
    public final int f1816$t;
    public final Object A00;
    public final Object A01;

    public C34559GbW(Object obj, Object obj2, int i) {
        this.f1816$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:341:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0361  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Resources.NotFoundException {
        String str;
        LithoView lithoView;
        C1GB c1gbA1c;
        LithoView lithoView2;
        C1GB c1gb;
        Context context;
        boolean z;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        C1083656w c1083656wA0c;
        String string;
        GS6 gs6;
        C0X0 c0x0;
        InterfaceC36337HOm c35036GjT;
        C113355Tl c113355Tl;
        DAX dax;
        ThreadSummary threadSummary;
        ThreadSummary threadSummary2;
        switch (this.f1816$t) {
            case 0:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    H6H h6h = (H6H) this.A01;
                    C273418w c273418w = (C273418w) this.A00;
                    if (threadSummaryA0j.A2L) {
                        C0M4 c0m4 = c273418w.A00;
                        C64I c64i = (C64I) c0m4.get();
                        C28061Ce c28061Ce = C64I.A01;
                        if (C273418w.A0B(c64i.A00).BRj(c28061Ce)) {
                            return;
                        }
                        Context context2 = h6h.A00;
                        C24750yX.A0K(context2, AbstractC165597oP.A00(40));
                        C0X0 c0x0BH4 = ((FragmentActivity) context2).BH4();
                        C24750yX.A0C(c0x0BH4);
                        new CutoverEducationInterstitialBottomSheetFragment().A0x(c0x0BH4, "ThreadViewFirstEntry");
                        C18P.A14(((C64I) c0m4.get()).A00.A00, c28061Ce, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((LiveData) this.A00).removeObserver(this);
                AbstractC22352AkD.A1V(this.A01, obj);
                return;
            case 2:
                G4Q g4q = (G4Q) obj;
                C24750yX.A0G(g4q, 0);
                EVc eVc = (EVc) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                if (eVc.A02 != null && !g4q.equals(G4Q.A05)) {
                    G24 g24 = new G24(fbUserSession, eVc, g4q);
                    LithoView lithoView3 = eVc.A02;
                    C24750yX.A0F(lithoView3);
                    C41681s6 c41681s6 = lithoView3.A0A;
                    LithoView lithoView4 = eVc.A02;
                    C24750yX.A0F(lithoView4);
                    MigColorScheme migColorScheme = g4q.A01;
                    if (migColorScheme == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    G25 g25 = (G25) C273418w.A0D(eVc.A06);
                    ImmutableList immutableList = g4q.A02;
                    ThreadSummary threadSummary3 = g4q.A00;
                    Integer num = g4q.A03;
                    C24750yX.A0G(immutableList, 1);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        ThreadParticipant threadParticipant = (ThreadParticipant) c4ggA0e.next();
                        if (threadSummary3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Integer num2 = C0RG.A00;
                        C24750yX.A0F(threadParticipant);
                        String strA02 = threadSummary3.BIp().A00.A02(g25.A01, C2NN.A00(threadParticipant).f3830id);
                        String strA01 = C2NN.A01(threadParticipant);
                        if (num == num2) {
                            c1083656wA0c = AbstractC22352AkD.A0c();
                            if (strA02 == null || strA02.length() == 0) {
                                c1083656wA0c.A08(g25.A00.getResources().getString(2132027586));
                                c1083656wA0c.A01();
                            } else {
                                c1083656wA0c.A08(AbstractC165627oS.A0y(g25.A02).BjF(C2IH.A06.textSizeSp, strA02));
                            }
                            c1083656wA0c.A07(strA01);
                            ECJ.A1A(c1083656wA0c, migColorScheme, C2NN.A00(threadParticipant), C1C7.A05(fbUserSession, 16670));
                            c1083656wA0c.A05(migColorScheme);
                            Gv2.A00(c1083656wA0c, g24, threadParticipant, 7);
                        } else {
                            boolean zAreEqual = C24750yX.areEqual(C2NN.A00(threadParticipant), ECF.A1B());
                            c1083656wA0c = AbstractC22352AkD.A0c();
                            if (strA02 == null || strA02.length() == 0) {
                                if (zAreEqual) {
                                    string = g25.A00.getResources().getString(2132027586);
                                } else {
                                    if (strA01 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    string = strA01;
                                }
                                c1083656wA0c.A08(string);
                                if (!zAreEqual) {
                                    strA01 = null;
                                }
                                c1083656wA0c.A07(strA01);
                                c1083656wA0c.A01();
                            } else {
                                c1083656wA0c.A08(AbstractC165627oS.A0y(g25.A02).BjF(C2IH.A06.textSizeSp, strA02));
                                c1083656wA0c.A07(strA01);
                            }
                            c1083656wA0c.A04 = zAreEqual ? new Gv2(g24, threadParticipant, 8) : null;
                            ECJ.A1A(c1083656wA0c, migColorScheme, C2NN.A00(threadParticipant), C1C7.A05(fbUserSession, 16670));
                            c1083656wA0c.A05(migColorScheme);
                        }
                        AbstractC22358AkJ.A1N(c1083656wA0c, builderA0x);
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                    if (threadSummary3 == null || (groupThreadDataAqk = threadSummary3.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null) {
                        z = false;
                        GwU gwUA00 = GwU.A00(eVc, 10);
                        C31912Eve c31912Eve = new C31912Eve();
                        c31912Eve.A00 = fbUserSession;
                        c31912Eve.A03 = immutableListA01;
                        c31912Eve.A01 = migColorScheme;
                        c31912Eve.A04 = z;
                        c31912Eve.A02 = gwUA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ECI.A1N(c31912Eve, c41681s6, lithoView4);
                    } else {
                        z = true;
                        if (!joinableInfo.A06) {
                        }
                        GwU gwUA002 = GwU.A00(eVc, 10);
                        C31912Eve c31912Eve2 = new C31912Eve();
                        c31912Eve2.A00 = fbUserSession;
                        c31912Eve2.A03 = immutableListA01;
                        c31912Eve2.A01 = migColorScheme;
                        c31912Eve2.A04 = z;
                        c31912Eve2.A02 = gwUA002;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ECI.A1N(c31912Eve2, c41681s6, lithoView4);
                    }
                }
                if (g4q.A04 != C0RG.A0C || (context = eVc.getContext()) == null) {
                    return;
                }
                AbstractC272018e.A05(68401);
                MigColorScheme migColorScheme2 = g4q.A01;
                if (migColorScheme2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme2);
                c23061AwO.A0M(2132027091);
                c23061AwO.A05(2132027090);
                c23061AwO.A0C(null, 2132021612);
                AbstractC22355AkG.A17(c23061AwO);
                return;
            case 3:
                ThreadSummary threadSummaryA0j2 = AbstractC22358AkJ.A0j(obj);
                String strA00 = AbstractC165597oP.A00(372);
                if (threadSummaryA0j2 == null) {
                    C18960nH.A0E(strA00, "threadSummary retrieved is null");
                    return;
                }
                LiveData liveData = (LiveData) this.A00;
                Function1 function1 = (Function1) this.A01;
                liveData.removeObserver(this);
                function1.invoke(threadSummaryA0j2);
                return;
            case 4:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadSummary threadSummary4 = threadSummaryDataModel.A00;
                if (threadSummary4 != null) {
                    LiveData liveData2 = (LiveData) this.A00;
                    ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler = (ThreadSettingsLeaveGroupClickHandler) this.A01;
                    liveData2.removeObserver(this);
                    FbUserSession fbUserSession2 = threadSettingsLeaveGroupClickHandler.A02;
                    boolean zA0D = ECH.A0Q(threadSettingsLeaveGroupClickHandler.A06).A0D(threadSummary4);
                    GS6 gs62 = (GS6) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A05);
                    Context context3 = threadSettingsLeaveGroupClickHandler.A00;
                    if (gs62.A05(fbUserSession2, threadSummary4) && ((C27618Cyj) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A07)).A02(fbUserSession2, threadSummary4.A06)) {
                        GS6.A01(context3, threadSettingsLeaveGroupClickHandler.A01, fbUserSession2, new C35037GjU(threadSettingsLeaveGroupClickHandler, threadSummary4, 0), (GS6) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A05), threadSummary4, threadSettingsLeaveGroupClickHandler.A0B);
                        return;
                    }
                    if (!zA0D) {
                        if (threadSummary4.A0i.A17()) {
                            gs6 = (GS6) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A05);
                            c0x0 = threadSettingsLeaveGroupClickHandler.A01;
                            c35036GjT = new C35037GjU(threadSettingsLeaveGroupClickHandler, threadSummary4, 1);
                        } else if (C2TH.A07(threadSummary4)) {
                            gs6 = (GS6) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A05);
                            c0x0 = threadSettingsLeaveGroupClickHandler.A01;
                            c35036GjT = new C35036GjT(threadSettingsLeaveGroupClickHandler, 1);
                        }
                        GS6.A00(context3, c0x0, fbUserSession2, c35036GjT, gs6, null, threadSummary4, "thread_settings");
                        return;
                    }
                    ((C34678GdW) C273418w.A0D(threadSettingsLeaveGroupClickHandler.A04)).A02(threadSettingsLeaveGroupClickHandler.A01, fbUserSession2, new C35145GlK(threadSummary4, threadSettingsLeaveGroupClickHandler, 0), threadSummary4, new C35538Gu1(threadSettingsLeaveGroupClickHandler, 1));
                    return;
                }
                return;
            case 5:
                EWI ewi = (EWI) this.A00;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                ThreadSummary threadSummary5 = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary5 != null) {
                    if (ewi.A0B.A17() && ewi.A0C == null && (dax = ewi.A06) != null) {
                        dax.A04(fbUserSession3, threadSummary5);
                    }
                    ewi.A0C = threadSummary5;
                    FbUserSession fbUserSession4 = ewi.A01;
                    AnonymousClass066.A00(fbUserSession4);
                    Preconditions.checkNotNull(ewi.A0C);
                    boolean z2 = false;
                    ewi.A0J = ewi.A0B.A17() || ((c113355Tl = ewi.A07) != null && c113355Tl.A07(ewi.A0C) && ewi.A07.A09(ewi.A0C));
                    ThreadSummary threadSummary6 = ewi.A0C;
                    boolean z3 = false;
                    if (threadSummary6 != null && threadSummary6.A0i.A17()) {
                        FbUserSession fbUserSession5 = ewi.A01;
                        Preconditions.checkNotNull(fbUserSession5);
                        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession5).A02);
                        FbUserSession fbUserSession6 = ewi.A01;
                        Preconditions.checkNotNull(fbUserSession6);
                        C1C7.A04(fbUserSession6, 16774);
                        ThreadParticipant threadParticipantA04 = C2NJ.A04(threadSummary6, userKeyA0a);
                        if (threadParticipantA04 != null && (threadParticipantA04.A0F || threadParticipantA04.A0G)) {
                            z3 = true;
                        }
                    }
                    ewi.A0I = z3;
                    if (ewi.A0J) {
                        if (ewi.A0C.A0U == EnumC52332Tp.A01) {
                            AnonymousClass066.A00(ewi.A01);
                            if (!C18N.A1X(C1CO.A08(), 2342155244011524795L)) {
                                z2 = true;
                            }
                        }
                    }
                    ewi.A0K = z2;
                    if (ewi.A0B.A17()) {
                        ewi.A0K = ewi.A0I;
                    }
                    C18N.A14(ewi.A0N).execute(new RunnableC35977H9x(ewi));
                    Preconditions.checkNotNull(ewi.A0C);
                    C0M4 c0m42 = ewi.A0Q;
                    ((C32901FeO) c0m42.get()).A02 = new C33775FvW(ewi);
                    C49Y c49y = ewi.A03;
                    Preconditions.checkNotNull(c49y);
                    C1Dq c1Dq = new C1Dq((C4DX) c49y);
                    c1Dq.A05(new C59164TjS(ewi, 5), C18M.A00(9));
                    if (ewi.A0D != null && C2TH.A08(ewi.A0C)) {
                        Long lA12 = AbstractC165607oQ.A12(ewi.A0C.A0i);
                        C24750yX.A0G(fbUserSession4, 0);
                        C30185ECc.A04(fbUserSession4, lA12, 68, 12, 8);
                    }
                    if (ECJ.A1T(ewi)) {
                        C0M4 c0m43 = ewi.A04;
                        if (c0m43 != null) {
                            ((C23K) c0m43.get()).A00(ewi.A0V);
                            EWI.A05(ewi);
                        }
                    } else {
                        ((C32901FeO) c0m42.get()).A00(fbUserSession4, EWI.A01(ewi.A0C.Aqk().A06.A02.A00));
                    }
                    C28301Dr c28301DrA0N = AbstractC93734aB.A0N(c1Dq, new EG5(fbUserSession4, ewi, 2), C18M.A00(10));
                    ewi.A02 = c28301DrA0N;
                    c28301DrA0N.Cm1();
                    return;
                }
                return;
            case 6:
                boolean zA1U = AnonymousClass001.A1U(obj);
                DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this.A01;
                C34820Gfu c34820Gfu = deleteThreadDialogFragment.A02;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                    if (zA1U) {
                        DeleteThreadDialogFragment.A08(deleteThreadDialogFragment);
                        C34018G0j c34018G0j = (C34018G0j) C273418w.A0D(deleteThreadDialogFragment.A0I);
                        if (deleteThreadDialogFragment.A00 == null) {
                            str = "fbUserSession";
                        } else {
                            Context context4 = deleteThreadDialogFragment.A0F;
                            ImmutableList immutableList2 = deleteThreadDialogFragment.A08;
                            if (immutableList2 == null) {
                                str = "threadKeys";
                            } else {
                                ThreadKey threadKey = (ThreadKey) C18N.A0p(immutableList2);
                                String str2 = deleteThreadDialogFragment.A09;
                                String str3 = deleteThreadDialogFragment.A0B;
                                HashMap mapA0w = AnonymousClass001.A0w();
                                if (context4 != null && threadKey != null) {
                                    mapA0w.put("thread_id", C18O.A0g(threadKey));
                                    mapA0w.put("community_id", String.valueOf(str2));
                                    mapA0w.put("group_id", String.valueOf(str3));
                                    if (threadKey.A17()) {
                                        C21L c21l = (C21L) C273418w.A0D(c34018G0j.A00);
                                        KH0 kh0 = (KH0) C273418w.A0D(c34018G0j.A01);
                                        C32650FTk c32650FTk = new C32650FTk();
                                        c32650FTk.A00 = mapA0w;
                                        c21l.A01(context4, c32650FTk, kh0, "955491945591036");
                                    }
                                }
                            }
                        }
                    } else {
                        InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
                        if (interfaceC36376HQb != null) {
                            interfaceC36376HQb.Bzo();
                        }
                    }
                    ((LiveData) this.A00).removeObserver(this);
                    return;
                }
                str = "dialogBasedProgressIndicator";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                EVP evp = (EVP) this.A00;
                LiveData liveData3 = (LiveData) this.A01;
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                HR1 hr1 = evp.A00;
                if (hr1 != null) {
                    hr1.C5x(threadSummaryDataModel2.A00);
                }
                liveData3.removeObservers(evp);
                return;
            case 8:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                ThreadSummary threadSummary7 = threadSummaryDataModel3 != null ? threadSummaryDataModel3.A00 : null;
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                c30607EVz.A0O.A05(threadSummary7);
                c30607EVz.A0O.A04(threadSummary7);
                ECF.A0f(c30607EVz.A0E).A04(threadSummary7);
                return;
            case 9:
                ThreadSummaryDataModel threadSummaryDataModel4 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel4, 0);
                ((Bundle) this.A00).putParcelable("profile_ts_data_model_params", threadSummaryDataModel4.A00);
                ProfileBottomSheetFragment profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A01;
                profileBottomSheetFragment.A04 = true;
                LithoView lithoViewA1d = profileBottomSheetFragment.A1d();
                C41681s6 c41681s62 = profileBottomSheetFragment.A1d().A0A;
                C24750yX.A0C(c41681s62);
                c1gbA1c = profileBottomSheetFragment.A1c(c41681s62);
                lithoView = lithoViewA1d;
                lithoView.A11(c1gbA1c);
                return;
            case 10:
                ThreadSummaryDataModel threadSummaryDataModel5 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel5, 0);
                ((Bundle) this.A00).putParcelable("profile_ts_data_model_params", threadSummaryDataModel5.A00);
                ((ProfilePopoverFragment) this.A01).A1T();
                return;
            case 11:
                ThreadSummaryDataModel threadSummaryDataModel6 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel6, 0);
                ThreadSummary threadSummary8 = threadSummaryDataModel6.A00;
                if (threadSummary8 != null) {
                    ChannelsThreadSettingsLoggerImplementation channelsThreadSettingsLoggerImplementation = (ChannelsThreadSettingsLoggerImplementation) this.A01;
                    FbUserSession fbUserSession7 = channelsThreadSettingsLoggerImplementation.A01;
                    if (C2TH.A08(threadSummary8)) {
                        C273418w.A0G(channelsThreadSettingsLoggerImplementation.A03);
                        Long lA122 = AbstractC165607oQ.A12(channelsThreadSettingsLoggerImplementation.A05);
                        C24750yX.A0G(fbUserSession7, 0);
                        C30185ECc.A04(fbUserSession7, lA122, 61, 12, 12);
                    } else if (C2TH.A07(threadSummary8)) {
                        C118315hS c118315hS = (C118315hS) C273418w.A0D(channelsThreadSettingsLoggerImplementation.A02);
                        long j = channelsThreadSettingsLoggerImplementation.A05.A04;
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c118315hS.A00), "messenger_discoverable_broadcast_chats_client_events");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A0I("action_name");
                            C62112rg.A07(c62112rgA0A, TraceFieldType.AdhocEventName, 13);
                            c62112rgA0A.A5q(CO7.A0a, "surface_name");
                            c62112rgA0A.A0I("parent_surface_name");
                            C62112rg.A07(c62112rgA0A, "source_name", 16);
                            c62112rgA0A.A6X("thread_id", Long.valueOf(j));
                            c62112rgA0A.Beo();
                        }
                    }
                }
                ((LiveData) this.A00).removeObserver(this);
                return;
            case 12:
                C31774Et9 c31774Et9 = (C31774Et9) obj;
                C24750yX.A0G(c31774Et9, 0);
                boolean z4 = c31774Et9.A0C;
                LobbyRootView lobbyRootView = (LobbyRootView) this.A01;
                if (!z4) {
                    LithoView lithoView5 = lobbyRootView.A00;
                    F3D f3d = (F3D) this.A00;
                    C273418w.A0G(lobbyRootView.A0H);
                    C24750yX.A0C(lithoView5.A0A);
                    C273418w.A0G(lobbyRootView.A0R);
                    C34175GAv c34175GAv = new C34175GAv(c31774Et9, f3d, lobbyRootView, Boolean.valueOf(c31774Et9.A0C), c31774Et9.BBC());
                    GwI gwI = new GwI(f3d, lobbyRootView, 7);
                    GaD gaD = new GaD(18, c31774Et9, f3d, lobbyRootView);
                    Gw6 gw6 = new Gw6(4, f3d, lobbyRootView, c31774Et9);
                    Gw6 gw62 = new Gw6(5, f3d, lobbyRootView, c31774Et9);
                    Gw4 gw4A00 = LobbyRootView.A00(lobbyRootView, c31774Et9.Awi(), c31774Et9.Awg());
                    Gw3 gw3 = new Gw3(lobbyRootView, 7);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(lobbyRootView.A0B);
                    FbUserSession fbUserSession8 = lobbyRootView.A06;
                    AbstractC165617oR.A1V(migColorSchemeA0o, 10, fbUserSession8);
                    C31944EwA c31944EwA = new C31944EwA();
                    c31944EwA.A02 = c31774Et9;
                    c31944EwA.A00 = gaD;
                    c31944EwA.A04 = gw6;
                    c31944EwA.A05 = gw62;
                    c31944EwA.A08 = gw3;
                    c31944EwA.A09 = migColorSchemeA0o;
                    c31944EwA.A01 = fbUserSession8;
                    c31944EwA.A03 = c34175GAv;
                    c31944EwA.A06 = gwI;
                    c31944EwA.A07 = gw4A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gbA1c = c31944EwA;
                    lithoView = lithoView5;
                    lithoView.A11(c1gbA1c);
                    return;
                }
                LobbyRootView.A04(lobbyRootView);
                C273418w.A0G(lobbyRootView.A0D);
                LithoView lithoView6 = lobbyRootView.A00;
                F3D f3d2 = (F3D) this.A00;
                C41681s6 c41681s63 = lithoView6.A0A;
                C32037Exx c32037Exx = new C32037Exx();
                C31849EuO c31849EuO = new C31849EuO(c32037Exx, c41681s63, 0, 0);
                c31849EuO.A03 = new String[]{"actionButtonClickListener", "actionListener", "backClickedListener", "colorScheme", "dataViewModel", "fbUserSession", "leaveClickedListener", "privacyDisclosureClickListener"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(8);
                c31849EuO.A02 = bitSetA1D;
                c31849EuO.A01 = c32037Exx;
                c31849EuO.A00 = c41681s63;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32037Exx.A03 = lobbyRootView.A06;
                bitSetA1D.set(5);
                c32037Exx.A04 = c31774Et9;
                bitSetA1D.set(4);
                c32037Exx.A06 = new C34175GAv(c31774Et9, f3d2, lobbyRootView, Boolean.valueOf(c31774Et9.A0C), c31774Et9.BBC());
                c32037Exx.A00 = new GaD(18, c31774Et9, f3d2, lobbyRootView);
                bitSetA1D.set(0);
                c32037Exx.A07 = new Gw6(4, f3d2, lobbyRootView, c31774Et9);
                bitSetA1D.set(2);
                c32037Exx.A05 = new C34025G0s(f3d2, lobbyRootView);
                bitSetA1D.set(1);
                c32037Exx.A08 = new Gw6(5, f3d2, lobbyRootView, c31774Et9);
                bitSetA1D.set(6);
                Gw4 gw4A002 = LobbyRootView.A00(lobbyRootView, c31774Et9.Awi(), c31774Et9.Awg());
                C32037Exx c32037Exx2 = c31849EuO.A01;
                c32037Exx2.A09 = gw4A002;
                c32037Exx2.A0A = new Gw3(lobbyRootView, 7);
                c31849EuO.A02.set(7);
                c32037Exx2.A02 = ViewOnClickListenerC34510Gai.A00(lobbyRootView, 124);
                c32037Exx2.A01 = ViewOnClickListenerC34504Gac.A00;
                c31849EuO.A01.A0B = AbstractC165627oS.A0o(lobbyRootView.A0B);
                BitSet bitSet = c31849EuO.A02;
                bitSet.set(3);
                AbstractC88894Cm.A05(bitSet, c31849EuO.A03, 8);
                c31849EuO.A0D();
                c1gb = c31849EuO.A01;
                lithoView2 = lithoView6;
                C24750yX.A0C(c1gb);
                c1gbA1c = c1gb;
                lithoView = lithoView2;
                lithoView.A11(c1gbA1c);
                return;
            case 13:
                C31775EtA c31775EtA = (C31775EtA) obj;
                C24750yX.A0G(c31775EtA, 0);
                boolean z5 = c31775EtA.A09;
                LobbyRootView lobbyRootView2 = (LobbyRootView) this.A01;
                if (z5) {
                    C273418w.A0G(lobbyRootView2.A0C);
                    C8JM.A06(LobbyRootView.A01(lobbyRootView2), AbstractC22351AkC.A00(639));
                    LithoView lithoView7 = lobbyRootView2.A00;
                    F3C f3c = (F3C) this.A00;
                    C34175GAv c34175GAv2 = new C34175GAv(c31775EtA, f3c, lobbyRootView2, null, null);
                    Gw6 gw63 = new Gw6(4, f3c, lobbyRootView2, null);
                    Gw6 gw64 = new Gw6(5, f3c, lobbyRootView2, null);
                    Gw3 gw32 = new Gw3(lobbyRootView2, 7);
                    Gw4 gw4A003 = LobbyRootView.A00(lobbyRootView2, c31775EtA.A07, c31775EtA.A01.Awg());
                    C34025G0s c34025G0s = new C34025G0s(f3c, lobbyRootView2);
                    C273418w.A0G(lobbyRootView2.A0H);
                    FbUserSession fbUserSession9 = lobbyRootView2.A06;
                    C41681s6 c41681s64 = lithoView7.A0A;
                    C24750yX.A0C(c41681s64);
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(lobbyRootView2.A0B);
                    C18O.A1Q(fbUserSession9, 0, migColorSchemeA0o2);
                    C32007ExT c32007ExT = new C32007ExT();
                    C31846EuL c31846EuL = new C31846EuL(c32007ExT, c41681s64, 0, 0);
                    String[] strArr = {"actionListener", "backClickedListener", "colorScheme", "dataViewModel", "fbUserSession", "leaveClickedListener", "privacyDisclosureClickListener"};
                    c31846EuL.A03 = strArr;
                    BitSet bitSetA1D2 = AbstractC93734aB.A1D(7);
                    c31846EuL.A02 = bitSetA1D2;
                    c31846EuL.A01 = c32007ExT;
                    c31846EuL.A00 = c41681s64;
                    bitSetA1D2.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32007ExT.A00 = fbUserSession9;
                    bitSetA1D2.set(4);
                    c32007ExT.A01 = c31775EtA;
                    bitSetA1D2.set(3);
                    c32007ExT.A03 = c34175GAv2;
                    c32007ExT.A04 = gw63;
                    bitSetA1D2.set(1);
                    c32007ExT.A05 = gw64;
                    bitSetA1D2.set(5);
                    c32007ExT.A07 = gw32;
                    bitSetA1D2.set(6);
                    c32007ExT.A06 = gw4A003;
                    c32007ExT.A02 = c34025G0s;
                    bitSetA1D2.set(0);
                    c32007ExT.A08 = migColorSchemeA0o2;
                    AbstractC93744aC.A1G(c31846EuL, bitSetA1D2, strArr, 2, 7);
                    c1gb = c31846EuL.A01;
                    lithoView2 = lithoView7;
                } else {
                    LobbyRootView.A04(lobbyRootView2);
                    LithoView lithoView8 = lobbyRootView2.A00;
                    F3C f3c2 = (F3C) this.A00;
                    C34175GAv c34175GAv3 = new C34175GAv(c31775EtA, f3c2, lobbyRootView2, null, null);
                    GaD gaD2 = new GaD(19, c31775EtA, f3c2, lobbyRootView2);
                    Gw6 gw65 = new Gw6(4, f3c2, lobbyRootView2, null);
                    Gw6 gw66 = new Gw6(5, f3c2, lobbyRootView2, null);
                    GwI gwI2 = new GwI(f3c2, lobbyRootView2, 7);
                    Gw4 gw4A004 = LobbyRootView.A00(lobbyRootView2, c31775EtA.A07, c31775EtA.A01.Awg());
                    Gw3 gw33 = new Gw3(lobbyRootView2, 7);
                    C273418w.A0G(lobbyRootView2.A0H);
                    C41681s6 c41681s65 = lithoView8.A0A;
                    C24750yX.A0C(c41681s65);
                    C273418w.A0G(lobbyRootView2.A0R);
                    MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(lobbyRootView2.A0B);
                    FbUserSession fbUserSession10 = lobbyRootView2.A06;
                    AbstractC165617oR.A1V(migColorSchemeA0o3, 10, fbUserSession10);
                    ExA exA = new ExA();
                    C31847EuM c31847EuM = new C31847EuM(exA, c41681s65, 0, 0);
                    String[] strArr2 = {"actionButtonClickListener", "backClickedListener", "colorScheme", "dataViewModel", "leaveClickedListener", "privacyDisclosureClickListener", "userSession"};
                    c31847EuM.A03 = strArr2;
                    BitSet bitSetA1D3 = AbstractC93734aB.A1D(7);
                    c31847EuM.A02 = bitSetA1D3;
                    c31847EuM.A01 = exA;
                    c31847EuM.A00 = c41681s65;
                    bitSetA1D3.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    exA.A02 = c31775EtA;
                    bitSetA1D3.set(3);
                    exA.A03 = c34175GAv3;
                    exA.A00 = gaD2;
                    bitSetA1D3.set(0);
                    exA.A04 = gw65;
                    bitSetA1D3.set(1);
                    exA.A05 = gw66;
                    bitSetA1D3.set(4);
                    exA.A06 = gwI2;
                    exA.A07 = gw4A004;
                    exA.A08 = gw33;
                    bitSetA1D3.set(5);
                    exA.A09 = migColorSchemeA0o3;
                    bitSetA1D3.set(2);
                    exA.A01 = fbUserSession10;
                    AbstractC93744aC.A1G(c31847EuM, bitSetA1D3, strArr2, 6, 7);
                    c1gb = c31847EuM.A01;
                    lithoView2 = lithoView8;
                }
                C24750yX.A0C(c1gb);
                c1gbA1c = c1gb;
                lithoView = lithoView2;
                lithoView.A11(c1gbA1c);
                return;
            case 14:
                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) obj;
                C24750yX.A0G(interfaceC89114Dn, 0);
                if (interfaceC89114Dn.BeV() == C21n.A04) {
                    FbUserSession fbUserSession11 = (FbUserSession) this.A00;
                    Context baseContext = ((ContextWrapper) this.A01).getBaseContext();
                    C24750yX.A0C(baseContext);
                    C24750yX.A0G(fbUserSession11, 0);
                    AbstractC272018e.A05(68036);
                    C41331rM.A08(fbUserSession11, new GnC(baseContext, fbUserSession11, 0));
                    return;
                }
                return;
            case 15:
                ThreadSummaryDataModel threadSummaryDataModel7 = (ThreadSummaryDataModel) obj;
                if (threadSummaryDataModel7 == null || (threadSummary = threadSummaryDataModel7.A00) == null) {
                    return;
                }
                EWD ewd = (EWD) this.A01;
                ewd.A03 = threadSummary;
                EWD.A01(ewd);
                ((LiveData) this.A00).removeObserver(this);
                return;
            case 16:
                ThreadSummaryDataModel threadSummaryDataModel8 = (ThreadSummaryDataModel) obj;
                if (threadSummaryDataModel8 == null || (threadSummary2 = threadSummaryDataModel8.A00) == null) {
                    return;
                }
                EWE ewe = (EWE) this.A01;
                ewe.A03 = threadSummary2;
                EWE.A03(ewe);
                ((LiveData) this.A00).removeObserver(this);
                return;
            case 17:
                C26146CUb c26146CUb = (C26146CUb) obj;
                C24750yX.A0G(c26146CUb, 0);
                LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment = (LifeEventsBottomSheetDialogFragment) this.A01;
                lifeEventsBottomSheetDialogFragment.A0z();
                CHG chg = MigBottomSheetDialogFragment.A00;
                InterfaceC36384HQj interfaceC36384HQj = lifeEventsBottomSheetDialogFragment.A01;
                if (interfaceC36384HQj != null) {
                    User user = c26146CUb.A01;
                    C0X0 c0x0BH42 = lifeEventsBottomSheetDialogFragment.requireActivity().BH4();
                    C24750yX.A0C(c0x0BH42);
                    FL5 fl5 = lifeEventsBottomSheetDialogFragment.A02;
                    if (fl5 == null) {
                        str = "surface";
                    } else {
                        LifeEvent lifeEvent = lifeEventsBottomSheetDialogFragment.A03;
                        str = "lifeEvent";
                        if (lifeEvent != null) {
                            int i = lifeEvent.A01;
                            int i2 = lifeEvent.A00;
                            String str4 = lifeEvent.A0B;
                            C24750yX.A0C(str4);
                            LifeEvent lifeEvent2 = lifeEventsBottomSheetDialogFragment.A03;
                            if (lifeEvent2 != null) {
                                String str5 = lifeEvent2.A0F;
                                C24750yX.A0C(str5);
                                LifeEvent lifeEvent3 = lifeEventsBottomSheetDialogFragment.A03;
                                if (lifeEvent3 != null) {
                                    interfaceC36384HQj.AG1(c0x0BH42, fl5, user, str4, str5, lifeEvent3.A0D, i, i2);
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ((LiveData) this.A00).removeObserver(this);
                return;
            case 18:
                EWH ewh = (EWH) this.A01;
                C273418w c273418w2 = (C273418w) this.A00;
                int i3 = EWH.A08;
                C273418w.A0G(c273418w2);
                User user2 = ((C26146CUb) obj).A01;
                if (user2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FNA fna = (FNA) ewh.A05.getValue();
                if (fna == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                EnumC32502FMu enumC32502FMu = (EnumC32502FMu) ewh.A06.getValue();
                if (enumC32502FMu == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                BlockUserFragment blockUserFragmentA01 = GGH.A01(fna, enumC32502FMu, user2);
                blockUserFragmentA01.A09 = null;
                blockUserFragmentA01.A08 = null;
                C0A7 c0a7A0L = AbstractC22358AkJ.A0L(ewh);
                c0a7A0L.A0O(blockUserFragmentA01, EWH.A08);
                c0a7A0L.A06();
                return;
            default:
                return;
        }
    }
}
