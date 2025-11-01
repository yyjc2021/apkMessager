package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.xma.template.plugins.core.cta.botfeedback.SendBotFeedbackCtaHandler;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.tigon.TigonErrorException;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sM */
/* loaded from: classes5.dex */
public final class C8sM implements C4LW {

    /* renamed from: $t */
    public final int f522$t;
    public final Object A00;

    @NeverInline
    public C8sM(Object obj, int i) {
        this.f522$t = i;
        this.A00 = obj;
    }

    public static void A00(Object obj, Object obj2) {
        C40531pn c40531pn;
        InterfaceC22336Ajx interfaceC22336AjxA03;
        String str;
        C8sM c8sM = (C8sM) obj;
        C8FE c8fe = (C8FE) obj2;
        if (c8fe == null) {
            throw AnonymousClass001.A0O();
        }
        int iOrdinal = c8fe.ordinal();
        boolean z = true;
        if (iOrdinal == 0) {
            C8BY c8by = (C8BY) c8sM.A00;
            InterfaceC22224Ai1 interfaceC22224Ai1A01 = C8oM.A01(C8BY.A02(c8by));
            c40531pn = c8by.A1W;
            interfaceC22224Ai1A01.BKZ(c40531pn.A0A).Bir("WebrtcUiHandler_acceptCallWithVideo");
            if (c40531pn.A00 != 2) {
                interfaceC22336AjxA03 = C8oM.A03(c40531pn, c8by);
                str = "accept_call_with_video_no_call_to_accept";
            } else {
                C0M4 c0m4 = c8by.A0Z;
                if (((C8JU) c0m4.get()).A03()) {
                    interfaceC22336AjxA03 = C8oM.A03(c40531pn, c8by);
                    Integer num = ((C8JU) c0m4.get()).A01;
                    C24750yX.A0G(num, 0);
                    int iIntValue = num.intValue();
                    str = iIntValue != 1 ? iIntValue != 0 ? "accept_call_with_video_failed_safety_warning_controller" : "accept_call_with_video_failed_blocked_user" : "accept_call_without_video_failed_restricted_user";
                } else {
                    C191188zH.A03((C191188zH) c8by.A1R, "ENGINE", "CALL_ANSWERED", null);
                    C8BY.A0M(c8by, 3);
                    C8LM c8lm = c40531pn.A07;
                    if (c8lm == null) {
                        C8BY.A0R(c8by, "join video conference call: no conference");
                        C8oM.A03(c40531pn, c8by).ATA("joinVideoConferenceCall_no_conference");
                    } else {
                        C8LM.A00(c8lm, new C191328zV(c8lm, true));
                        C8BY.A0D(c8lm, c8by, true);
                        C8BY.A0T(c8by, true);
                    }
                    C8oM.A03(c40531pn, c8by).Bip("WebrtcUiHandler_acceptCallWithVideo", null);
                    z = false;
                }
            }
            interfaceC22336AjxA03.ATA(str);
            z = false;
        } else if (iOrdinal != 2) {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            C8oM.A04((C8BY) c8sM.A00).ATA("accept_call_with_video_permission_declined");
            return;
        } else {
            C8BY c8by2 = (C8BY) c8sM.A00;
            c8by2.A0b();
            c40531pn = c8by2.A1W;
        }
        c40531pn.A0C(z);
    }

    public static void A01(Object obj, Object obj2) {
        HT4 ht4;
        HT4 ht42;
        HT4 ht43;
        HT4 ht44;
        C8sM c8sM = (C8sM) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht42 = (HT4) ht4.A0U(C9ET.class, 1864782006)) == null || ht42.A0t(509082976) == null || (ht43 = (HT4) ht4.A0U(C9ET.class, 1864782006)) == null || ht43.A0t(1902653363) == null || (ht44 = (HT4) ht4.A0U(C9ET.class, 1864782006)) == null || ht44.A0t(715085077) == null) {
            return;
        }
        C180348dv c180348dv = (C180348dv) c8sM.A00;
        HT4 ht45 = (HT4) ht4.A0U(C9ET.class, 1864782006);
        c180348dv.A05 = ht45 != null ? ht45.A0t(509082976) : null;
        HT4 ht46 = (HT4) ht4.A0U(C9ET.class, 1864782006);
        c180348dv.A04 = ht46 != null ? ht46.A0t(1902653363) : null;
        HT4 ht47 = (HT4) ht4.A0U(C9ET.class, 1864782006);
        c180348dv.A02 = ht47 != null ? ht47.A0l() : null;
        HT4 ht48 = (HT4) ht4.A0U(C9ET.class, 1864782006);
        c180348dv.A03 = ht48 != null ? ht48.A0t(715085077) : null;
        c180348dv.A00++;
    }

    public static void A02(Object obj, Object obj2) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0K;
        HT4 ht4A0J2;
        TreeJNI treeJNIA0L;
        Integer numValueOf;
        C8sM c8sM = (C8sM) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C194239Ep.class, -1001679007, -2142093439)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J, C194229Eo.class, -2047482802, 690628418)) == null || (ht4A0J2 = C18N.A0J(ht4A0K, C194219En.class, -1503905936, 1319421505)) == null || (treeJNIA0L = ht4A0J2.A0L(3076010, C194209Em.class, 361671146)) == null || (numValueOf = Integer.valueOf(treeJNIA0L.getIntValue(98662759))) == null) {
            return;
        }
        AbstractC198839aU.A00 = numValueOf.toString();
        C135196Vp c135196Vp = (C135196Vp) c8sM.A00;
        if (c135196Vp != null) {
            c135196Vp.A00();
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f522$t) {
            case 0:
                ((Function1) this.A00).invoke(null);
                return;
            case 1:
                C18960nH.A05(C8Cs.class, "Failed to set camera to null", th);
                return;
            case 2:
                ((C180348dv) this.A00).A00++;
                return;
            case 3:
                C8V1.A01 = false;
                return;
            case 4:
                C24750yX.A0G(th, 0);
                ((C208629vj) this.A00).A00(AbstractC10760Rg.A1C("Exception for unsent message: ", th), !(th instanceof TigonErrorException));
                return;
            case 5:
            default:
                return;
            case 6:
                C24750yX.A0G(th, 0);
                return;
            case 7:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A00).setException(th);
                return;
            case 8:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(null, 1), "updateState:ThreadHeaderMessageActionRowComponent.updateContextLines");
                    return;
                }
                return;
            case 9:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A02("CoplayPlayerSharedState", "Fetch armadillo disclaimer failed", th, new Object[0]);
                return;
            case 10:
                AbstractC165607oQ.A1D(((SendBotFeedbackCtaHandler) this.A00).A00, 2132035621, 1);
                return;
            case 11:
                C5Xv.A00((C5Xv) this.A00, false);
                C5Xv.A02.set(false);
                return;
            case 12:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A06("CryptoFetchThreadImpl", "Failed to convert thread id to threadpk", new Object[0]);
                throw new RuntimeException("Error while getting thread for participants", th);
            case 13:
                C8oM.A04((C8BY) this.A00).ATA("accept_call_with_video_permission_declined_failure");
                return;
            case 14:
                C105674xp c105674xp = (C105674xp) this.A00;
                long j = C105674xp.A04;
                c105674xp.A01.set(4);
                return;
            case 15:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("WebrtcManagerAsync", "Failed to create RTC engine", th);
                C125165uq c125165uq = (C125165uq) this.A00;
                c125165uq.A02.setException(new AWT());
                c125165uq.A0E = C0RG.A00;
                return;
            case 16:
                C18960nH.A0E("CachedSupplier", "Error reading from cached supplier delegate");
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0436  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        TreeJNI treeJNIA0L;
        int i;
        ListenableFuture listenableFuture;
        ArrayList arrayList;
        boolean booleanValue;
        HT4 ht42;
        TreeJNI treeJNIA0L2;
        int intValue;
        HT4 ht43;
        HT4 ht44;
        TreeJNI treeJNIA0L3;
        switch (this.f522$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d, 0);
                Function1 function1 = (Function1) this.A00;
                HT4 ht45 = (HT4) abstractC1519679d.A03;
                function1.invoke(ht45 != null ? AbstractC165607oQ.A0x(ht45, C193859Dd.class, -110388313, 2012092598) : null);
                return;
            case 1:
                InterfaceC22235AiE interfaceC22235AiE = (InterfaceC22235AiE) obj;
                if (interfaceC22235AiE != null) {
                    interfaceC22235AiE.setCamera(null);
                    return;
                }
                return;
            case 2:
                A01(this, obj);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (treeJNIA0L2 = ht42.A0L(-487407151, C194099Eb.class, 1694885274)) == null) {
                    booleanValue = false;
                } else {
                    booleanValue = treeJNIA0L2.getBooleanValue(-2085261067);
                    if (Boolean.valueOf(booleanValue) == null) {
                    }
                }
                C8V1.A01 = booleanValue;
                if (booleanValue) {
                    ((C135196Vp) this.A00).A00();
                    return;
                }
                return;
            case 4:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht43 = (HT4) abstractC1519679d3.A03) == null) {
                    intValue = -1;
                } else {
                    TreeJNI treeJNIA0L4 = ht43.A0L(-612467765, C9F8.class, 984372715);
                    if (treeJNIA0L4 != null && treeJNIA0L4.getBooleanValue(1668643458)) {
                        C208079uG c208079uG = ((C208629vj) this.A00).A00;
                        C181048fV c181048fV = c208079uG.A02;
                        AbstractC93744aC.A0O(c181048fV.A0D).flowEndSuccess(c181048fV.A01);
                        FbUserSession fbUserSession = c208079uG.A01;
                        C34820Gfu c34820Gfu = c181048fV.A03;
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                            c181048fV.A03 = null;
                        }
                        C32138Eze c32138Eze = c208079uG.A04;
                        c32138Eze.A0Y((short) 2, AbstractC63092tJ.A04(c32138Eze).currentMonotonicTimestamp());
                        Context context = c208079uG.A00;
                        Activity activityA00 = C181048fV.A00(context, c181048fV);
                        C1925596a c1925596aA01 = C181048fV.A01(c181048fV);
                        if (C18N.A1X(C273418w.A09(c1925596aA01.A05), 36312595573642587L) && C273418w.A0B(c1925596aA01.A02).Ac7(C1DM.A4g, true) && activityA00 != null && !activityA00.isFinishing() && c181048fV.A05 && (!(context instanceof ContextWrapper) || ((ContextWrapper) context).getBaseContext() != null)) {
                            ThreadSummary threadSummary = c181048fV.A04;
                            if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
                                C1925596a c1925596aA012 = C181048fV.A01(c181048fV);
                                if (c1925596aA012.A00 != null) {
                                    A0P.A00((A0P) C273418w.A0D(c1925596aA012.A04), c1925596aA012.A00, "show");
                                }
                                Resources resources = context.getResources();
                                if (c181048fV.A04 != null) {
                                    C273418w.A0G(c181048fV.A09);
                                    ThreadSummary threadSummary2 = c181048fV.A04;
                                    boolean z = C143016mQ.A00(fbUserSession, threadSummary2 != null ? threadSummary2.A0i : null);
                                    C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c181048fV.A0A)).A04(context);
                                    c23061AwOA04.A0M(z ? 2132021551 : 2132034943);
                                    c23061AwOA04.A0J(resources.getString(z ? 2132021547 : 2132034941));
                                    c23061AwOA04.A0A(new A6e(fbUserSession, c181048fV, 2));
                                    c23061AwOA04.A0B(new DialogInterfaceOnClickListenerC48741NQe(2, fbUserSession, c181048fV, context), 2132026249);
                                    c23061AwOA04.A0L().show();
                                }
                            }
                        }
                        InterfaceC76673fl interfaceC76673fl = c181048fV.A06.A00.A00;
                        C273318u.A06(interfaceC76673fl, 68485);
                        if (!C31481Sx.A00() && c208079uG.A07) {
                            String str = c208079uG.A05;
                            C273318u.A06(interfaceC76673fl, 147741);
                            C24750yX.A0G(str, 1);
                            ((C112695Px) AbstractC272018e.A07(context, 82912)).A05(fbUserSession, new C187208rO(fbUserSession, 5), str);
                        }
                        C272118f.A01(68362);
                        if (c208079uG.A06 && C18N.A1X(C1CO.A08(), 36323560624509246L)) {
                            Message message = c208079uG.A03;
                            ThreadKey threadKey = message.A0V;
                            String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                            String str2 = c208079uG.A05;
                            String str3 = message.A1z;
                            C0X0 c0x0 = c181048fV.A02;
                            C271918d c271918dA00 = C271918d.A00(131714);
                            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.mwb.community_messaging.action_chaining_bottom_sheet");
                            if (strA0g != null && str2 != null && str3 != null && str3.length() != 0) {
                                n3iA0D.A02("thread_id", strA0g);
                                n3iA0D.A02("message_id", str2);
                                n3iA0D.A02("suggested_moderation_actions", str3);
                                if (c0x0 != null) {
                                    C44827L7j.A02(context, c0x0, null, (C44827L7j) c271918dA00.get(), n3iA0D.A00(), 60, 48);
                                }
                            }
                        }
                        Message message2 = c208079uG.A03;
                        ((C6UZ) C273418w.A0D(c181048fV.A08)).A03(fbUserSession, message2);
                        C0M4 c0m4 = c181048fV.A07.A00;
                        if (((C83343tv) c0m4.get()).A0H(message2)) {
                            ImmutableList immutableListA0E = ((C83343tv) c0m4.get()).A0E(message2);
                            C24750yX.A0C(immutableListA0E);
                            C4GG c4ggA0e = C18N.A0e(immutableListA0E);
                            while (c4ggA0e.hasNext()) {
                                MediaResource mediaResource = ((ImageAttachmentData) c4ggA0e.next()).A09;
                                if (mediaResource != null) {
                                    Uri uri = mediaResource.A0G;
                                    Uri uri2 = mediaResource.A0F;
                                    if (uri != null) {
                                        ((C2DT) C273418w.A0D(c181048fV.A0B)).A0G(uri);
                                    }
                                    if (uri2 != null) {
                                        ((C2DT) C273418w.A0D(c181048fV.A0B)).A0G(uri2);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    TreeJNI treeJNIA0L5 = ht43.A0L(-612467765, C9F8.class, 984372715);
                    if (treeJNIA0L5 != null) {
                        intValue = treeJNIA0L5.getIntValue(1635686852);
                    }
                }
                ((C208629vj) this.A00).A00(AbstractC10760Rg.A0V("Server failure for unsent message, error code is: ", intValue), true);
                return;
            case 5:
                A02(this, obj);
                return;
            case 6:
                ((InterfaceC21953AdC) this.A00).CEI();
                return;
            case 7:
                C24750yX.A0G(obj, 0);
                ((AbstractC62992t9) this.A00).set(obj);
                return;
            case 8:
                C24750yX.A0G(obj, 0);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(obj, 1), "updateState:ThreadHeaderMessageActionRowComponent.updateContextLines");
                    return;
                }
                return;
            case 9:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                ((C8QA) this.A00).A04 = (abstractC1519679d4 == null || (ht4 = (HT4) abstractC1519679d4.A03) == null || ht4.A0L(1538498188, C194329Ey.class, 2824155) == null || ((treeJNIA0L = ht4.A0L(1538498188, C194329Ey.class, 2824155)) != null && treeJNIA0L.getTimeValue(888789388) == 0)) ? C0RG.A0C : C0RG.A01;
                return;
            case 10:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null || (ht44 = (HT4) abstractC1519679d5.A03) == null || (treeJNIA0L3 = ht44.A0L(-1498032778, C9GM.class, -1000285403)) == null || !treeJNIA0L3.getBooleanValue(-1867169789)) {
                    return;
                }
                AbstractC165607oQ.A1D(((SendBotFeedbackCtaHandler) this.A00).A00, 2132035622, 1);
                return;
            case 11:
                C5Xv.A00((C5Xv) this.A00, true);
                C5Xv.A02.set(false);
                return;
            case 12:
                Number number = (Number) obj;
                if (number == null) {
                    C78343kV.A03.A06("CryptoFetchThreadImpl", "Failed to convert thread id to threadpk", C18N.A1Z());
                    return;
                }
                C184908mo c184908mo = (C184908mo) this.A00;
                ThreadKey threadKeyA01 = ThreadKey.A01(number.longValue());
                c184908mo.A00.A1W.A04(threadKeyA01);
                C78343kV.A03.A05("MessengerWebrtcUiHandler", "Updating ThreadKey from cryptoThreadFetch. ThreadKey %s.", threadKeyA01.toString());
                return;
            case 13:
                A00(this, obj);
                return;
            case 14:
                C105794y5 c105794y5 = (C105794y5) obj;
                C105674xp c105674xp = (C105674xp) this.A00;
                long j = C105674xp.A04;
                AtomicInteger atomicInteger = c105674xp.A01;
                if (c105794y5 != null) {
                    i = c105794y5.A01.length == 0 ? 3 : 2;
                }
                atomicInteger.set(i);
                c105674xp.A02.set(c105794y5);
                return;
            case 15:
                if (obj == null) {
                    C18960nH.A0E("WebrtcManagerAsync", "Failed to create RTC engine (null engine)");
                    C125165uq c125165uq = (C125165uq) this.A00;
                    c125165uq.A0E = C0RG.A00;
                    c125165uq.A02.cancel(true);
                    c125165uq.A01 = C18N.A0f();
                    c125165uq.A02 = C18N.A0f();
                    return;
                }
                C125165uq c125165uq2 = (C125165uq) this.A00;
                SettableFuture settableFuture = c125165uq2.A02;
                if (((C27U) c125165uq2.A06.A00.get()).A03()) {
                    SettableFuture settableFuture2 = new SettableFuture();
                    settableFuture2.setFuture(new C1FJ(true));
                    listenableFuture = settableFuture2;
                } else {
                    ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(c125165uq2.A05)).submit(new HGB(c125165uq2, 3));
                    C24750yX.A0C(listenableFutureSubmit);
                    listenableFuture = listenableFutureSubmit;
                }
                settableFuture.setFuture(listenableFuture);
                c125165uq2.A0E = C0RG.A0C;
                return;
            case 16:
                List list = (List) obj;
                if (list == null) {
                    throw C18N.A0j();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    linkedHashMap.put(((C167927tO) this.A00).A03.invoke(objPrevious), objPrevious);
                }
                C167927tO c167927tO = (C167927tO) this.A00;
                c167927tO.A00 = linkedHashMap;
                Collection collectionValues = linkedHashMap.values();
                if (collectionValues == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(collectionValues);
                    C0XM.A0D(arrayList);
                }
                c167927tO.A01 = arrayList;
                return;
            case 17:
                C144826pS c144826pS = (C144826pS) obj;
                if (c144826pS != null) {
                    ((C146496sf) this.A00).A0A.A00(c144826pS);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
