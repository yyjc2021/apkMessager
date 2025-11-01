package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.deletethread.ThreadSettingsDeleteThreadClickHandler;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.showgroupmembers.ThreadSettingsSeeGroupMembersGroupClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.threadsettingsclickhandler.groupkeys.ThreadSettingsGroupKeysClickHandler;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsclickhandler.ThreadSettingsFeedbackAndReportingClickHandler;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockgroupmember.ThreadSettingsBlockGroupMemberClickHandler;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockuser.ThreadSettingsBlockUserClickHandler;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GbX */
/* loaded from: classes7.dex */
public final class C34560GbX implements Observer {

    /* renamed from: $t */
    public final int f1817$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C34560GbX(int i, Object obj, Object obj2, Object obj3) {
        this.f1817$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03ff  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        C34229GDq c34229GDq;
        boolean z;
        boolean zA00;
        EnumC113335Tj enumC113335TjA00;
        GE3 ge3;
        C0X0 c0x0;
        Fragment fragment;
        C0X0 childFragmentManager;
        MsysThreadTypeMetadata msysThreadTypeMetadata;
        int i;
        InterfaceC30127E9n interfaceC30127E9n;
        int i2;
        User user;
        switch (this.f1817$t) {
            case 0:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadSummary threadSummary = threadSummaryDataModel.A00;
                if (threadSummary != null) {
                    GKG gkg = (GKG) this.A02;
                    C31737Erc c31737Erc = (C31737Erc) this.A00;
                    LiveData liveData = (LiveData) this.A01;
                    C27838D8y c27838D8y = (C27838D8y) C273318u.A05(gkg.A00, 82927);
                    C2MQ c2mqA0n = ECF.A0n(threadSummary);
                    int i3 = c31737Erc.A00;
                    C35821gg c35821ggA01 = C35811gf.A01(ECF.A12());
                    AnonymousClass289 anonymousClass289 = MsysThreadTypeMetadata.A01;
                    c35821ggA01.A01(anonymousClass289, new MsysThreadTypeMetadata(i3));
                    c2mqA0n.A0B(c35821ggA01.A00());
                    ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                    InterfaceC88804Cb interfaceC88804Cb = gkg.A03;
                    C29B c29bA00 = GKG.A00(gkg, threadSummaryA0q);
                    long j = threadSummaryA0q.A06;
                    EnumC28021Bz enumC28021Bz = EnumC28021Bz.A2Q;
                    ThreadSummary threadSummary2 = GKG.A00(gkg, threadSummaryA0q).A01;
                    ThreadPreviewParams threadPreviewParams = null;
                    if (!threadSummary2.A2W && (msysThreadTypeMetadata = (MsysThreadTypeMetadata) threadSummary2.B06().A00(anonymousClass289)) != null) {
                        threadPreviewParams = new ThreadPreviewParams(null, "suggested_channel", msysThreadTypeMetadata.A00, false);
                    }
                    c27838D8y.A03(interfaceC88804Cb, c29bA00, enumC28021Bz, threadPreviewParams, j);
                    liveData.removeObserver(this);
                    return;
                }
                return;
            case 1:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel2, 0);
                ThreadSummary threadSummary3 = threadSummaryDataModel2.A00;
                if (threadSummary3 != null) {
                    LiveData liveData2 = (LiveData) this.A00;
                    ThreadSettingsDeleteThreadClickHandler threadSettingsDeleteThreadClickHandler = (ThreadSettingsDeleteThreadClickHandler) this.A02;
                    C273418w c273418w = (C273418w) this.A01;
                    liveData2.removeObserver(this);
                    Context context = threadSettingsDeleteThreadClickHandler.A00;
                    FbUserSession fbUserSession = threadSettingsDeleteThreadClickHandler.A02;
                    HPU hpu = threadSettingsDeleteThreadClickHandler.A04;
                    C0X0 c0x02 = threadSettingsDeleteThreadClickHandler.A01;
                    C273418w.A0G(c273418w);
                    String string = null;
                    String strA0t = null;
                    String strA0t2 = null;
                    ThreadKey threadKey = threadSummary3.A0i;
                    ImmutableList immutableListA0y = AbstractC93734aB.A0y(threadKey);
                    if (C2TH.A04(threadSummary3)) {
                        C18O.A1L(context, 0, fbUserSession);
                        C272118f.A01(68618);
                        boolean zA002 = GG7.A00(threadSummary3);
                        strA0t2 = C18N.A0t(context, 2132033233);
                        string = C18N.A0t(context, zA002 ? 2132033232 : 2132031181);
                        if (zA002) {
                            strA0t = C18N.A0t(context, 2132033234);
                        }
                    }
                    C24750yX.A0C(threadKey);
                    if (threadKey.A12()) {
                        strA0t2 = C18N.A0t(context, 2132018724);
                        string = C18O.A0f(context, threadSummary3.A1s, 2132018723);
                    } else {
                        if (!threadKey.A11()) {
                            if (threadKey.A1L()) {
                                C272118f.A01(100108);
                                boolean zA003 = C2PF.A00(fbUserSession, threadSummary3);
                                C4A5 c4a5A03 = C1CO.A03();
                                if (zA003 && C18N.A1X(c4a5A03, 72341147779013205L)) {
                                    strA0t2 = C18N.A0t(context, 2132029586);
                                    i = 2132029585;
                                } else if (C18N.A1X(c4a5A03, 72341147779078742L)) {
                                    strA0t2 = C18N.A0t(context, 2132029584);
                                    i = 2132029583;
                                }
                            }
                            DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListA0y, null, null, null, null, null, "ThreadSettingsDeleteThreadClickHandler", null, string, strA0t, strA0t2));
                            deleteThreadDialogFragmentA00.A05 = new GnY(context, fbUserSession, threadSettingsDeleteThreadClickHandler, threadSummary3, hpu);
                            if (C2TH.A04(threadSummary3)) {
                                Integer num = C0RG.A01;
                                AbstractC93764aE.A0k(0, context, num, fbUserSession);
                                if (GG7.A00(threadSummary3)) {
                                    deleteThreadDialogFragmentA00.A06 = new C35216Gnb(context, fbUserSession, threadSummary3, num);
                                }
                            }
                            deleteThreadDialogFragmentA00.A0x(c0x02, "delete_thread_request_dialog");
                            ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, threadKey, "entrypoint_thread_detail");
                            return;
                        }
                        strA0t2 = C18N.A0t(context, 2132018724);
                        i = 2132018722;
                        string = context.getString(i);
                    }
                    C24750yX.A0C(string);
                    DeleteThreadDialogFragment deleteThreadDialogFragmentA002 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListA0y, null, null, null, null, null, "ThreadSettingsDeleteThreadClickHandler", null, string, strA0t, strA0t2));
                    deleteThreadDialogFragmentA002.A05 = new GnY(context, fbUserSession, threadSettingsDeleteThreadClickHandler, threadSummary3, hpu);
                    if (C2TH.A04(threadSummary3)) {
                    }
                    deleteThreadDialogFragmentA002.A0x(c0x02, "delete_thread_request_dialog");
                    ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, threadKey, "entrypoint_thread_detail");
                    return;
                }
                return;
            case 2:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j == null) {
                    return;
                }
                LiveData liveData3 = (LiveData) this.A00;
                ThreadSettingsSeeGroupMembersGroupClickHandler threadSettingsSeeGroupMembersGroupClickHandler = (ThreadSettingsSeeGroupMembersGroupClickHandler) this.A02;
                liveData3.removeObserver(this);
                boolean zA1b = ECF.A1b(threadSummaryA0j);
                if (!AbstractC52392Tx.A01(threadSummaryA0j) && !zA1b) {
                    if (!C2TH.A07(threadSummaryA0j)) {
                        boolean zA05 = C2TH.A05(threadSummaryA0j);
                        interfaceC30127E9n = threadSettingsSeeGroupMembersGroupClickHandler.A04;
                        i2 = 1002;
                        if (zA05) {
                            i2 = 1020;
                            break;
                        }
                    } else {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C118315hS) C272118f.A01(68126)).A00), "messenger_discoverable_broadcast_chats_client_events");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A0H("action_name");
                            C62112rg.A07(c62112rgA0A, TraceFieldType.AdhocEventName, 15);
                            c62112rgA0A.A5q(CO7.A0U, "surface_name");
                            c62112rgA0A.A0I("parent_surface_name");
                            C62112rg.A07(c62112rgA0A, "source_name", 14);
                            c62112rgA0A.Beo();
                        }
                        interfaceC30127E9n = threadSettingsSeeGroupMembersGroupClickHandler.A04;
                        i2 = 11;
                        break;
                    }
                } else {
                    QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                    quickPerformanceLoggerA0m.markerStart(231286113);
                    quickPerformanceLoggerA0m.markerAnnotate(231286113, "entry_point", "thread_settings_group_members_row");
                    interfaceC30127E9n = threadSettingsSeeGroupMembersGroupClickHandler.A04;
                    i2 = 1016;
                    break;
                }
                break;
            case 3:
                ThreadSummary threadSummaryA0j2 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j2 != null) {
                    LiveData liveData4 = (LiveData) this.A01;
                    ThreadSettingsGroupKeysClickHandler threadSettingsGroupKeysClickHandler = (ThreadSettingsGroupKeysClickHandler) this.A02;
                    liveData4.removeObserver(this);
                    if (!threadSummaryA0j2.A0i.A12() || threadSummaryA0j2.A1B.size() != 2 || !C18N.A1X(C1CO.A08(), 36324123265750215L)) {
                        interfaceC30127E9n = threadSettingsGroupKeysClickHandler.A01;
                        i2 = 5;
                        break;
                    } else {
                        interfaceC30127E9n = threadSettingsGroupKeysClickHandler.A01;
                        i2 = 13;
                        break;
                    }
                } else {
                    return;
                }
                break;
            case 4:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) this.A01;
                C80183nt c80183nt = (C80183nt) this.A02;
                ThreadSummary threadSummary4 = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary4 == null) {
                    c34229GDq = c30607EVz.A0K;
                    z = true;
                } else {
                    if (C18N.A1X(interfaceC90164Io, 36324750330845048L)) {
                        zA00 = c80183nt.A02(c30607EVz.A07, threadSummary4, null, true, true, false);
                    } else {
                        ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary4);
                        if (threadSummary4.A0i.A1F() && threadParticipantA02 != null) {
                            zA00 = threadParticipantA02.A05.A0I.A00(64);
                        }
                        c34229GDq = c30607EVz.A0K;
                        z = true;
                    }
                    if (zA00) {
                        c34229GDq = c30607EVz.A0K;
                        z = false;
                    }
                }
                c34229GDq.A0Q = z;
                C34229GDq.A00(c34229GDq);
                return;
            case 5:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel3, 0);
                ((LiveData) this.A01).removeObserver(this);
                ThreadSettingsFeedbackAndReportingClickHandler threadSettingsFeedbackAndReportingClickHandler = (ThreadSettingsFeedbackAndReportingClickHandler) this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                ThreadSummary threadSummary5 = threadSummaryDataModel3.A00;
                if (threadSummary5 != null) {
                    enumC113335TjA00 = ((C113325Ti) AbstractC272018e.A05(67969)).A00(fbUserSession2, threadSummary5, C0RG.A01);
                    if (enumC113335TjA00 != null) {
                        ge3 = (GE3) C272118f.A01(99686);
                    }
                    C32958Fg0 c32958Fg0 = (C32958Fg0) C273318u.A05(threadSettingsFeedbackAndReportingClickHandler.A00, 100072);
                    c0x0 = threadSettingsFeedbackAndReportingClickHandler.A01;
                    List listA0B = c0x0.A0U.A0B();
                    C24750yX.A0C(listA0B);
                    fragment = (Fragment) AbstractC12100Xa.A0X(listA0B);
                    if (fragment != null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
                        childFragmentManager = c0x0;
                    }
                    c32958Fg0.A00(childFragmentManager, fbUserSession2, threadSettingsFeedbackAndReportingClickHandler.A02, threadSummary5);
                    return;
                }
                ge3 = (GE3) C272118f.A01(99686);
                enumC113335TjA00 = EnumC113335Tj.A0j;
                ge3.A02(787560780, enumC113335TjA00.serverLocation);
                C32958Fg0 c32958Fg02 = (C32958Fg0) C273318u.A05(threadSettingsFeedbackAndReportingClickHandler.A00, 100072);
                c0x0 = threadSettingsFeedbackAndReportingClickHandler.A01;
                List listA0B2 = c0x0.A0U.A0B();
                C24750yX.A0C(listA0B2);
                fragment = (Fragment) AbstractC12100Xa.A0X(listA0B2);
                if (fragment != null) {
                    childFragmentManager = c0x0;
                }
                c32958Fg02.A00(childFragmentManager, fbUserSession2, threadSettingsFeedbackAndReportingClickHandler.A02, threadSummary5);
                return;
            case 6:
                UserDataModel userDataModel = (UserDataModel) obj;
                if (userDataModel == null || (user = userDataModel.A00) == null) {
                    return;
                }
                ((LiveData) this.A01).removeObserver(this);
                GTD gtd = (GTD) this.A02;
                ((C48332Ba) C273418w.A0D(gtd.A0K)).A03(ImmutableList.m411of((Object) user));
                GTD.A07(gtd, GTD.A03(gtd, user, (ImmutableMap) this.A00));
                return;
            case 7:
                ThreadSummary threadSummaryA0j3 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j3 == null) {
                    return;
                }
                LiveData liveData5 = (LiveData) this.A01;
                ThreadSettingsBlockGroupMemberClickHandler threadSettingsBlockGroupMemberClickHandler = (ThreadSettingsBlockGroupMemberClickHandler) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                liveData5.removeObserver(this);
                C273418w.A0G(threadSettingsBlockGroupMemberClickHandler.A01);
                C34447GSv c34447GSv = new C34447GSv(fbUserSession3, threadSettingsBlockGroupMemberClickHandler.A00);
                String strA0g = C18O.A0g(threadSettingsBlockGroupMemberClickHandler.A03);
                FNA fna = FNA.A0c;
                C273418w.A0G(threadSettingsBlockGroupMemberClickHandler.A02);
                c34447GSv.A0H(GR6.A01(threadSummaryA0j3), fna, strA0g);
                interfaceC30127E9n = threadSettingsBlockGroupMemberClickHandler.A04;
                C271918d c271918dA00 = C271918d.A00(100163);
                if (!C2TH.A04(threadSummaryA0j3) || !((C113355Tl) c271918dA00.get()).A09(threadSummaryA0j3)) {
                    i2 = 4;
                    break;
                } else {
                    i2 = 10;
                    if (C2TH.A05(threadSummaryA0j3)) {
                        i2 = 12;
                        break;
                    }
                }
                break;
            default:
                ThreadSummary threadSummaryA0j4 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j4 != null) {
                    LiveData liveData6 = (LiveData) this.A01;
                    ThreadSettingsBlockUserClickHandler threadSettingsBlockUserClickHandler = (ThreadSettingsBlockUserClickHandler) this.A02;
                    Object obj2 = this.A00;
                    liveData6.removeObserver(this);
                    Context context2 = threadSettingsBlockUserClickHandler.A00;
                    Object objA05 = C273318u.A05(context2, 66274);
                    ImmutableList immutableList = threadSummaryA0j4.A1B;
                    C24750yX.A0C(immutableList);
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        String strA11 = ECI.A11(it);
                        if (!C24750yX.areEqual(strA11, objA05) && strA11 != null) {
                            LiveData liveDataA00 = ((C30299EHe) C273318u.A05(context2, 66697)).A00(C18N.A0a(strA11));
                            liveDataA00.observeForever(new C34563Gba(5, threadSummaryA0j4, obj2, liveDataA00, threadSettingsBlockUserClickHandler));
                            return;
                        }
                    }
                    return;
                }
                return;
        }
        interfaceC30127E9n.Cfy(i2);
    }
}
