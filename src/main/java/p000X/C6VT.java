package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.6VT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VT implements C4EK, C4F9 {
    public static final Map A0O = C05A.A0D(new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(1), new C1OS(3), new C1OS(7), new C1OS(8), new C1OS(10)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(12), new C1OS(14), new C1OS(16), new C1OS(17), new C1OS(18), new C1OS(19), new C1OS(21), new C1OS(22), new C1OS(24), new C1OS(25), new C1OS(26), new C1OS(27), new C1OS(28), new C1OS(29)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(32), new C1OS(34), new C1OS(38)), 2))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(2), new C1OS(6), new C1OS(7), new C1OS(11)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(13), new C1OS(15), new C1OS(21), new C1OS(30), new C1OS(31)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(33), new C1OS(36), new C1OS(37)), 2))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(0), new C1OS(4), new C1OS(5), new C1OS(7), new C1OS(8), new C1OS(9), new C1OS(10)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(14), new C1OS(16), new C1OS(17), new C1OS(19), new C1OS(20), new C1OS(21), new C1OS(28)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(34), new C1OS(35), new C1OS(38)), 2))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(2), new C1OS(6), new C1OS(7)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(21), new C1OS(25), new C1OS(26)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(36), new C1OS(37)), 2))), new C03R("com.facebook.orca.threadview.events.OnNewLoaderResult", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(4), new C1OS(5)), 0), new C1OT(AbstractC16250gj.A1H(new C1OS(20), new C1OS(21), new C1OS(23)), 1), new C1OT(AbstractC16250gj.A1H(new C1OS(34), new C1OS(35), new C1OS(38)), 2))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(7)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(10)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(10)), 0))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadForegrounded", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadBackgrounded", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnOldMessagesRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.orca.threadview.events.OnMessageListChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(19)), 1))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(24)), 1))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(24)), 1))), new C03R("com.facebook.xapp.messaging.events.common.lifecycle.OnPause", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(33)), 2))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(34)), 2))), new C03R("com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(35)), 2))), new C03R("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(37)), 2))), new C03R("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadDestroyed", new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(37)), 2))));
    public C6VW A00;
    public C135066Vc A01;
    public C6VX A02;
    public C39641oA A03;
    public C28404DZp A04;
    public C135056Vb A05;
    public C39661oC A06;
    public C6VY A07;
    public C6VU A08;
    public C135076Vd A09;
    public C6VV A0A;
    public C135086Ve A0B;
    public C135046Va A0C;
    public C6VZ A0D;
    public final FbUserSession A0E;
    public final InterfaceC162517ir A0F;
    public final InterfaceC141096ir A0G;
    public final InterfaceC164467mE A0H;
    public final InterfaceC165037nE A0I;
    public final EAJ A0J;
    public final InterfaceC163717ku A0K;
    public final InterfaceC164967n3 A0L;
    public final InterfaceC162617j1 A0M;
    public final InterfaceC875945w A0N;

    public C6VT(FbUserSession fbUserSession, InterfaceC162517ir interfaceC162517ir, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC164967n3 interfaceC164967n3, InterfaceC162617j1 interfaceC162617j1, InterfaceC875945w interfaceC875945w) throws Throwable {
        this.A0H = interfaceC164467mE;
        this.A0E = fbUserSession;
        this.A0J = eaj;
        this.A0K = interfaceC163717ku;
        this.A0M = interfaceC162617j1;
        this.A0F = interfaceC162517ir;
        this.A0L = interfaceC164967n3;
        this.A0N = interfaceC875945w;
        this.A0G = interfaceC141096ir;
        this.A0I = interfaceC165037nE;
        C6VU c6vu = new C6VU(interfaceC164467mE.getContext(), fbUserSession, interfaceC162517ir, interfaceC141096ir, interfaceC164467mE, interfaceC165037nE, eaj, interfaceC163717ku, interfaceC162617j1, interfaceC875945w);
        C186618qK c186618qK = new C186618qK(this, 35);
        C1OX c1ox = new C1OX(c6vu);
        c186618qK.invoke(c1ox);
        C4HH c4hh = c1ox.A00;
        ArrayList arrayList = c1ox.A02;
        ArrayList arrayList2 = c1ox.A01;
        this.A08 = (C6VU) c4hh;
        Object obj = arrayList.get(0);
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.threadview.environment.events.controller.config.ThreadViewUiThreadQueueConfig");
        } else {
            this.A0A = (C6VV) obj;
            Object obj2 = arrayList.get(1);
            if (obj2 == null) {
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.threadview.environment.events.controller.config.ThreadViewCriticalPathAwareBackgroundQueueConfig");
            } else {
                this.A07 = (C6VY) obj2;
                Object obj3 = arrayList.get(2);
                if (obj3 == null) {
                    C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messaging.threadview.environment.events.controller.config.ThreadViewLoggingQueueConfig");
                } else {
                    this.A09 = (C135076Vd) obj3;
                    Object obj4 = arrayList2.get(3);
                    if (obj4 == null) {
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.messaging.business.businesschatdisclosure.eventhandler.BusinessChatDisclosureThreadEventHandlerConfig");
                    } else {
                        this.A00 = (C6VW) obj4;
                        Object obj5 = arrayList2.get(4);
                        if (obj5 == null) {
                            C24750yX.A0K(obj5, "null cannot be cast to non-null type com.facebook.messaging.lockchat.handler.LockedChatEventHandlerConfig");
                        } else {
                            this.A03 = (C39641oA) obj5;
                            Object obj6 = arrayList2.get(6);
                            if (obj6 == null) {
                                C24750yX.A0K(obj6, "null cannot be cast to non-null type com.facebook.messaging.cutover.invalidsendshandler.InvalidSendsEventHandlerConfig");
                            } else {
                                this.A02 = (C6VX) obj6;
                                Object obj7 = arrayList2.get(7);
                                String str = "null cannot be cast to non-null type com.facebook.messaging.reciprocity.handler.ReciprocityRapidFeedbackSurveyEventHandlerConfig";
                                if (obj7 != null) {
                                    this.A06 = (C39661oC) obj7;
                                    obj7 = arrayList2.get(11);
                                    str = "null cannot be cast to non-null type com.facebook.messaging.magicwords.eventhandler.DefaultMagicWordsConfig";
                                    if (obj7 != null) {
                                        this.A04 = (C28404DZp) obj7;
                                        obj7 = arrayList2.get(16);
                                        str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.unknowncontact.messagerequests.invitemodel.nux.InviteModelNuxEventHandlerConfig";
                                        if (obj7 != null) {
                                            this.A0D = (C6VZ) obj7;
                                            obj7 = arrayList2.get(17);
                                            str = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.safetyinterventionplatform.launcher.SafetyInterventionsOrcaEventHandlerConfig";
                                            if (obj7 != null) {
                                                this.A0C = (C135046Va) obj7;
                                                obj7 = arrayList2.get(24);
                                                str = "null cannot be cast to non-null type com.facebook.messaging.msys.thread.nux.ThreadDetailsNuxOrcaHandlerConfig";
                                                if (obj7 != null) {
                                                    this.A05 = (C135056Vb) obj7;
                                                    obj7 = arrayList2.get(25);
                                                    str = "null cannot be cast to non-null type com.facebook.messaging.creatormessaging.nux.receiver.handler.CreatorInitiatedMessageRequestEventHandlerConfig";
                                                    if (obj7 != null) {
                                                        this.A01 = (C135066Vc) obj7;
                                                        obj7 = arrayList2.get(37);
                                                        str = "null cannot be cast to non-null type com.facebook.messaging.threadview.viewport.eventhandler.ThreadMessageViewPortEventHandlerConfig";
                                                        if (obj7 != null) {
                                                            this.A0B = (C135086Ve) obj7;
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0K(obj7, str);
                            }
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        InterfaceC89224Eb interfaceC89224Eb;
        if (i == 0) {
            interfaceC89224Eb = this.A0A;
        } else if (i == 1) {
            interfaceC89224Eb = this.A07;
        } else {
            if (i != 2) {
                throw C18N.A16();
            }
            interfaceC89224Eb = this.A09;
        }
        return interfaceC89224Eb.AnB();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 39;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A0O.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 3;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        InterfaceC30531Og c141586jr;
        InterfaceC30531Og aki;
        InterfaceC30531Og interfaceC30531Og;
        InterfaceC30531Og c28440Dad;
        InterfaceC30531Og interfaceC30531Og2;
        InterfaceC30531Og akk;
        InterfaceC30531Og c28428DaL;
        InterfaceC30531Og daY;
        InterfaceC30531Og c181128ff;
        InterfaceC30531Og c181008fR;
        if (i == 0) {
            C6VU c6vu = this.A08;
            c141586jr = new C141226jA(c6vu.A01, c6vu.A00);
        } else if (i == 1) {
            C6VU c6vu2 = this.A08;
            c141586jr = new C141236jB(c6vu2.A01, c6vu2.A00);
        } else if (i == 2) {
            C6VU c6vu3 = this.A08;
            c141586jr = new C181118fe(c6vu3.A00, c6vu3.A01, c6vu3.A04);
        } else {
            if (i == 3) {
                if (AbstractC119615kT.A00()) {
                    C6VU c6vu4 = this.A08;
                    c181008fR = new C181008fR(c6vu4.A01, c6vu4.A02, c6vu4.A04);
                } else {
                    c181008fR = C40071ov.A00;
                }
                return c181008fR;
            }
            if (i == 4) {
                return this.A03.isEnabled() ? new C28421DaD(this.A08.A02) : C40071ov.A00;
            }
            if (i == 5) {
                final InterfaceC875945w interfaceC875945w = this.A08.A06;
                c141586jr = new InterfaceC30531Og(interfaceC875945w) { // from class: X.8hx
                    public ThreadSummary A00;
                    public C28051Cd A01;
                    public C28051Cd A02;
                    public C28051Cd A03;
                    public boolean A04;
                    public final C273418w A05;
                    public final InterfaceC875945w A06;

                    {
                        C24750yX.A0G(interfaceC875945w, 1);
                        this.A06 = interfaceC875945w;
                        this.A05 = C273518x.A00(65663);
                    }

                    @Override // p000X.InterfaceC30531Og
                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                        C28051Cd c28051Cd;
                        C28051Cd c28051Cd2;
                        C28051Cd c28051Cd3;
                        ThreadKey threadKey;
                        String strValueOf;
                        ThreadKey threadKey2;
                        String strValueOf2;
                        ThreadKey threadKey3;
                        String strValueOf3;
                        C24750yX.A0G(interfaceC872644c, 0);
                        C24750yX.A0G(str, 1);
                        if (!str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
                            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                                throw C18P.A0c(str);
                            }
                            this.A04 = false;
                            ThreadSummary threadSummary = this.A00;
                            if (threadSummary == null || (c28051Cd = this.A03) == null) {
                                return;
                            }
                            C0M4 c0m4 = this.A05.A00;
                            C48c c48cA0U = C18P.A0U(c0m4);
                            c48cA0U.CkB(c28051Cd, threadSummary.A0C);
                            c48cA0U.commit();
                            C28051Cd c28051Cd4 = this.A02;
                            if (c28051Cd4 != null) {
                                C48c c48cA0U2 = C18P.A0U(c0m4);
                                c48cA0U2.CkF(c28051Cd4, threadSummary.A1p);
                                c48cA0U2.commit();
                                return;
                            }
                            return;
                        }
                        OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
                        C24750yX.A0G(onNewLoaderResult, 0);
                        ThreadSummary threadSummary2 = onNewLoaderResult.A00.A03;
                        this.A00 = threadSummary2;
                        C28051Cd c28051Cd5 = null;
                        if (threadSummary2 == null || (threadKey3 = threadSummary2.A0i) == null || (strValueOf3 = String.valueOf(threadKey3.A0w())) == null) {
                            c28051Cd2 = null;
                        } else {
                            C28051Cd c28051Cd6 = C1DM.A5F;
                            C4JC c4jcA06 = C1DM.A46.A06(Uri.encode(strValueOf3)).A06("/last_opened_thread_timestamp_ms");
                            C24750yX.A0C(c4jcA06);
                            c28051Cd2 = (C28051Cd) c4jcA06;
                        }
                        this.A03 = c28051Cd2;
                        ThreadSummary threadSummary3 = this.A00;
                        if (threadSummary3 == null || (threadKey2 = threadSummary3.A0i) == null || (strValueOf2 = String.valueOf(threadKey2.A0w())) == null) {
                            c28051Cd3 = null;
                        } else {
                            C28051Cd c28051Cd7 = C1DM.A5F;
                            C4JC c4jcA062 = C1DM.A46.A06(Uri.encode(strValueOf2)).A06("/last_message_id");
                            C24750yX.A0C(c4jcA062);
                            c28051Cd3 = (C28051Cd) c4jcA062;
                        }
                        this.A02 = c28051Cd3;
                        ThreadSummary threadSummary4 = this.A00;
                        if (threadSummary4 != null && (threadKey = threadSummary4.A0i) != null && (strValueOf = String.valueOf(threadKey.A0w())) != null) {
                            C28051Cd c28051Cd8 = C1DM.A5F;
                            C4JC c4jcA063 = C1DM.A46.A06(Uri.encode(strValueOf)).A06("/has_unread_messages");
                            C24750yX.A0C(c4jcA063);
                            c28051Cd5 = (C28051Cd) c4jcA063;
                        }
                        this.A01 = c28051Cd5;
                        ThreadSummary threadSummary5 = this.A00;
                        if (threadSummary5 == null || c28051Cd5 == null) {
                            return;
                        }
                        boolean zA0H = C2P5.A0H(threadSummary5);
                        if (zA0H) {
                            InterfaceC875945w interfaceC875945w2 = this.A06;
                            ThreadKey threadKey4 = threadSummary5.A0i;
                            C24750yX.A0C(threadKey4);
                            interfaceC875945w2.Cjl(new OnUnreadMessageDetected(threadKey4, C144826pS.A08));
                        }
                        if (this.A04) {
                            return;
                        }
                        ((FbSharedPreferences) this.A05.A00.get()).edit().putBoolean(c28051Cd5, zA0H).commit();
                        this.A04 = true;
                    }
                };
            } else {
                if (i == 6) {
                    if (this.A02.isEnabled()) {
                        C6VU c6vu5 = this.A08;
                        c181128ff = new C181128ff(c6vu5.A01, c6vu5.A02);
                    } else {
                        c181128ff = C40071ov.A00;
                    }
                    return c181128ff;
                }
                if (i == 7) {
                    if (this.A06.isEnabled()) {
                        C6VU c6vu6 = this.A08;
                        daY = new DaY(c6vu6.A01, c6vu6.A00);
                    } else {
                        daY = C40071ov.A00;
                    }
                    return daY;
                }
                if (i == 8) {
                    C6VU c6vu7 = this.A08;
                    c141586jr = new C181018fS(c6vu7.A01, c6vu7.A03, c6vu7.A04);
                } else if (i == 9) {
                    c141586jr = new AKG(this.A08.A00);
                } else if (i == 10) {
                    c141586jr = new C6XF();
                } else {
                    if (i == 11) {
                        C28404DZp c28404DZp = this.A04;
                        if (c28404DZp.isEnabled()) {
                            C6VU c6vu8 = this.A08;
                            c28428DaL = new C28428DaL(c6vu8.A00, c6vu8.A01, c28404DZp);
                        } else {
                            c28428DaL = C40071ov.A00;
                        }
                        return c28428DaL;
                    }
                    if (i == 12) {
                        C6VU c6vu9 = this.A08;
                        c141586jr = new C22757Ar8(c6vu9.A01, c6vu9.A00);
                    } else if (i == 13) {
                        C6VU c6vu10 = this.A08;
                        c141586jr = new C141806kE(c6vu10.A01, c6vu10.A00);
                    } else if (i == 14) {
                        C6VU c6vu11 = this.A08;
                        c141586jr = new C1924395n(c6vu11.A01, c6vu11.A00);
                    } else if (i == 15) {
                        C6VU c6vu12 = this.A08;
                        c141586jr = new C141826kG(c6vu12.A01, c6vu12.A00);
                    } else {
                        if (i == 16) {
                            if (this.A0D.isEnabled()) {
                                C6VU c6vu13 = this.A08;
                                akk = new AKK(c6vu13.A00, c6vu13.A01, c6vu13.A04);
                            } else {
                                akk = C40071ov.A00;
                            }
                            return akk;
                        }
                        if (i == 17) {
                            if (this.A0C.isEnabled()) {
                                C6VU c6vu14 = this.A08;
                                final Context context = c6vu14.A00;
                                final FbUserSession fbUserSession = c6vu14.A01;
                                final InterfaceC163717ku interfaceC163717ku = c6vu14.A04;
                                interfaceC30531Og2 = new InterfaceC30531Og(context, fbUserSession, interfaceC163717ku) { // from class: X.95x
                                    public final C141726k5 A00;
                                    public final Context A01;
                                    public final FbUserSession A02;
                                    public final InterfaceC163717ku A03;

                                    {
                                        C24750yX.A0G(interfaceC163717ku, 3);
                                        this.A01 = context;
                                        this.A02 = fbUserSession;
                                        this.A03 = interfaceC163717ku;
                                        C273318u.A00(66646).get();
                                        this.A00 = new C141726k5(context, interfaceC163717ku.BH4(), fbUserSession);
                                    }

                                    @Override // p000X.InterfaceC30531Og
                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                        C24750yX.A0I(interfaceC872644c, str);
                                        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                                            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                                                throw C18P.A0c(str);
                                            }
                                            this.A00.A01();
                                            return;
                                        }
                                        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                                        C24750yX.A0G(onThreadOpened, 0);
                                        C02M.A05("SafetyInterventionsOrcaEventHandler.onThreadOpened", 822912500);
                                        try {
                                            this.A00.A02(onThreadOpened.A01);
                                            C02M.A00(-166337536);
                                        } catch (Throwable th) {
                                            C02M.A00(292144812);
                                            throw th;
                                        }
                                    }
                                };
                            } else {
                                interfaceC30531Og2 = C40071ov.A00;
                            }
                            return interfaceC30531Og2;
                        }
                        if (i == 18) {
                            final FbUserSession fbUserSession2 = this.A08.A01;
                            c141586jr = new InterfaceC30531Og(fbUserSession2) { // from class: X.95o
                                public final FbUserSession A00;

                                {
                                    this.A00 = fbUserSession2;
                                }

                                @Override // p000X.InterfaceC30531Og
                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                    C24750yX.A0I(interfaceC872644c, str);
                                    if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                                        throw C18P.A0c(str);
                                    }
                                    OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                                    C24750yX.A0G(onThreadOpened, 0);
                                    if (ThreadKey.A0q(onThreadOpened.A01)) {
                                        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36323775372874387L)) {
                                            BusinessChatTitleBarSubtitleComponentImpl.A03 = null;
                                        }
                                    }
                                }
                            };
                        } else if (i == 19) {
                            C6VU c6vu15 = this.A08;
                            c141586jr = new C141746k7(c6vu15.A01, c6vu15.A00);
                        } else if (i == 20) {
                            c141586jr = new AnonymousClass967(this.A08.A04);
                        } else if (i == 21) {
                            final FbUserSession fbUserSession3 = this.A08.A01;
                            c141586jr = new InterfaceC30531Og(fbUserSession3) { // from class: X.95p
                                public boolean A00;
                                public boolean A01;
                                public boolean A02;
                                public final FbUserSession A03;

                                {
                                    this.A03 = fbUserSession3;
                                }

                                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                                @Override // p000X.InterfaceC30531Og
                                public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                    boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
                                    switch (str.hashCode()) {
                                        case -1991585123:
                                            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                                                OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                                                C24750yX.A0G(onThreadOpened, 0);
                                                this.A01 = onThreadOpened.A01.A1J();
                                                return;
                                            }
                                            break;
                                        case -1976370007:
                                            if (str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
                                                OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
                                                C24750yX.A0G(onNewLoaderResult, 0);
                                                if (this.A01 && this.A02 && !this.A00) {
                                                    FbUserSession fbUserSession4 = this.A03;
                                                    if (C2TH.A0B(onNewLoaderResult.A00.A03)) {
                                                        if (C18N.A1V(C1DO.A0A, AbstractC165637oT.A0d(), 36318990788279134L)) {
                                                            C199919cl c199919cl = (C199919cl) AbstractC29061Hl.A06(fbUserSession4, 66906);
                                                            int i2 = c199919cl.A01.getInt("thread_impression_count_for_tooltip", 0);
                                                            if (i2 <= 6) {
                                                                C06F c06fAQD = c199919cl.A01.AQD();
                                                                c06fAQD.A08("thread_impression_count_for_tooltip", i2 + 1);
                                                                c06fAQD.A0D();
                                                            }
                                                            this.A00 = zA0Q;
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            break;
                                        case 120335550:
                                            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                                                this.A02 = zA0Q;
                                                return;
                                            }
                                            break;
                                        case 875530260:
                                            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                                                this.A02 = false;
                                                return;
                                            }
                                            break;
                                        case 1956440992:
                                            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                                                this.A01 = false;
                                                this.A02 = false;
                                                this.A00 = false;
                                                return;
                                            }
                                            break;
                                    }
                                    throw C18P.A0c(str);
                                }
                            };
                        } else if (i == 22) {
                            C6VU c6vu16 = this.A08;
                            c141586jr = new C22758Ar9(c6vu16.A01, c6vu16.A04);
                        } else if (i == 23) {
                            C6VU c6vu17 = this.A08;
                            c141586jr = new C22762ArD(c6vu17.A01, c6vu17.A02, c6vu17.A04);
                        } else {
                            if (i == 24) {
                                if (this.A05.isEnabled()) {
                                    C6VU c6vu18 = this.A08;
                                    c28440Dad = new C28440Dad(c6vu18.A00, c6vu18.A01, c6vu18.A04);
                                } else {
                                    c28440Dad = C40071ov.A00;
                                }
                                return c28440Dad;
                            }
                            if (i == 25) {
                                if (this.A01.isEnabled()) {
                                    C6VU c6vu19 = this.A08;
                                    final Context context2 = c6vu19.A00;
                                    final FbUserSession fbUserSession4 = c6vu19.A01;
                                    final InterfaceC163717ku interfaceC163717ku2 = c6vu19.A04;
                                    interfaceC30531Og = new InterfaceC30531Og(context2, fbUserSession4, interfaceC163717ku2) { // from class: X.95q
                                        public final Context A00;
                                        public final FbUserSession A01;
                                        public final C273418w A02;
                                        public final InterfaceC163717ku A03;

                                        {
                                            C24750yX.A0G(interfaceC163717ku2, 3);
                                            this.A00 = context2;
                                            this.A01 = fbUserSession4;
                                            this.A03 = interfaceC163717ku2;
                                            this.A02 = C273318u.A00(67871);
                                        }

                                        @Override // p000X.InterfaceC30531Og
                                        public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                            C24750yX.A0I(interfaceC872644c, str);
                                            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                                                if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                                                    throw C18P.A0c(str);
                                                }
                                                ((C141756k8) C273418w.A0D(this.A02)).A00 = false;
                                                return;
                                            }
                                            OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                                            C24750yX.A0G(onThreadOpened, 0);
                                            ((C141756k8) C273418w.A0D(this.A02)).A00(this.A00, this.A03.BH4(), this.A01, onThreadOpened.A01);
                                        }
                                    };
                                } else {
                                    interfaceC30531Og = C40071ov.A00;
                                }
                                return interfaceC30531Og;
                            }
                            if (i == 26) {
                                C6VU c6vu20 = this.A08;
                                final Context context3 = c6vu20.A00;
                                final FbUserSession fbUserSession5 = c6vu20.A01;
                                final InterfaceC163717ku interfaceC163717ku3 = c6vu20.A04;
                                c141586jr = new InterfaceC30531Og(context3, fbUserSession5, interfaceC163717ku3) { // from class: X.95r
                                    public final Context A00;
                                    public final FbUserSession A01;
                                    public final C273418w A02;
                                    public final InterfaceC163717ku A03;

                                    {
                                        C24750yX.A0G(interfaceC163717ku3, 3);
                                        this.A00 = context3;
                                        this.A01 = fbUserSession5;
                                        this.A03 = interfaceC163717ku3;
                                        this.A02 = C273318u.A00(67874);
                                    }

                                    @Override // p000X.InterfaceC30531Og
                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                        C24750yX.A0I(interfaceC872644c, str);
                                        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                                            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                                                throw C18P.A0c(str);
                                            }
                                            ((C141766k9) C273418w.A0D(this.A02)).A00 = false;
                                            return;
                                        }
                                        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                                        C24750yX.A0G(onThreadOpened, 0);
                                        Context context4 = this.A00;
                                        FbUserSession fbUserSession6 = this.A01;
                                        ThreadKey threadKey = onThreadOpened.A01;
                                        C0X0 c0x0BH4 = this.A03.BH4();
                                        Object objA0D = C273418w.A0D(this.A02);
                                        C24750yX.A0G(objA0D, 4);
                                        ((C5Rw) AbstractC272018e.A07(context4, 99300)).A02(threadKey).A03(new C190788yZ(0, context4, c0x0BH4, fbUserSession6, objA0D));
                                    }
                                };
                            } else if (i == 27) {
                                final Context context4 = this.A08.A00;
                                c141586jr = new InterfaceC30531Og(context4) { // from class: X.95s
                                    public final Context A00;

                                    {
                                        this.A00 = context4;
                                    }

                                    @Override // p000X.InterfaceC30531Og
                                    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
                                        C24750yX.A0I(interfaceC872644c, str);
                                        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                                            throw C18P.A0c(str);
                                        }
                                        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                                        C24750yX.A0G(onThreadOpened, 0);
                                        if (onThreadOpened.A01.A1H()) {
                                            C33901cz c33901cz = onThreadOpened.A02;
                                            Long l = (Long) c33901cz.A02(AbstractC93724aA.A00(1058), null);
                                            AbstractC202329im.A00(this.A00, (EnumC28021Bz) c33901cz.A01(EnumC28021Bz.class), l);
                                        }
                                    }
                                };
                            } else if (i == 28) {
                                C6VU c6vu21 = this.A08;
                                c141586jr = new C22760ArB(c6vu21.A00, c6vu21.A05);
                            } else if (i == 29) {
                                C6VU c6vu22 = this.A08;
                                c141586jr = new C171747zw(c6vu22.A00, c6vu22.A01, (InterfaceC90084Ig) c6vu22.A04);
                            } else if (i == 30) {
                                C6VU c6vu23 = this.A08;
                                c141586jr = new C141856kJ(c6vu23.A01, c6vu23.A00);
                            } else if (i == 31) {
                                c141586jr = new C141876kL(this.A08.A01);
                            } else if (i == 32) {
                                C6VU c6vu24 = this.A08;
                                c141586jr = new C22761ArC(c6vu24.A01, c6vu24.A00);
                            } else if (i == 33) {
                                c141586jr = new C141606jt();
                            } else if (i == 34) {
                                c141586jr = new C22759ArA(this.A08.A00);
                            } else if (i == 35) {
                                c141586jr = new C141656jy(this.A08.A01);
                            } else if (i == 36) {
                                C6VU c6vu25 = this.A08;
                                c141586jr = new C141636jw(c6vu25.A01, c6vu25.A00);
                            } else {
                                if (i == 37) {
                                    if (this.A0B.isEnabled()) {
                                        C6VU c6vu26 = this.A08;
                                        aki = new AKI(c6vu26.A01, c6vu26.A00);
                                    } else {
                                        aki = C40071ov.A00;
                                    }
                                    return aki;
                                }
                                if (i != 38) {
                                    throw new C0zg();
                                }
                                C6VU c6vu27 = this.A08;
                                c141586jr = new C141586jr(c6vu27.A01, c6vu27.A00);
                            }
                        }
                    }
                }
            }
        }
        return c141586jr;
    }
}
