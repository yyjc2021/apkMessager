package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.deletemessage.p040ui.UnsendMessageDialogFragment;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.mesettings.profilesubheading.NamojiProfileSubheadingImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ComparatorOrdering;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gbh */
/* loaded from: classes7.dex */
public final class C34570Gbh implements Observer {

    /* renamed from: $t */
    public final int f1819$t;
    public final Object A00;

    public C34570Gbh(C30607EVz c30607EVz) {
        this.f1819$t = 8;
        this.A00 = c30607EVz;
    }

    /* JADX WARN: Removed duplicated region for block: B:419:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0370 A[PHI: r16
      0x0370: PHI (r16v2 boolean) = (r16v0 boolean), (r16v3 boolean) binds: [B:421:0x036e, B:418:0x0368] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x059d  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Resources.NotFoundException {
        String str;
        EmptyListViewItem emptyListViewItem;
        InterfaceC875945w interfaceC875945w;
        InterfaceC872644c onInboxLoadStateUpdate;
        Integer num;
        G4Q g4q;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        ThreadSummary threadSummary;
        boolean z;
        InterfaceC36308HNj interfaceC36308HNj;
        Integer num2;
        ThreadSummary threadSummaryA00;
        GroupThreadData groupThreadDataAqk2;
        JoinableInfo joinableInfo2;
        String strValueOf;
        GroupThreadData groupThreadDataAqk3;
        JoinableInfo joinableInfo3;
        switch (this.f1819$t) {
            case 0:
                C35581gE c35581gE = (C35581gE) obj;
                C24750yX.A0G(c35581gE, 0);
                C667430c c667430c = (C667430c) this.A00;
                EnumC35341fo enumC35341fo = C667430c.A0R;
                C48122Aa c48122Aa = (C48122Aa) AbstractC272018e.A05(67973);
                if (c35581gE.A01()) {
                    C667430c.A02(c667430c, c35581gE);
                }
                C271918d c271918dA00 = C271918d.A00(100896);
                Integer numA00 = C29Q.A00(c35581gE);
                ViewGroup viewGroup = c667430c.A02;
                if (viewGroup == null || (emptyListViewItem = c667430c.A0E) == null) {
                    C37851kJ c37851kJ = (C37851kJ) C273418w.A0D(c667430c.A0N);
                    if (c667430c.A04 != null) {
                        c37851kJ.A03(c35581gE);
                        C37841kI c37841kI = c667430c.A0C;
                        if (c37841kI != null) {
                            c37841kI.A00(c35581gE.A00());
                            c48122Aa.A00(c667430c.requireContext(), c35581gE);
                            return;
                        }
                        str = "threadListObserverInterface";
                        C24750yX.A0O(str);
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                } else {
                    int iIntValue = numA00.intValue();
                    str = "publisher";
                    if (iIntValue == 1) {
                        viewGroup.setVisibility(8);
                        C667430c.A01(c667430c);
                        emptyListViewItem.setVisibility(0);
                        emptyListViewItem.A0G(true);
                        ((C480729s) c271918dA00.get()).A00("android_messenger_thread_list_state_loading");
                        interfaceC875945w = c667430c.A0G;
                        if (interfaceC875945w != null) {
                            onInboxLoadStateUpdate = OnInboxLoadStateUpdate.A04;
                            interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                            C37851kJ c37851kJ2 = (C37851kJ) C273418w.A0D(c667430c.A0N);
                            if (c667430c.A04 != null) {
                            }
                            str = "fbUserSession";
                        }
                    } else if (iIntValue == 3) {
                        C125875wA c125875wA = (C125875wA) AbstractC165617oR.A0l(c667430c, 49310);
                        viewGroup.setVisibility(8);
                        C667430c.A01(c667430c);
                        emptyListViewItem.setVisibility(0);
                        Object objA01 = c35581gE.A00.A01(C29R.class);
                        if (objA01 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C29R c29r = (C29R) objA01;
                        if (c667430c.A04 != null) {
                            String strA00 = c125875wA.A00(c29r.A00, false, true);
                            AnonymousClass066.A00(strA00);
                            if (strA00 == null) {
                                strA00 = "";
                            }
                            emptyListViewItem.A0F(strA00);
                            emptyListViewItem.A0G(false);
                            ((C480729s) c271918dA00.get()).A00(C18M.A00(935));
                            C37841kI c37841kI2 = c667430c.A0C;
                            if (c37841kI2 != null) {
                                c37841kI2.A01(strA00);
                                interfaceC875945w = c667430c.A0G;
                                if (interfaceC875945w != null) {
                                    onInboxLoadStateUpdate = new OnInboxLoadStateUpdate("error", strA00);
                                    interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                                    C37851kJ c37851kJ22 = (C37851kJ) C273418w.A0D(c667430c.A0N);
                                    if (c667430c.A04 != null) {
                                    }
                                    str = "fbUserSession";
                                }
                            } else {
                                str = "threadListObserverInterface";
                            }
                        } else {
                            str = "fbUserSession";
                        }
                    } else if (iIntValue == 2) {
                        viewGroup.setVisibility(0);
                        C667430c.A01(c667430c);
                        emptyListViewItem.setVisibility(8);
                        ((C480729s) c271918dA00.get()).A00("android_messenger_thread_list_state_loaded");
                        interfaceC875945w = c667430c.A0G;
                        if (interfaceC875945w != null) {
                            onInboxLoadStateUpdate = OnInboxLoadStateUpdate.A03;
                            interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                            C37851kJ c37851kJ222 = (C37851kJ) C273418w.A0D(c667430c.A0N);
                            if (c667430c.A04 != null) {
                            }
                            str = "fbUserSession";
                        }
                    } else {
                        if (iIntValue != 0) {
                            throw C18N.A16();
                        }
                        viewGroup.setVisibility(8);
                        if (c667430c.A01 == null) {
                            emptyListViewItem.setVisibility(8);
                            ((C480729s) c271918dA00.get()).A00("android_messenger_thread_list_state_empty");
                            interfaceC875945w = c667430c.A0G;
                            if (interfaceC875945w != null) {
                                onInboxLoadStateUpdate = OnInboxLoadStateUpdate.A02;
                                interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                                C37851kJ c37851kJ2222 = (C37851kJ) C273418w.A0D(c667430c.A0N);
                                if (c667430c.A04 != null) {
                                }
                                str = "fbUserSession";
                            }
                        } else {
                            Context context = c667430c.A00;
                            if (context == null) {
                                str = "themedContext";
                            } else {
                                FbLinearLayout fbLinearLayout = new FbLinearLayout(context);
                                fbLinearLayout.setOrientation(1);
                                c667430c.A01 = fbLinearLayout;
                                C35211fZ c35211fZ = c667430c.A07;
                                if (c35211fZ == null) {
                                    str = "messagingAnalyticsLogger";
                                } else {
                                    FbUserSession fbUserSession = c667430c.A04;
                                    if (fbUserSession != null) {
                                        c35211fZ.A03(fbUserSession, "thread_list");
                                        emptyListViewItem.setVisibility(8);
                                        ((C480729s) c271918dA00.get()).A00("android_messenger_thread_list_state_empty");
                                        interfaceC875945w = c667430c.A0G;
                                        if (interfaceC875945w != null) {
                                        }
                                    }
                                    str = "fbUserSession";
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
                throw C0RU.createAndThrow();
            case 1:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                C32805FcN c32805FcN = (C32805FcN) this.A00;
                C22G c22gA0G = AbstractC22357AkI.A0G(c32805FcN.A03);
                MediatorLiveData mediatorLiveData = c32805FcN.A01;
                ThreadSummary threadSummary2 = threadSummaryDataModel.A00;
                String str2 = threadSummaryDataModel.A02;
                C24750yX.A0C(str2);
                if (threadSummary2 != null) {
                    Integer num3 = str2.equals("SUCCESS") ? C0RG.A01 : C0RG.A0C;
                    C273418w.A0G(c32805FcN.A04);
                    Context context2 = c32805FcN.A00;
                    C24750yX.A0G(context2, 0);
                    MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context2);
                    G4Q g4q2 = G4Q.A05;
                    boolean zA09 = ((C113355Tl) AbstractC272018e.A05(100163)).A09(threadSummary2);
                    JoinableInfo joinableInfo4 = threadSummary2.Aqk().A06;
                    if (joinableInfo4.A06) {
                        boolean z2 = joinableInfo4.A00 != null;
                        if (zA09 || !z2) {
                            num = C0RG.A00;
                            ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(new ComparatorOrdering(new C36129HFt(1)), threadSummary2.A1B);
                            C24750yX.A0C(immutableListSortedCopyOf);
                            if (C2P5.A0A(threadSummary2)) {
                                immutableListSortedCopyOf = ImmutableList.copyOf(new C54702cC(new C35919H7j(0), immutableListSortedCopyOf));
                                C24750yX.A0C(immutableListSortedCopyOf);
                            }
                            C18O.A1N(num3, 1, immutableListSortedCopyOf);
                            g4q = new G4Q();
                            g4q.A04 = num3;
                            g4q.A00 = threadSummary2;
                            g4q.A03 = num;
                            g4q.A01 = migColorSchemeA0Y;
                            g4q.A02 = immutableListSortedCopyOf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            C272118f.A01(147735);
                            if (c32805FcN.A02 != null) {
                                if (C18N.A1X(C1CO.A08(), 36326485497240696L)) {
                                    num = C0RG.A01;
                                }
                                ImmutableList immutableListSortedCopyOf2 = ImmutableList.sortedCopyOf(new ComparatorOrdering(new C36129HFt(1)), threadSummary2.A1B);
                                C24750yX.A0C(immutableListSortedCopyOf2);
                                if (C2P5.A0A(threadSummary2)) {
                                }
                                C18O.A1N(num3, 1, immutableListSortedCopyOf2);
                                g4q = new G4Q();
                                g4q.A04 = num3;
                                g4q.A00 = threadSummary2;
                                g4q.A03 = num;
                                g4q.A01 = migColorSchemeA0Y;
                                g4q.A02 = immutableListSortedCopyOf2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            C18N.A1A();
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                g4q = G4Q.A05;
                c22gA0G.A00(mediatorLiveData, g4q);
                return;
            case 2:
                Community community = (Community) obj;
                if (community != null) {
                    ((UnsendMessageDialogFragment) this.A00).A01 = community;
                    return;
                }
                return;
            case 3:
                ThreadSummary threadSummary3 = (ThreadSummary) obj;
                EWG ewg = (EWG) this.A00;
                LithoView lithoView = ewg.A01;
                String str3 = "lithoView";
                if (lithoView != null) {
                    C24750yX.A0C(lithoView.A0A);
                    if (threadSummary3 == null || (groupThreadDataAqk = threadSummary3.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null) {
                        EWG.A01(ewg);
                        return;
                    }
                    Context contextRequireContext = ewg.requireContext();
                    boolean zA1a = ECI.A1a(ewg.A06, threadSummary3);
                    boolean zA04 = C2TH.A04(threadSummary3);
                    LithoView lithoView2 = ewg.A01;
                    if (lithoView2 != null) {
                        FbUserSession fbUserSession2 = ewg.A00;
                        str3 = "fbUserSession";
                        if (fbUserSession2 != null) {
                            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(ewg.A05);
                            Uri uri = joinableInfo.A00;
                            String string = uri != null ? uri.toString() : null;
                            boolean z3 = joinableInfo.A06;
                            if (zA1a) {
                                boolean z4 = true;
                                if (zA04) {
                                    z4 = false;
                                    boolean z5 = zA1a && !zA04;
                                    C35135GlA c35135GlA = new C35135GlA(contextRequireContext, ewg, threadSummary3);
                                    String string2 = contextRequireContext.getResources().getString(zA04 ? 2132019880 : 2132023339);
                                    if (ewg.A00 != null) {
                                        lithoView2.A11(new C25196Bs1(fbUserSession2, c35135GlA, migColorSchemeA0o, string, string2, C18N.A0v(C1CO.A08(), 36879200543769532L), z3, z4, z5, false, false));
                                        return;
                                    }
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 4:
                UserDataModel userDataModel = (UserDataModel) obj;
                if (userDataModel != null) {
                    ((FeedbackReportFragment) this.A00).A0Q = userDataModel.A00;
                    return;
                }
                return;
            case 5:
                F2j f2j = (F2j) this.A00;
                FbUserSession fbUserSession3 = f2j.A00;
                Preconditions.checkNotNull(f2j.A06.A06.getValue());
                f2j.A0F.get();
                ThreadSummary threadSummaryA002 = GRi.A00(f2j.A06);
                String str4 = ((FbUserSessionImpl) fbUserSession3).A00;
                C4GG it = threadSummaryA002.A1B.iterator();
                while (it.hasNext()) {
                    if (str4.equals(C2NN.A02(AbstractC93734aB.A0j(it)))) {
                        GRi gRi = f2j.A06;
                        gRi.A0Q = new GoY(f2j, 0);
                        gRi.A0P = new C33856Fwz(f2j);
                        if (gRi.A04().A06.A03 == EnumC50912Mu.A03 && gRi.A04().A01()) {
                            C32794Fc1 c32794Fc1 = (C32794Fc1) C273318u.A05(gRi.A04, 99857);
                            c32794Fc1.A05 = new C33754Fv3(gRi);
                            FbUserSession fbUserSession4 = gRi.A07;
                            long jA0w = gRi.A0O.A0w();
                            C35132Gl7 c35132Gl7 = c32794Fc1.A06;
                            C24750yX.A0G(fbUserSession4, 0);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06("thread_id", String.valueOf(jA0w));
                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30996EfN.class, null, "ThreadWhitelistAudienceQuery", null, "fbandroid", null, 466260475, 0, 3869533980L, 3869533980L, false, true));
                            c84793wtA0F.A01 = AbstractC93744aC.A0C(c35132Gl7);
                            ECI.A1J(c84793wtA0F);
                            C273418w.A0G(c35132Gl7.A01);
                            C1OB c1obA02 = C1O9.A02(fbUserSession4);
                            AbstractC93734aB.A1N(c84793wtA0F, 353464328990974L);
                            C1E6.A0C(c32794Fc1.A03, EDM.A00(c32794Fc1, 24), ECJ.A0Z(c35132Gl7.A02, H7Q.A00, AbstractC119455kA.A00(c1obA02.A06(c84793wtA0F))));
                        } else {
                            if (gRi.A0X.isEmpty()) {
                                num2 = C0RG.A0N;
                                C24750yX.A0C(ImmutableList.m410of());
                            } else {
                                num2 = C0RG.A0j;
                            }
                            GRi.A02(gRi, num2);
                        }
                        GRi gRi2 = f2j.A06;
                        MigColorScheme migColorScheme = f2j.A0B;
                        C0X0 childFragmentManager = f2j.getChildFragmentManager();
                        C24750yX.A0G(childFragmentManager, 1);
                        if (migColorScheme == null || gRi2.A0M != null || (threadSummaryA00 = GRi.A00(gRi2)) == null || (groupThreadDataAqk2 = threadSummaryA00.Aqk()) == null || (joinableInfo2 = groupThreadDataAqk2.A06) == null || !joinableInfo2.A06) {
                            return;
                        }
                        FbUserSession fbUserSession5 = gRi2.A07;
                        if (C18N.A1X(C1CO.A05(fbUserSession5), 72343754823968945L)) {
                            Object value = gRi2.A06.getValue();
                            ThreadSummary threadSummaryA003 = GRi.A00(gRi2);
                            String strValueOf2 = String.valueOf((threadSummaryA003 == null || (groupThreadDataAqk3 = threadSummaryA003.Aqk()) == null || (joinableInfo3 = groupThreadDataAqk3.A06) == null) ? null : joinableInfo3.A00);
                            if (gRi2.A06.getValue() == null || !gRi2.A04().A01()) {
                                strValueOf = null;
                            } else {
                                GroupThreadAssociatedObject groupThreadAssociatedObject = gRi2.A04().A04;
                                if (groupThreadAssociatedObject == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = groupThreadAssociatedObject.A00;
                                strValueOf = String.valueOf(groupThreadAssociatedFbGroup != null ? Long.valueOf(groupThreadAssociatedFbGroup.A03) : null);
                            }
                            C26713CiM c26713CiM = (C26713CiM) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_externalsharehscrollbutton_ExternalShareHscrollButtonInterfaceSpec", "GroupChats", new Object[]{migColorScheme, childFragmentManager, value, strValueOf2, null, null, strValueOf, fbUserSession5, Pj8.A0u});
                            FSY fsy = new FSY();
                            fsy.A00 = c26713CiM;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gRi2.A0M = fsy;
                            return;
                        }
                        return;
                    }
                }
                HR1 hr1 = ((EVP) f2j).A00;
                if (hr1 != null) {
                    hr1.onFinish();
                    return;
                }
                return;
            case 6:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                ThreadSummary threadSummary4 = threadSummaryDataModel2 == null ? null : threadSummaryDataModel2.A00;
                RunnableC36032HCa runnableC36032HCa = (RunnableC36032HCa) this.A00;
                F2j f2j2 = runnableC36032HCa.A01;
                C2BJ c2bj = f2j2.A05;
                C4SQ c4sq = C4SQ.A07;
                ThreadKey threadKey = runnableC36032HCa.A00;
                c2bj.A0C(f2j2.A09.A04(threadSummary4), c4sq, f2j2.A09.A05(threadSummary4), threadSummary4 != null ? ECF.A1A(threadSummary4) : null, C2BO.A00(threadKey), false, ECF.A0f(f2j2.A02).A04(threadSummary4));
                return;
            case 7:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                C2BJ c2bj2 = c30607EVz.A0G;
                ThreadSummary threadSummary5 = threadSummaryDataModel3 == null ? null : threadSummaryDataModel3.A00;
                if (c30607EVz.A0S.size() != 0) {
                    c30607EVz.A0S.size();
                }
                String strA002 = C2BO.A00(c30607EVz.A0I);
                ImmutableList immutableListA06 = c30607EVz.A0O.A06(c30607EVz.A0S);
                ThreadKey threadKey2 = c30607EVz.A0I;
                ImmutableList immutableList = c30607EVz.A0S;
                C24750yX.A0G(immutableList, 1);
                C51b c51bA03 = null;
                if (threadKey2 != null) {
                    if (!threadKey2.A1F()) {
                        c51bA03 = C51b.A0F;
                    } else if (!immutableList.isEmpty()) {
                        C1070551c c1070551c = C51b.A00;
                        Object objA0p = C18N.A0p(immutableList);
                        if (objA0p == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c51bA03 = c1070551c.A03((User) objA0p);
                    }
                }
                c2bj2.A07(threadSummary5, c51bA03, immutableListA06, strA002, false, ECF.A0f(c30607EVz.A0E).A05(c30607EVz.A0S));
                return;
            case 8:
                ThreadSummaryDataModel threadSummaryDataModel4 = (ThreadSummaryDataModel) obj;
                if (threadSummaryDataModel4 != null) {
                    threadSummary = threadSummaryDataModel4.A00;
                    if (threadSummary != null) {
                        z = true;
                        if (!C2P5.A09(threadSummary)) {
                        }
                    }
                    C30607EVz c30607EVz2 = (C30607EVz) this.A00;
                    NavigationTrigger navigationTrigger = C30607EVz.A1A;
                    c30607EVz2.A0G.A09(threadSummary, z);
                    return;
                }
                threadSummary = null;
                z = false;
                C30607EVz c30607EVz22 = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger2 = C30607EVz.A1A;
                c30607EVz22.A0G.A09(threadSummary, z);
                return;
            case 9:
                C30607EVz c30607EVz3 = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger3 = C30607EVz.A1A;
                c30607EVz3.A1X().A03(c30607EVz3.A0S, "");
                return;
            case 10:
                C26146CUb c26146CUb = (C26146CUb) obj;
                EWH ewh = (EWH) this.A00;
                int i = EWH.A08;
                UserKey userKey = (UserKey) ewh.A03.getValue();
                if (userKey != null) {
                    ThreadSummary threadSummary6 = c26146CUb.A00;
                    C2BR c2br = (C2BR) AbstractC165617oR.A0l(ewh, 66826);
                    C273418w c273418wA01 = C273318u.A01(ewh.requireContext(), 99573);
                    FbUserSession fbUserSession6 = ewh.A00;
                    if (fbUserSession6 != null) {
                        c2br.A00(ewh.requireContext(), fbUserSession6, userKey).A02(new C35084GkI(3, ewh, c273418wA01, threadSummary6));
                        return;
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C273318u.A05(ewh.requireContext(), 99573);
                User user = c26146CUb.A01;
                if (user == null) {
                    throw AnonymousClass001.A0O();
                }
                BlockUserFragment blockUserFragmentA00 = GGH.A00(c26146CUb.A00, FNA.A0c, null, user);
                blockUserFragmentA00.A09 = null;
                C0A7 c0a7A0L = AbstractC22358AkJ.A0L(ewh);
                c0a7A0L.A0O(blockUserFragmentA00, EWH.A08);
                c0a7A0L.A06();
                return;
            case 11:
                EWZ ewz = (EWZ) this.A00;
                ewz.A0F = (String) obj;
                interfaceC36308HNj = ewz.A0B;
                interfaceC36308HNj.DJE();
                return;
            case 12:
                NamojiProfileSubheadingImplementation namojiProfileSubheadingImplementation = (NamojiProfileSubheadingImplementation) this.A00;
                namojiProfileSubheadingImplementation.A06 = (String) obj;
                interfaceC36308HNj = namojiProfileSubheadingImplementation.A05;
                interfaceC36308HNj.DJE();
                return;
            default:
                ((AnonymousClass794) this.A00).A09(obj);
                return;
        }
    }

    public C34570Gbh(Object obj, int i) {
        this.f1819$t = i;
        this.A00 = obj;
    }
}
