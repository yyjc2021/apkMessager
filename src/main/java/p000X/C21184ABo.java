package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.businessthreadinitiator.BusinessThreadInitiatorMetadata;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.ABo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21184ABo implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f760$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C21184ABo(Object obj, Object obj2, int i) {
        this.f760$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c6  */
    @Override // p000X.InterfaceC36287HMn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CQJ(ThreadSummary threadSummary) {
        EnumC28011By enumC28011By;
        Integer num;
        Integer num2;
        String str;
        String str2;
        switch (this.f760$t) {
            case 0:
                ((ScheduledExecutorService) C272118f.A01(16426)).schedule(new RunnableC21554ARe((C171297z7) this.A01, threadSummary), C18N.A0B((C4A5) this.A00, 72622850389181619L), TimeUnit.MILLISECONDS);
                return;
            case 1:
                if (threadSummary != null) {
                    FbUserSession fbUserSession = ((C141586jr) this.A01).A02;
                    Object obj = this.A00;
                    HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                    AnonymousClass289 anonymousClass289 = BusinessThreadInitiatorMetadata.A01;
                    BusinessThreadInitiatorMetadata businessThreadInitiatorMetadata = (BusinessThreadInitiatorMetadata) heterogeneousMapB06.A00(anonymousClass289);
                    if (businessThreadInitiatorMetadata != null && (str2 = businessThreadInitiatorMetadata.A00) != null) {
                        ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
                        if ((threadParticipantA02 != null ? threadParticipantA02.A01() : null) == C2LD.A05 && !C2P5.A0G(threadSummary)) {
                            String strA00 = obj == EnumC28021Bz.A25 ? "messenger_search" : obj == EnumC28021Bz.A1p ? AbstractC50862Ofx.A00(37) : (threadSummary.A0c == EnumC28011By.A0M && obj == EnumC28021Bz.A2V) ? "inbox" : XplatRemoteAsset.UNKNOWN;
                            boolean zA1O = C18P.A1O();
                            boolean zEquals = str2.equals(((FbUserSessionImpl) fbUserSession).A02);
                            boolean zA1W = C18O.A1W(threadParticipantA02.A05.A08, C1CR.A08);
                            Integer num3 = zEquals ? zA1W ? C0RG.A00 : C0RG.A01 : (zA1O && zA1W) ? C0RG.A0C : C0RG.A0N;
                            C134926Uo c134926Uo = (C134926Uo) C272118f.A01(68487);
                            C24750yX.A0G(num3, 1);
                            C134926Uo.A00(EnumC198479Ze.A06, FNf.IMPRESSION, c134926Uo, null, "", "THREAD_VIEW", strA00, C18O.A0x(AbstractC22351AkC.A00(31), C24750yX.A04(AbstractC204139mY.A00(num3))));
                        }
                    }
                    ThreadParticipant threadParticipantA022 = C2P5.A02(threadSummary);
                    if (threadParticipantA022 != null) {
                        C2LD c2ldA01 = threadParticipantA022.A01();
                        if (c2ldA01 == null) {
                            num2 = null;
                            ParticipantInfo participantInfo = threadParticipantA022.A05;
                            str = participantInfo != null ? participantInfo.A0G.f3830id : null;
                            if (num2 != null && str != null) {
                                String strA002 = obj != EnumC28021Bz.A25 ? "messenger_search" : obj == EnumC28021Bz.A1p ? AbstractC50862Ofx.A00(37) : (threadSummary.A0c == EnumC28011By.A0M && obj == EnumC28021Bz.A2V) ? "inbox" : XplatRemoteAsset.UNKNOWN;
                                C134926Uo.A00(EnumC198479Ze.A07, FNf.IMPRESSION, (C134926Uo) C272118f.A01(68487), Long.valueOf(Long.parseLong(str)), "", "THREAD_VIEW", strA002, AbstractC93754aD.A0y("thread_view_source_entry_point", strA002, C18N.A17(AbstractC93724aA.A00(1271), C7VV.A00(num2))));
                            }
                        } else {
                            int iOrdinal = c2ldA01.ordinal();
                            if (iOrdinal == 14) {
                                num2 = C0RG.A00;
                            } else if (iOrdinal == 15) {
                                num2 = C0RG.A0N;
                            } else if (iOrdinal == 16) {
                                num2 = C0RG.A0C;
                            } else if (iOrdinal == 17) {
                                num2 = C0RG.A01;
                            }
                            ParticipantInfo participantInfo2 = threadParticipantA022.A05;
                            if (participantInfo2 != null) {
                            }
                            if (num2 != null) {
                                if (obj != EnumC28021Bz.A25) {
                                }
                                C134926Uo.A00(EnumC198479Ze.A07, FNf.IMPRESSION, (C134926Uo) C272118f.A01(68487), Long.valueOf(Long.parseLong(str)), "", "THREAD_VIEW", strA002, AbstractC93754aD.A0y("thread_view_source_entry_point", strA002, C18N.A17(AbstractC93724aA.A00(1271), C7VV.A00(num2))));
                            }
                        }
                    }
                    if (!ThreadKey.A0q(threadSummary.A0i) || !C2P5.A0G(threadSummary) || heterogeneousMapB06.A00(anonymousClass289) == null || (enumC28011By = threadSummary.A0c) == null) {
                        return;
                    }
                    AbstractC68823Df abstractC68823Df = AbstractC68823Df.$redex_init_class;
                    int iOrdinal2 = enumC28011By.ordinal();
                    if (iOrdinal2 == 2) {
                        num = C0RG.A01;
                    } else if (iOrdinal2 == 3) {
                        num = C0RG.A0C;
                    } else if (iOrdinal2 != 1) {
                        return;
                    } else {
                        num = C0RG.A00;
                    }
                    C1722382p c1722382p = (C1722382p) C272118f.A01(68486);
                    C24750yX.A0G(num, 0);
                    C1722382p.A00(c1722382p).markerStart(421070823);
                    C1722382p.A00(c1722382p).markerAnnotate(421070823, "entry_point", C24750yX.A04(C7VU.A00(num)));
                    return;
                }
                return;
            case 2:
                if (threadSummary != null) {
                    C88T c88t = (C88T) this.A01;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    C461721e c461721e = (C461721e) C272118f.A01(98532);
                    C35509GtY c35509GtY = (C35509GtY) AbstractC272018e.A05(98533);
                    Context context = c88t.A03;
                    int iOrdinal3 = AbstractC40711qG.A00(context).ordinal();
                    if (iOrdinal3 == 0) {
                        c461721e.A00(threadSummary, 5);
                        c88t.A07.Cpe();
                        return;
                    } else if (iOrdinal3 != 1) {
                        c35509GtY.A02(context, fbUserSession2, threadSummary);
                        return;
                    } else {
                        C35509GtY.A00(fbUserSession2, threadSummary);
                        return;
                    }
                }
                return;
            default:
                if (threadSummary == null || !C2PO.A02(threadSummary)) {
                    return;
                }
                AbstractC272018e.A05(99588);
                C82653sT.A04(((C1720581g) this.A01).A01, C2PO.A01(threadSummary), ((AbstractC187088rA) ((OnSendingMessageSent) this.A00).A01).A08, C2PO.A00(threadSummary));
                return;
        }
    }
}
