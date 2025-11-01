package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.FastMessageReactionsPanelView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.rtc.launch.CallStartOutcome;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8zB */
/* loaded from: classes5.dex */
public final class C191138zB implements C4LW {

    /* renamed from: $t */
    public final int f595$t;
    public final Object A00;

    @NeverInline
    public C191138zB(Object obj, int i) {
        this.f595$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f595$t) {
            case 3:
                DialogInterfaceOnClickListenerC21084A6i dialogInterfaceOnClickListenerC21084A6i = (DialogInterfaceOnClickListenerC21084A6i) this.A00;
                C6WP c6wp = (C6WP) dialogInterfaceOnClickListenerC21084A6i.A00;
                NLB nlb = (NLB) c6wp.A06.get();
                FbUserSession fbUserSession = (FbUserSession) dialogInterfaceOnClickListenerC21084A6i.A02;
                ML0 ml0 = ML0.FAIL;
                ML2 ml2 = ML2.MARK_AS_SHIPPED;
                McomThreadIds mcomThreadIds = (McomThreadIds) dialogInterfaceOnClickListenerC21084A6i.A03;
                nlb.A02(fbUserSession, ml0, ml2, mcomThreadIds, null, "mas_update_invoice");
                ((C135256Vv) c6wp.A07.get()).A05(AbstractC93724aA.A00(1374), mcomThreadIds.A05);
                C23061AwO c23061AwOA04 = ((C93784aG) c6wp.A05.get()).A04((Context) dialogInterfaceOnClickListenerC21084A6i.A01);
                c23061AwOA04.A0M(2132025206);
                c23061AwOA04.A05(2132025205);
                c23061AwOA04.A0A(null);
                c23061AwOA04.A0L().show();
                break;
            case 4:
                AbstractC165607oQ.A1D((Context) this.A00, 2132026173, 0);
                break;
            case 6:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A02("RosterSheetPresenter", "Failed to get list of admins through msys", th, new Object[0]);
                C176308Kz c176308Kz = (C176308Kz) this.A00;
                C208259uf c208259ufA00 = C176308Kz.A00(c176308Kz);
                RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                c208259ufA00.A05 = regularImmutableSet;
                C2N6.A07(regularImmutableSet, "threadAdminIds");
                C186868qk.A00(c208259ufA00, c176308Kz);
                break;
            case 7:
                C24750yX.A0G(th, 0);
                C273418w.A0G(((C201179gc) this.A00).A02);
                break;
            case 9:
                C273418w.A0C(((C207099s2) this.A00).A01).markerEnd(38273029, (short) 3);
                break;
            case 11:
                C24750yX.A0G(th, 0);
                C8BQ.A00(String.valueOf(th.getMessage()), ((C80113nm) this.A00).A00);
                C78343kV.A03.A05("RtcLauncherImpl", "Call start attempt failed. Dispatching PreCallState.Aborted", new Object[0]);
                break;
            case 12:
                C24750yX.A0G(th, 0);
                ((InterfaceC22230Ai8) this.A00).ATA(th.getMessage());
                break;
            case 13:
                C24750yX.A0G(th, 0);
                ((InterfaceC09350Kg) this.A00).resumeWith(new C0AK(th));
                break;
            case 15:
                ((AbstractC62992t9) this.A00).set(ImmutableList.m410of());
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x007f  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        RunnableC21492AOu runnableC21492AOu;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht42;
        HT4 ht43;
        L6A l6a;
        String uri;
        Integer num;
        HT4 ht44;
        HT4 ht4A0F;
        HT4 ht4A0J2;
        HT4 ht45;
        C194729Gm c194729Gm;
        AbstractC62992t9 abstractC62992t9;
        ImmutableList immutableListM410of;
        switch (this.f595$t) {
            case 0:
                MediaResource mediaResource = (MediaResource) obj;
                if (mediaResource != null) {
                    C137346c8 c137346c8 = (C137346c8) this.A00;
                    OneLineComposerView oneLineComposerView = c137346c8.A00;
                    EBB ebb = c137346c8.A01;
                    if (oneLineComposerView.A0B != null) {
                        if (mediaResource.A03() || !((C146316sN) oneLineComposerView.A1K.get()).A00(oneLineComposerView.A0B, oneLineComposerView.A0m)) {
                            RunnableC21492AOu runnableC21492AOu2 = new RunnableC21492AOu();
                            runnableC21492AOu2.A00 = AbstractC93734aB.A1C(oneLineComposerView);
                            runnableC21492AOu2.A01 = AbstractC93734aB.A1C(mediaResource);
                            runnableC21492AOu = runnableC21492AOu2;
                        } else {
                            ThreadKey threadKey = oneLineComposerView.A0m;
                            RunnableC21493AOv runnableC21493AOv = new RunnableC21493AOv();
                            runnableC21493AOv.A01 = mediaResource;
                            runnableC21493AOv.A02 = AbstractC93734aB.A1C(ebb);
                            runnableC21493AOv.A00 = threadKey;
                            runnableC21492AOu = runnableC21493AOv;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C0M4 c0m4 = oneLineComposerView.A0G;
                        Preconditions.checkNotNull(c0m4);
                        ((C1CI) c0m4.get()).A06(runnableC21492AOu);
                        break;
                    }
                }
                break;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C9FC.class, 1167953613, 1856946432)) != null && (ht42 = (HT4) ht4A0J.A0U(C9FB.class, -1339013684)) != null && (ht43 = (HT4) ht42.A0P(C9FA.class, -1210602490)) != null && (l6a = (L6A) AbstractC165607oQ.A0H(ht43, C119085j7.class, 443297555, 537206042)) != null && (uri = l6a.getUri()) != null) {
                    try {
                        Uri uriA04 = C0C4.A04(uri);
                        if (uriA04 != null) {
                            C41681s6 c41681s6 = ((C206189qF) this.A00).A00;
                            if (c41681s6.A02 != null) {
                                c41681s6.A0T(AbstractC165627oS.A0W(uriA04, 0), "updateState:TypingItemComponent.updateAttributionIconUri");
                                break;
                            }
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        return;
                    }
                }
                break;
            case 2:
                C477828k c477828k = (C477828k) this.A00;
                C186328po c186328po = c477828k.A00;
                if (c186328po != null && (num = (Integer) c186328po.A00) != null && c186328po.A02 != null) {
                    c477828k.A00 = new C186328po((ImmutableList) c186328po.A01, num, AbstractC93734aB.A10());
                    break;
                }
                break;
            case 3:
                DialogInterfaceOnClickListenerC21084A6i dialogInterfaceOnClickListenerC21084A6i = (DialogInterfaceOnClickListenerC21084A6i) this.A00;
                ((NLB) ((C6WP) dialogInterfaceOnClickListenerC21084A6i.A00).A06.get()).A02((FbUserSession) dialogInterfaceOnClickListenerC21084A6i.A02, ML0.SUCCESS, ML2.MARK_AS_SHIPPED, (McomThreadIds) dialogInterfaceOnClickListenerC21084A6i.A03, null, "mas_update_invoice");
                break;
            case 4:
                List list = (List) obj;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((DownloadedMedia) it.next()).A01 != C0RG.A0C) {
                            break;
                        }
                    }
                    AbstractC165607oQ.A1D((Context) this.A00, 2132026173, 0);
                    break;
                }
                break;
            case 5:
                Map map = (Map) obj;
                if (map != null) {
                    for (C9Uo c9Uo : ((FastMessageReactionsPanelView) this.A00).A0k) {
                        if (map.get(c9Uo.A0D) != null) {
                            c9Uo.A00((C55J) map.get(c9Uo.A0D));
                        }
                    }
                    break;
                }
                break;
            case 6:
                ImmutableSet immutableSet = (ImmutableSet) obj;
                C176308Kz c176308Kz = (C176308Kz) this.A00;
                C208259uf c208259ufA00 = C176308Kz.A00(c176308Kz);
                if (immutableSet == null || immutableSet.isEmpty()) {
                    immutableSet = RegularImmutableSet.A05;
                } else {
                    C273418w.A0G(c176308Kz.A0C);
                    if (!C18N.A1X(C1CO.A0A(c176308Kz.A01), 36314743057621776L)) {
                    }
                }
                c208259ufA00.A05 = immutableSet;
                C2N6.A07(immutableSet, "threadAdminIds");
                C186868qk.A00(c208259ufA00, c176308Kz);
                break;
            case 7:
                C273418w.A0G(((C201179gc) this.A00).A02);
                break;
            case 8:
                InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) obj;
                C197369Rj c197369Rj = (C197369Rj) this.A00;
                if (!C24750yX.areEqual(interfaceC78183kB, c197369Rj.A0D)) {
                    c197369Rj.A0D = interfaceC78183kB;
                    C197369Rj.A00(c197369Rj, AbstractC165637oT.A0k(c197369Rj.A06));
                    break;
                }
                break;
            case 9:
                C273418w.A0C(((C207099s2) this.A00).A01).markerEnd(38273029, (short) 2);
                break;
            case 10:
                List list2 = (List) obj;
                C35961gv c35961gv = (C35961gv) this.A00;
                c35961gv.A02 = list2;
                if (list2 != null && !list2.isEmpty()) {
                    C36051h5 c36051h5 = c35961gv.A00;
                    if (c36051h5 != null) {
                        c36051h5.AEA();
                    }
                    C35961gv.A02(c35961gv);
                    break;
                }
                break;
            case 11:
                CallStartOutcome callStartOutcome = (CallStartOutcome) obj;
                C24750yX.A0G(callStartOutcome, 0);
                if (callStartOutcome.A00 != C8BI.A03) {
                    Function1 function1 = ((C80113nm) this.A00).A00;
                    String str = callStartOutcome.A01;
                    if (str == null) {
                        str = "UserAborted";
                    }
                    C8BQ.A00(str, function1);
                    C78343kV.A03.A05("RtcLauncherImpl", "Call start attempt aborted. Dispatching PreCallState.Aborted", new Object[0]);
                    break;
                }
                break;
            case 12:
                CallStartOutcome callStartOutcome2 = (CallStartOutcome) obj;
                C24750yX.A0G(callStartOutcome2, 0);
                if (callStartOutcome2.A00 != C8BI.A03) {
                    ((InterfaceC22230Ai8) this.A00).ATA(callStartOutcome2.A01);
                    break;
                }
                break;
            case 13:
                C24750yX.A0G(obj, 0);
                ((InterfaceC09350Kg) this.A00).resumeWith(obj);
                break;
            case 14:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null && (ht44 = (HT4) abstractC1519679d2.A03) != null && (ht4A0F = AbstractC165607oQ.A0F(ht44, C9GU.class, -1336343134)) != null && (ht4A0J2 = C18N.A0J(ht4A0F, C9GT.class, 92645877, 1504484782)) != null && (ht45 = (HT4) ht4A0J2.A0N(C9GS.class, -1921096377)) != null && (c194729Gm = (C194729Gm) ht45.A0L(-1726825359, C194729Gm.class, -336840731)) != null) {
                    ((InterfaceC22027AeP) this.A00).CY0(c194729Gm);
                    break;
                }
                break;
            default:
                List list3 = (List) obj;
                if (list3 == null || list3.isEmpty()) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    immutableListM410of = ImmutableList.copyOf((Collection) list3);
                }
                abstractC62992t9.set(immutableListM410of);
                break;
        }
    }
}
